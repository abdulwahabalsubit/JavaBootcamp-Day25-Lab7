package org.example.javabootcampday25lab7.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Course {

    @NotEmpty(message = "ID must not be empty")
    private String id;

    @NotEmpty(message = "Name must not be empty")
    private String name;

    @NotNull
    private int age;

    @NotEmpty(message = "Qualification must not be empty")
    private String qualification;

    @NotEmpty(message = "Description must not be empty")
    @Size(min = 10, message = "Description must be at least 10 characters")
    private String description;

    @NotEmpty(message = "Gender must not be empty")
    @Pattern(regexp = "^(Male|Female)$", message = "Gender must be Male or Female")
    private String gender;

    @Positive(message = "Duration must be a positive number")
    private int duration;

    @Min(value = 5, message = "Capacity must be at least 5")
    private int capacity;

    @PositiveOrZero(message = "Floor must be 0 or positive")
    private int floor;

    private boolean transfer;

    @NotNull(message = "Course date must not be null")
    @Future(message = "Course date must be in the present or future")
    private LocalDate courseDate;

    @NotEmpty(message = "Institute ID must not be empty")
    private String instituteId;


}
