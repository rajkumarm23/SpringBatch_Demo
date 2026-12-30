package com.accenture.controller;




import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/batch")
public class EmployeeBatchController {

    private final JobOperator jobOperator;
    private final Job employeeImportJob;

    public EmployeeBatchController(
            JobOperator jobOperator,
            Job employeeImportJob) {

        this.jobOperator = jobOperator;
        this.employeeImportJob = employeeImportJob;
    }

    @PostMapping("/import-employees")
    public String importEmployees() throws Exception {

        JobParameters jobParameters =
                new JobParametersBuilder()
                        .addLong("run.id",
                                System.currentTimeMillis())
                        .toJobParameters();

        JobExecution execution =
                jobOperator.start(
                        employeeImportJob,
                        jobParameters);

        return "Job Status: " +
                execution.getStatus();
    }
}