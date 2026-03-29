package account.productivity.project.config.dbconfig.profile;

import org.apache.commons.dbcp2.BasicDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import javax.sql.DataSource; // ✅ use Jakarta DataSource

@Configuration
public class DataSourceConfig {

    private final Environment env;

    public DataSourceConfig(Environment env) {
        this.env = env;
    }

    // PRIMARY (Oracle)
    @Bean(name = "primaryDataSource")
    public DataSource primaryDataSource() {
        BasicDataSource ds = new BasicDataSource();
        ds.setDriverClassName(env.getProperty("spring.datasource.driver-class-name"));
        ds.setUrl(env.getProperty("spring.datasource.url"));
        ds.setUsername(env.getProperty("spring.datasource.username"));
        ds.setPassword(env.getProperty("spring.datasource.password"));
        return ds;
    }

    // POSTGRES MAIN
    @Bean(name = "postgresDataSource")
    public DataSource postgresDataSource() {
        BasicDataSource ds = new BasicDataSource();
        ds.setDriverClassName(env.getProperty("postgres.datasource.driver-class-name"));
        ds.setUrl(env.getProperty("postgres.datasource.url"));
        ds.setUsername(env.getProperty("postgres.datasource.username"));
        ds.setPassword(env.getProperty("postgres.datasource.password"));
        return ds;
    }

    // SOURCE POSTGRES
    @Bean(name = "sourceDataSource")
    public DataSource sourceDataSource() {
        BasicDataSource ds = new BasicDataSource();
        ds.setDriverClassName(env.getProperty("spring.datasource.source.driver-class-name"));
        ds.setUrl(env.getProperty("spring.datasource.source.url"));
        ds.setUsername(env.getProperty("spring.datasource.source.username"));
        ds.setPassword(env.getProperty("spring.datasource.source.password"));
        return ds;
    }

    // TARGET POSTGRES
    @Bean(name = "targetDataSource")
    public DataSource targetDataSource() {
        BasicDataSource ds = new BasicDataSource();
        ds.setDriverClassName(env.getProperty("spring.datasource.target.driver-class-name"));
        ds.setUrl(env.getProperty("spring.datasource.target.url"));
        ds.setUsername(env.getProperty("spring.datasource.target.username"));
        ds.setPassword(env.getProperty("spring.datasource.target.password"));
        return ds;
    }
}