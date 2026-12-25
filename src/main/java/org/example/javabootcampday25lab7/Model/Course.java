package org.example.javabootcampday25lab7.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Course {
    private String id;
    private String name;
    private int age;
    private String qualification;
    private String description;
    private String gender;
    private int duration;
    private int capacity;
    private int floor;
    private boolean transfer;
    private LocalDate courseDate;
}
