package com.example.Multiple_DataBases.multiple_databases.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.example.Multiple_DataBases.multiple_databases.oderRepository",
        entityManagerFactoryRef = "postgresqlManagerFactoryBean"


)
public class PostgresqlJPA_Configuration {

    @Bean
    public LocalContainerEntityManagerFactoryBean postgresqlManagerFactoryBean(@Autowired EntityManagerFactoryBuilder entityManagerFactoryBuilder, @Qualifier("postgredatasource") DataSource dataSource){


        return entityManagerFactoryBuilder
                .dataSource(dataSource).packages("com.example.Multiple_DataBases.multiple_databases.oderRepository")
                .build();
    }
@Bean
    PlatformTransactionManager postgresqlTransactionManger(@Qualifier("postgresqlManagerFactoryBean")LocalContainerEntityManagerFactoryBean localContainerEntityManagerFactoryBean){
    assert localContainerEntityManagerFactoryBean.getObject() != null;
    return new JpaTransactionManager(localContainerEntityManagerFactoryBean.getObject());
}



}
