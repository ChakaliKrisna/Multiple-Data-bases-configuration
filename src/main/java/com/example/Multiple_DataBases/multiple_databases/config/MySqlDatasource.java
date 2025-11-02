package com.example.Multiple_DataBases.multiple_databases.config;

import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;
import java.sql.DriverManager;
@Configuration
public class MySqlDatasource {

    @ConfigurationProperties("spring.datasource.mysql")
    @Bean
    public DataSourceProperties mysqlDatasourceproperties(){
        return new DataSourceProperties();
    }



    @Bean
    public DataSource mysqldatasource(DataSourceProperties mysqlDatasourceproperties) {


        return mysqlDatasourceproperties.initializeDataSourceBuilder().build();
    }


  }
