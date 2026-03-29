package account.productivity.project.controller;

import account.productivity.project.model.AccountProductivityOracle;
import account.productivity.project.service.AccountProductivityOracleService;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountProductivityOracleController {

    @Autowired
    private AccountProductivityOracleService accountService;

    /**
     * Streaming endpoint: returns ALL accounts in JSON safely in batches
     * Default batchSize = 1000, can be increased via request param
     */
    @GetMapping(value = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public StreamingResponseBody streamAllAccounts(
            @RequestParam(defaultValue = "100000") int batchSize) {

        return outputStream -> {
            JsonFactory jsonFactory = new JsonFactory();
            try (JsonGenerator jGenerator = jsonFactory.createGenerator(outputStream)) {
                jGenerator.writeStartArray();

                int offset = 0;
                List<AccountProductivityOracle> batch;

                do {
                    batch = accountService.getAccountsFromOracle(batchSize, offset);

                    for (AccountProductivityOracle acc : batch) {
                        jGenerator.writeStartObject();
                        jGenerator.writeStringField("acctName", acc.getAcctName());
                        jGenerator.writeStringField("acctNumber", acc.getAcctNumber());
                        jGenerator.writeStringField("solID", acc.getSolID());
                        jGenerator.writeStringField("branchName", acc.getBranchName());
                        jGenerator.writeStringField("districtID", acc.getDistrictID());
                        jGenerator.writeStringField("distName", acc.getDistName());
                        jGenerator.writeStringField("acctStatus", acc.getAcctStatus());
                        jGenerator.writeStringField("schemeType", acc.getSchemeType());
                        jGenerator.writeStringField("schemCode", acc.getSchemCode());
                        jGenerator.writeStringField("frezCode" , acc.getFrezCode());
                        jGenerator.writeStringField("frezReason", acc.getFrezReason());
                        jGenerator.writeStringField("acctBalance", acc.getAcctBalance());
                        jGenerator.writeStringField("lastTranDate",
                                acc.getAcctOpenDate() != null ? acc.getAcctOpenDate().toString() : null);
                        jGenerator.writeStringField("acctOpenDate",
                                acc.getAcctOpenDate() != null ? acc.getAcctOpenDate().toString() : null);
                        jGenerator.writeEndObject();

                    }

                    offset += batchSize;
                    jGenerator.flush(); // flush each batch to client immediately
                } while (!batch.isEmpty());

                jGenerator.writeEndArray();
            }
        };
    }

    // Migration endpoint (unchanged)
    @PostMapping("/migrate")
    public String migrate() {
        accountService.migrateAccountsToPostgres();
        return "Migration completed successfully!";
    }

    // Update balance endpoint (unchanged)
    @PostMapping("/update/balance")
    public String updateBalance() {
        accountService.updateAccountBalances();
        return "Balances updated successfully!";
    }
}