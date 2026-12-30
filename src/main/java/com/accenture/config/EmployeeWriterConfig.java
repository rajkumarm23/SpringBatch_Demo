package com.accenture.config;

import com.accenture.model.Employee;
import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
import org.springframework.batch.infrastructure.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class EmployeeWriterConfig {

    @Bean
    public JdbcBatchItemWriter<Employee> employeeWriter(
            DataSource dataSource) {

        return new JdbcBatchItemWriterBuilder<Employee>()
                .dataSource(dataSource)
                .sql("""
                    INSERT INTO employees
                    (id, name, email, salary)
                    VALUES (:id, :name, :email, :salary)
                    """)
                .beanMapped()
                .build();
    }
}
