package com.kafka.consumer.service;

import com.kafka.consumer.entity.Course;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class KafkaService {

    // thread-safe storage
    private final AtomicReference<Course> lastCourse = new AtomicReference<>();

   @KafkaListener(topics = "mohan", groupId ="mohan-group2")
   public void consume(Course course){

       lastCourse.set(course);

       System.out.println(" Received from Kafka: " + course);

   }

    public Course getLastCourse() {
        return lastCourse.get();
    }
}
