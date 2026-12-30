package com.accenture.config;



import com.accenture.model.Employee;
import com.accenture.processor.EmployeeBatchLoggingListener;
import com.accenture.processor.EmployeeProcessor;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;



import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.transaction.PlatformTransactionManager;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmployeeBatchConfig {

    @Bean
    public Step employeeImportStep(
            JobRepository jobRepository,
            PlatformTransactionManager transactionManager,
            FlatFileItemReader<Employee> employeeReader,
            EmployeeProcessor employeeProcessor,
            EmployeeBatchLoggingListener employeeBatchLoggingListener,
            JdbcBatchItemWriter<Employee> employeeWriter) {

        return new StepBuilder(
                "employeeImportStep", jobRepository)

                .<Employee, Employee>chunk(100)
                .transactionManager(transactionManager)

                .reader(employeeReader)
                .processor(employeeProcessor)
                .writer(employeeWriter)
                .listener(employeeBatchLoggingListener)

                .build();
    }

    @Bean
    public Job employeeImportJob(
            JobRepository jobRepository,
            Step employeeImportStep) {

        return new JobBuilder(
                "employeeImportJob", jobRepository)

                .start(employeeImportStep)
                .build();
    }
}
