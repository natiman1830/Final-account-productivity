package account.productivity.project.serviceImp;

import account.productivity.project.model.AccountProductivityOracle;
import account.productivity.project.service.AccountProductivityOracleService;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

@Service
public class AccountProductivityOracleServiceImpl implements AccountProductivityOracleService {

  private final JdbcTemplate primaryJdbcTemplate;
  private final JdbcTemplate postgresJdbcTemplate;

  private static final int BATCH_SIZE = 100_000;

  public AccountProductivityOracleServiceImpl(JdbcTemplate primaryJdbcTemplate,
                                              JdbcTemplate postgresJdbcTemplate) {
    this.primaryJdbcTemplate = primaryJdbcTemplate;
    this.postgresJdbcTemplate = postgresJdbcTemplate;
  }

  private static final String BASE_QUERY =
          "SELECT acct_name, gam.foracid AS acct_number, gam.sol_id, " +
                  "(SELECT SOL_DESC FROM CUSTOM.BR_DISTRICT_MAPPING WHERE gam.sol_id=sol_id) branch_name, " +
                  "(SELECT dist_id FROM CUSTOM.BR_DISTRICT_MAPPING WHERE gam.sol_id=sol_id) district_id, " +
                  "(SELECT dist_name FROM CUSTOM.BR_DISTRICT_MAPPING WHERE gam.sol_id=sol_id) dist_name, " +
                  "(SELECT CASE WHEN smt.acct_status = 'A' THEN 'Active' " +
                  "WHEN smt.acct_status = 'I' THEN 'Inactive' ELSE 'Dormant' END " +
                  "FROM tbaadm.smt smt WHERE smt.acid = gam.acid) AS acct_status, " +
                  "gam.schm_type AS schem_type, " +
                  "gam.schm_code AS schem_code ," +
                  "gam.frez_code AS frez_code, " +
                  "gam.frez_reason_code AS frez_reason, " +
                  "gam.clr_bal_amt AS acct_balance, " +
                  "gam.acct_opn_date AS acct_open_date, " +
                  "(select max(tran_date) from tbaadm.htd htd where htd.acid=gam.acid)as last_tran_date " +
                  "FROM tbaadm.gam gam " +
                  "WHERE schm_type IN('SBA','CAA') AND del_flg='N' " +
                  "AND acct_ownership<>'O' AND acct_cls_flg='N' AND ENTITY_CRE_FLG='Y' " +
                  "AND GL_SUB_HEAD_CODE not in('22020','22022')" +
                  "AND acid IN(SELECT acid FROM tbaadm.smt WHERE acct_status NOT IN('I','D'))";

  private static final String INSERT_TO_POSTGRES =
          "INSERT INTO bank_level_account_summary " +
                  "(acct_name, acct_number, sol_id, branch_name, district_id, " +
                  "dist_name, acct_status, schem_type," +
                  " schem_code,frez_code,frez_reason, acct_balance, acct_open_date,last_tran_date) " +
                  "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? , ?, ?) " +
                  "ON CONFLICT (acct_name, acct_number) DO NOTHING";


  private static final String UPDATE_BALANCE_QUERY =
          "UPDATE bank_level_account_summary SET acct_balance = ? WHERE acct_number = ?";

  private static final String UPDATE_ACCOUNT_ACCOUNT_BALANCE=
          "UPDATE account_productivity SET acct_balance = ? WHERE acct_number = ?";

  private static final String UPDATE_ACCOUNT_SUMMARY_BALANCE=
          "UPDATE account_summary SET acct_balance = ? WHERE acct_number = ?";


  @Override
  public List<AccountProductivityOracle> getAccountsFromOracle(int limit, int offset) {
    String paginatedQuery = "SELECT * FROM (SELECT a.*, ROWNUM rnum FROM (" + BASE_QUERY + ") a " +
            "WHERE ROWNUM <= ?) WHERE rnum > ?";
    return primaryJdbcTemplate.query(paginatedQuery, new Object[]{offset + limit, offset},
            (rs, rowNum) -> new AccountProductivityOracle(
                    rs.getString("acct_name"),
                    rs.getString("acct_number"),
                    rs.getString("sol_id"),
                    rs.getString("branch_name"),
                    rs.getString("district_id"),
                    rs.getString("dist_name"),
                    rs.getString("acct_status"),
                    rs.getString("schem_type"),
                    rs.getString("schem_code"),
                    rs.getString("frez_code"),
                    rs.getString("frez_reason"),
                    rs.getString("acct_balance"),
                    rs.getDate("acct_open_date"),
                    rs.getDate("last_tran_date")));
  }

  @Override
  public void migrateAccountsToPostgres() {
    int offset = 0;
    List<AccountProductivityOracle> accounts;
    do {
      accounts = getAccountsFromOracle(BATCH_SIZE, offset);
      if (accounts.isEmpty()) break;

      final List<AccountProductivityOracle> batch = accounts;

      postgresJdbcTemplate.batchUpdate(INSERT_TO_POSTGRES, new BatchPreparedStatementSetter() {
        @Override
        public void setValues(PreparedStatement ps, int i) throws SQLException {
          AccountProductivityOracle acc = batch.get(i);
          ps.setString(1, acc.getAcctName());
          ps.setString(2, acc.getAcctNumber());
          ps.setString(3, acc.getSolID());
          ps.setString(4, acc.getBranchName());
          ps.setString(5, acc.getDistrictID());
          ps.setString(6, acc.getDistName());
          ps.setString(7, acc.getAcctStatus());
          ps.setString(8, acc.getSchemeType());
          ps.setString(9, acc.getSchemCode());
          ps.setString(10, acc.getFrezCode());
          ps.setString(11, acc.getFrezReason());
          ps.setBigDecimal(12, new BigDecimal(acc.getAcctBalance()));
          ps.setDate(13, new java.sql.Date(acc.getAcctOpenDate().getTime()));
          if (acc.getLastTranDate() != null) {
            ps.setDate(14, new java.sql.Date(acc.getLastTranDate().getTime()));
          } else {
            ps.setNull(14, java.sql.Types.DATE);
          }        }

        @Override
        public int getBatchSize() {
          return batch.size();
        }
      });

      offset += BATCH_SIZE;

    } while (!accounts.isEmpty());
  }

  @Override
  public void updateAccountBalances() {
    int offset = 0;
    List<AccountProductivityOracle> accounts;
    do {
      accounts = getAccountsFromOracle(BATCH_SIZE, offset);
      if (accounts.isEmpty()) break;

      final List<AccountProductivityOracle> batch = accounts;

      postgresJdbcTemplate.batchUpdate(UPDATE_BALANCE_QUERY, batch, batch.size(),
              (ps, acc) -> {
                ps.setBigDecimal(1, new BigDecimal(acc.getAcctBalance()));
                ps.setString(2, acc.getAcctNumber());
              });
      postgresJdbcTemplate.batchUpdate(UPDATE_ACCOUNT_ACCOUNT_BALANCE, batch, batch.size(),
              (ps, acc) -> {
                ps.setBigDecimal(1, new BigDecimal(acc.getAcctBalance()));
                ps.setString(2, acc.getAcctNumber());
              });

      postgresJdbcTemplate.batchUpdate(UPDATE_ACCOUNT_SUMMARY_BALANCE, batch, batch.size(),
              (ps, acc) -> {
                ps.setBigDecimal(1, new BigDecimal(acc.getAcctBalance()));
                ps.setString(2, acc.getAcctNumber());
              });

      offset += BATCH_SIZE;

    } while (!accounts.isEmpty());
  }
}