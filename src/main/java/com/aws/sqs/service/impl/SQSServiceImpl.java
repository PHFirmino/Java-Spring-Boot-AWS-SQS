package com.aws.sqs.service.impl;

import com.aws.sqs.config.AWSProperties;
import com.aws.sqs.config.SQSConfig;
import com.aws.sqs.dto.SQSResponseDto;
import com.aws.sqs.mapper.SQSMapper;
import com.aws.sqs.service.SQSService;
import io.awspring.cloud.sqs.annotation.SqsListener;
import io.awspring.cloud.sqs.operations.SqsTemplate;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.sqs.model.CreateQueueRequest;
import software.amazon.awssdk.services.sqs.model.DeleteQueueRequest;

import java.util.List;
import java.util.concurrent.ExecutionException;

@AllArgsConstructor
@Service
public class SQSServiceImpl implements SQSService {

    private SQSConfig sqsConfig;
    private SQSMapper sqsMapper;
    private SqsTemplate sqsTemplate;
    private AWSProperties awsProperties;

    @Override
    public List<SQSResponseDto> listSqs() {
        try{
            return sqsConfig
                    .sqsAsyncClient()
                    .listQueues()
                    .get()
                    .queueUrls()
                    .stream()
                    .map(sqsMapper::toSQSReponse)
                    .toList();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void createSqs(String name) {
        sqsConfig
            .sqsAsyncClient()
            .createQueue(
                CreateQueueRequest
                    .builder()
                    .queueName(name)
                    .build()
            );
    }

    @Override
    public void deleteSqs(String queueUrl) {
        sqsConfig
            .sqsAsyncClient()
            .deleteQueue(
                DeleteQueueRequest
                    .builder()
                    .queueUrl(queueUrl)
                    .build()
            );
    }

    @Override
    public void producer(String message) {
        sqsTemplate.send(awsProperties.getQueue(), message);
    }

    @Override
    @SqsListener("${aws.queue}")
    public void consumer(String message){
        System.out.println("Message: " + message);
    }
}
