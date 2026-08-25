package com.adityaraj.jyoti_setu.dto.meeting;

import lombok.Data;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class MeetingRequest {
    private LocalDateTime meetingTime;
    private LocalTime startTime;
    private LocalTime endTime;
}
