package org.customercrud.app.config;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@EnableScheduling
@Component
public class CustomerBatchScheduler {

    private final JobOperator jobOperator;
    private final Job customerCSVExportJob;
    private final Job customerdbImportJob;

    public CustomerBatchScheduler(JobOperator jobOperator, Job customerCSVExportJob, Job customerdbImportJob) {
        this.jobOperator = jobOperator;
        this.customerCSVExportJob = customerCSVExportJob;
        this.customerdbImportJob = customerdbImportJob;
    }

    @Scheduled(fixedRate = 180000)
    public void runExportJob() throws Exception {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmm"));
        String outputFile = "output/customers_" + timestamp + ".csv";


        JobParameters jobParameters = new JobParametersBuilder()
                .addString("exportTime", timestamp, true)
                .addString("outputFile", outputFile, false)
                .toJobParameters();

        //long executionId =
        jobOperator.start(customerCSVExportJob, jobParameters);
        //System.out.println("Launched JobExecution with ID: " + executionId);
    }

    @Scheduled(fixedRate = 180000)
    public void runImportJob() throws Exception {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmm"));
        String inputFile = "input/customers.csv";


        JobParameters jobParameters = new JobParametersBuilder()
                .addString("importTime", timestamp, true)
                .addString("inputFile", inputFile, false)
                .toJobParameters();

        //long executionId =
        jobOperator.start(customerdbImportJob, jobParameters);
        //System.out.println("Launched JobExecution with ID: " + executionId);
    }
}


