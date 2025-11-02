package com.example.Multiple_DataBases.multiple_databases.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.LocalEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.example.Multiple_DataBases.multiple_databases.productRepository",
        entityManagerFactoryRef = "mysqlEntityManagerFactoryBean"
)
public class MysqlJPA_Configuration {

    @Bean
    public LocalContainerEntityManagerFactoryBean mysqlEntityManagerFactoryBean(@Autowired EntityManagerFactoryBuilder entityManagerFactoryBuilder,@Qualifier("mysqldatasource") DataSource dataSource){


        return entityManagerFactoryBuilder
                .dataSource(dataSource).packages("com.example.Multiple_DataBases.multiple_databases.product_entity")
                .build();
    }
    @Bean
    PlatformTransactionManager sqlTransactionManger(@Qualifier("mysqlEntityManagerFactoryBean")LocalContainerEntityManagerFactoryBean localContainerEntityManagerFactoryBean){
        assert localContainerEntityManagerFactoryBean.getObject() != null;
        return new JpaTransactionManager(localContainerEntityManagerFactoryBean.getObject());
    }

}
