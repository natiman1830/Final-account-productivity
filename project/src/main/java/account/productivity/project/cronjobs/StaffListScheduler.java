package account.productivity.project.cronjobs;

import account.productivity.project.service.StaffListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class StaffListScheduler {

    @Autowired
    private StaffListService staffListService;

    // Run every minute for testing (change to daily later)
    @Scheduled(cron = "0 0 05 * * *")
    public void syncTransactions() {
        System.out.println("========== Cron Job Started: Syncing Branch_managers ==========");
        long startTime = System.currentTimeMillis();

        try {
            // This actually inserts the data into the target table
            staffListService.transferStaffList();

            // Optional: log how many records were fetched from the source
            int totalFetched = staffListService.getStaffList().size();
            System.out.println("Total Branch Staff fetched: " + totalFetched);

            System.out.println("Branch Staff successfully transferred to the target table.");
        } catch (Exception e) {
            System.err.println("Error during Branch Staff sync: " + e.getMessage());
            e.printStackTrace();
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Cron Job Completed in " + (endTime - startTime) + " ms");
        System.out.println("=============================================================");
    }
}
