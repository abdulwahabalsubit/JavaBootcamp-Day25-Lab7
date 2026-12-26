package org.example.javabootcampday25lab7.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Institute {

    @NotEmpty(message = "ID must not be empty")
    private String id;

    @NotEmpty(message = "Name must not be empty")
    @Size(min = 8, max = 50, message = "Name must be between 3 and 50 characters")
    private String name;

    @Positive(message = "Duration must be a positive number")
    private int duration;

    private boolean accommodation;
    private boolean parking;
    private boolean clinic;
    private boolean restaurant;
    private boolean coffee;
    private boolean outdoorSpace;
    private boolean prayerRoom;

    @NotEmpty(message = "Location ID must not be empty")
    private String locationId;
}
