package  account.productivity.project.config.dbconfig.profile;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.EventListener;
import org.springframework.boot.context.event.ApplicationEnvironmentPreparedEvent;

@Configuration
public class ProfileLoggerConfig {

    @EventListener
    public void logActiveProfile(ApplicationEnvironmentPreparedEvent event) {
        String[] activeProfiles = event.getEnvironment().getActiveProfiles();
        if (activeProfiles.length == 0) {
            System.out.println("No active profile set. Using default settings.");
        } else {
            System.out.println("Active Profiles: " + String.join(", ", activeProfiles));
        }
    }
}

