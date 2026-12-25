package org.example.javabootcampday25lab7.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Location {
    private String id;
    private String region;
    private String city;
}