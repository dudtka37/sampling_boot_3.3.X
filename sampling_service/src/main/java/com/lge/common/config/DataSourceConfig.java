package com.lge.common.config;

import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class DataSourceConfig {

	@Bean(name = "oracleDataSource")
//	@Primary
    @ConfigurationProperties(prefix = "spring.second-datasource")
    public DataSource oracleDataSource() {
        return DataSourceBuilder.create().build();
    }
	

    @Bean(name = "mariaDataSource")
//    @Primary
    @ConfigurationProperties(prefix = "spring.datasource")
    public DataSource mariaDataSource() {
        return DataSourceBuilder.create().build();
    }
}
