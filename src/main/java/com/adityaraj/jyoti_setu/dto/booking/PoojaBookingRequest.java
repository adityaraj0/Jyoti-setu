package com.adityaraj.jyoti_setu.dto.booking;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class PoojaBookingRequest {

    private Long poojaId;
    private LocalDate bookingDate;
    private LocalTime timeSlot;
    private String address;
    private String city;
    private String state;
    private String zip;
    private String phone;

}
