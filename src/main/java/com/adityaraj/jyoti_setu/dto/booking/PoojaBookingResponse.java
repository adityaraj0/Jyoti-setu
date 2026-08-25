package com.adityaraj.jyoti_setu.dto.booking;

import com.adityaraj.jyoti_setu.entity.enums.BookingStatus;
import com.adityaraj.jyoti_setu.entity.enums.PaymentStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class PoojaBookingResponse {

    private Long id;

    private Long userId;
    private String userName;

    private Long poojaId;
    private String poojaName;

    private LocalDate bookingDate;
    private LocalTime timeSlot;

    private BookingStatus bookingStatus;
    private PaymentStatus paymentStatus;

    private BigDecimal amount;

    private String address;
    private String city;
    private String state;
    private String zip;
    private String phone;

    private LocalDateTime createdAt;
}
