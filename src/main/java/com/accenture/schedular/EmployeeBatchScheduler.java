package com.accenture.schedular;



import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class EmployeeBatchScheduler {

    private static final Logger log =
            LoggerFactory.getLogger(
                    EmployeeBatchScheduler.class);

    private final Job employeeImportJob;
    private final JobOperator jobOperator;

    public EmployeeBatchScheduler(

            Job employeeImportJob,
            JobOperator jobOperator) {
        this.jobOperator = jobOperator;

        this.employeeImportJob = employeeImportJob;
    }

    @Scheduled(cron = "0 * * * * *",
            zone = "Asia/Kolkata")
    public void runDailyJob() {

        try {

            JobParameters parameters =
                    new JobParametersBuilder()
                            .addLong("run.id",
                                    System.currentTimeMillis())
                            .toJobParameters();

            log.info("Starting daily employee batch");

            jobOperator.start(
                    employeeImportJob,
                    parameters);

        } catch (Exception e) {

            log.error(
                    "Failed to launch employee batch",
                    e);
        }
    }
}
