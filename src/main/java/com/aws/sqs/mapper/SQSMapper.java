package com.aws.sqs.mapper;

import com.aws.sqs.dto.SQSResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SQSMapper {
    SQSResponseDto toSQSReponse(String queueUrls);
}
