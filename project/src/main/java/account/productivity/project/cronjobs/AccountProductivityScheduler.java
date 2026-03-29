package account.productivity.project.cronjobs;


import account.productivity.project.service.AccountProductivityOracleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AccountProductivityScheduler {

    @Autowired
    private AccountProductivityOracleService accountService;


    @Scheduled(cron = "0 0 00 * * *")
    public void runMigrationJob() {
        System.out.println("Migration Job Started...");
        accountService.migrateAccountsToPostgres();
        System.out.println("Migration Job Finished!");
    }

    @Scheduled(cron = "0 0 22 * * *")
    public void runUpdateBalanceJob() {
        System.out.println("Balance Update Job Started...");
        accountService.updateAccountBalances();
        System.out.println("Balance Update Job Finished!");
    }
}