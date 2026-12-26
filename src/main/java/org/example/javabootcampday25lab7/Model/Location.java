package org.example.javabootcampday25lab7.Model;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Location {

    @NotEmpty(message = "ID must not be empty")
    private String id;

    @NotEmpty(message = "Region must not be empty")

    private String region;

    @NotEmpty(message = "City must not be empty")

    private String city;
}
