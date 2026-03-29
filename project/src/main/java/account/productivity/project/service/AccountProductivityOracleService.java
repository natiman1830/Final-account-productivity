package account.productivity.project.service;

import account.productivity.project.model.AccountProductivityOracle;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AccountProductivityOracleService {

    // Fetch accounts with limit (pagination)
    List<AccountProductivityOracle> getAccountsFromOracle(int limit, int offset);

    // Migrate accounts in chunks
    void migrateAccountsToPostgres();

    // Update only balances in chunks
    void updateAccountBalances();
}