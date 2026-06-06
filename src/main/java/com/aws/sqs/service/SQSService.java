package com.aws.sqs.service;

import com.aws.sqs.dto.SQSResponseDto;

import java.util.List;

public interface SQSService {
    List<SQSResponseDto> listSqs();
    void createSqs(String name);
    void deleteSqs(String queueUrl);
    void producer(String message);
    void consumer(String message);
}
