package account.productivity.project.config.dbconfig.dbService;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ConnectionManager implements CommandLineRunner {

    private final DatabaseService databaseService;

    public ConnectionManager(DatabaseService databaseService) {
        this.databaseService = databaseService;
    }

    @Override
    public void run(String... args) {
        System.out.println("Primary DB Connected: " + databaseService.isPrimaryDatabaseConnected());
        System.out.println("Postgres DB Connected: " + databaseService.isPostgresDatabaseConnected());
        System.out.println("Source DB Connected: " + databaseService.isSourceDatabaseConnected());
        System.out.println("Target DB Connected: " + databaseService.isTargetDatabaseConnected());
    }
}