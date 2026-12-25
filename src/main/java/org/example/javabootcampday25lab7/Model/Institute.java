package org.example.javabootcampday25lab7.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Institute {
    private String id;
    private String name;
    private int duration;
    private boolean accommodation;
    private boolean parking;
    private boolean clinic;
    private boolean restaurant;
    private boolean coffee;
    private boolean outdoorSpace;
    private boolean prayerRoom;
}
