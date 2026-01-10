package org.customercrud.app.config;

import org.customercrud.app.customer.Customer;
import org.customercrud.app.customer.ImportCustomer;
import org.customercrud.app.repository.CustomerRepository;
import org.customercrud.app.repository.ImportCustomerRepository;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.batch.infrastructure.item.data.RepositoryItemReader;
import org.springframework.batch.infrastructure.item.data.RepositoryItemWriter;
import org.springframework.batch.infrastructure.item.data.builder.RepositoryItemReaderBuilder;
import org.springframework.batch.infrastructure.item.data.builder.RepositoryItemWriterBuilder;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.FlatFileItemWriter;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.batch.infrastructure.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.infrastructure.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.infrastructure.item.file.transform.BeanWrapperFieldExtractor;
import org.springframework.batch.infrastructure.item.file.transform.DelimitedLineAggregator;
import org.springframework.batch.infrastructure.item.file.transform.DelimitedLineTokenizer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.WritableResource;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.Collections;

@Configuration
public class CustomerBatchConfig {

    @Bean
    public Job customerCSVExportJob(JobRepository repository, Step customerCSVExportStep) {
        return new JobBuilder("customerCSVExportJob", repository)
                .start(customerCSVExportStep)
                .build();
    }

    @Bean
    public Step customerCSVExportStep(JobRepository jobRepository,
                                      ItemReader<Customer> databaseReader,
                                      ItemWriter<Customer> csvWriter) {

        return new StepBuilder("customerCSVExportStep", jobRepository)
                .<Customer, Customer>chunk(100)
                .reader(databaseReader)
                .writer(csvWriter)
                .build();
    }

    @Bean
    public RepositoryItemReader<Customer> databaseReader(CustomerRepository repository) {
        return new RepositoryItemReaderBuilder<Customer>()
                .name("customerReader")
                .repository(repository)
                .methodName("findAll")
                .pageSize(100)
                .sorts(Collections.singletonMap("id", Sort.Direction.ASC))
                .build();
    }

    @StepScope
    @Bean
    public FlatFileItemWriter<Customer> csvWriter(@Value("#{jobParameters['outputFile']}") String outputFile) throws Exception {
        WritableResource outputResource = new FileSystemResource(outputFile);
        BeanWrapperFieldExtractor<Customer> fieldExtractor = new BeanWrapperFieldExtractor<>();
        fieldExtractor.setNames(new String[]{"email", "mobile", "name", "bankAccount"});

        DelimitedLineAggregator<Customer> lineAggregator = new DelimitedLineAggregator<>();/**{
        @Override public String doAggregate(Object[] fields) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < fields.length; i++) {
        sb.append("\"").append(fields[i]).append("\"");
        if (i < fields.length - 1) sb.append(",");
        }
        return sb.toString();
        }
        };*/
        lineAggregator.setFieldExtractor(fieldExtractor);

        return new FlatFileItemWriterBuilder<Customer>()
                .name("customerCSVwriter")
                .resource(outputResource)
                .lineAggregator(lineAggregator)
                .headerCallback(w -> w.write("email,mobile,name,bankAccount"))
                .append(false)
                .build();
    }

    @Bean
    public Job customerdbImportJob(JobRepository repository, Step dbImportStep) {
        return new JobBuilder("dbImportJob", repository)
                .start(dbImportStep)
                .build();
    }

    @Bean
    public Step dbImportStep(JobRepository jobRepository,
                             ItemReader<ImportCustomer> csvReader,
                             ItemWriter<ImportCustomer> databaseWriter, PlatformTransactionManager transactionManager) {

        return new StepBuilder("dbImportStep", jobRepository)
                .<ImportCustomer, ImportCustomer>chunk(100)
                .reader(csvReader)
                .writer(databaseWriter)
                .build();
    }

    @Bean
    @StepScope
    public FlatFileItemReader<ImportCustomer> csvReader(@Value("#{jobParameters['inputFile']}") String inputFile) {
        Resource resource = new FileSystemResource(inputFile);
        BeanWrapperFieldSetMapper<ImportCustomer> fieldSetMapper = new BeanWrapperFieldSetMapper();
        fieldSetMapper.setTargetType(ImportCustomer.class);
        DelimitedLineTokenizer lineTokenizer = new DelimitedLineTokenizer(",");
        lineTokenizer.setNames("email", "mobile", "name", "bankAccount");
        DefaultLineMapper<ImportCustomer> lineMapper = new DefaultLineMapper<>();
        lineMapper.setFieldSetMapper(fieldSetMapper);
        lineMapper.setLineTokenizer(lineTokenizer);

        return new FlatFileItemReaderBuilder<ImportCustomer>()
                .name("csvReader")
                .resource(resource)
                .lineMapper(lineMapper)
                .linesToSkip(1)
                .build();
    }

    @Bean
    public RepositoryItemWriter<ImportCustomer> databaseWriter(ImportCustomerRepository repository) {
        return new RepositoryItemWriterBuilder<ImportCustomer>()
                .methodName("save")
                .repository(repository)
                .build();
    }

}
