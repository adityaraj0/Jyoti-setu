package com.adityaraj.jyoti_setu.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class KundliDto {

    private Long id;
    private LocalDate dateOfBirth;
    private LocalTime timeOfBirth;
    private String placeOfBirth;
    private Double latitude;
    private Double longitude;
    private String timeZone;

}
