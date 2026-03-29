package account.productivity.project.cronjobs;

import account.productivity.project.service.branchEngagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TransactionSyncScheduler {

    @Autowired
    private branchEngagementService branchEngagementService;

    // Run every minute for testing (change to daily later)
    @Scheduled(cron = "0 0 4 * * *")
    public void syncTransactions() {
        System.out.println("========== Cron Job Started: Syncing Branch_managers ==========");
        long startTime = System.currentTimeMillis();

        try {
            // This actually inserts the data into the target table
            branchEngagementService.transferBranchEngagement();

            // Optional: log how many records were fetched from the source
            int totalFetched = branchEngagementService.getBranchEngagement().size();
            System.out.println("Total Branch_managers fetched: " + totalFetched);

            System.out.println("Branch_managers successfully transferred to the target table.");
        } catch (Exception e) {
            System.err.println("Error during Branch_managers sync: " + e.getMessage());
            e.printStackTrace();
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Cron Job Completed in " + (endTime - startTime) + " ms");
        System.out.println("=============================================================");
    }
}
