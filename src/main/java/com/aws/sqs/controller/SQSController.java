package com.aws.sqs.controller;

import com.aws.sqs.dto.SQSResponseDto;
import com.aws.sqs.service.SQSService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/sqs")
public class SQSController {

    private SQSService sqsService;

    @GetMapping("/listSqs")
    public ResponseEntity<List<SQSResponseDto>> listSqs(){
        return ResponseEntity.status(HttpStatus.OK).body(sqsService.listSqs());
    }

    @PostMapping("/createSqs")
    public ResponseEntity<Void> createSqs(@RequestParam String name){
        sqsService.createSqs(name);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/deleteSqs")
    public ResponseEntity<Void> deleteSqs(@RequestParam String queueUrl){
        sqsService.deleteSqs(queueUrl);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PostMapping("/producer")
    public ResponseEntity<Void> producer(@RequestParam String message){
        sqsService.producer(message);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
