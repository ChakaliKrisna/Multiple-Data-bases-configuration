package com.example.Multiple_DataBases.multiple_databases.config;

import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;

@Configuration
public class MypostgreSqlDatasource {

  @Bean
  @ConfigurationProperties("spring.datasource.pg")
    public DataSourceProperties mypostgresqlPropertiess(){
      return new DataSourceProperties();
  }


  @Bean
    public DataSource postgredatasource(DataSourceProperties mypostgresqlPropertiess ){

      return mypostgresqlPropertiess.initializeDataSourceBuilder().build();



  }


  }
