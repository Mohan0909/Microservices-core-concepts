package com.kafka.producer.entity;

import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {

    private Long courseId;
    private String title;
    private String trainer;
    private double price;

    @Override
    public String toString() {
        return "Course{" +
                "courseId=" + courseId +
                ", title='" + title + '\'' +
                ", trainer='" + trainer + '\'' +
                ", price=" + price +
                '}';
    }

}
