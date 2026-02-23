package com.kafka.consumer.controller;

import com.kafka.consumer.entity.Course;
import com.kafka.consumer.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    @Autowired
    private KafkaService kafkaService;

    @GetMapping("/get-course")
    public ResponseEntity<?> getCourse(){

        Course course = kafkaService.getLastCourse();
        return ResponseEntity.ok(course);

    }
}