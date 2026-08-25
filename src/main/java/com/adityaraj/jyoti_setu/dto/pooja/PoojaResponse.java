package com.adityaraj.jyoti_setu.dto.pooja;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PoojaResponse {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private String image;
    private Integer durationMinutes;
    private Boolean active;
}
