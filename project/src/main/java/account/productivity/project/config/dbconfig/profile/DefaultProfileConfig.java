package  account.productivity.project.config.dbconfig.profile;

import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.context.ApplicationListener;
import org.springframework.boot.context.event.ApplicationEnvironmentPreparedEvent;

@Configuration
public class DefaultProfileConfig implements ApplicationListener<ApplicationEnvironmentPreparedEvent> {

    @Override
    public void onApplicationEvent(ApplicationEnvironmentPreparedEvent event) {
        ConfigurableEnvironment environment = event.getEnvironment();
        if (environment.getActiveProfiles().length == 0) {
            // Set default profile if none is active
            environment.setDefaultProfiles("dev");
            System.out.println("Default profile 'dev' is set as no profile was active.");
        }
    }
}

