package com.adityaraj.jyoti_setu.dto.meeting;

import com.adityaraj.jyoti_setu.entity.enums.MeetingStatus;
import com.adityaraj.jyoti_setu.entity.enums.PaymentStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MeetingResponse {
    private Long meetingId;
    private Long userId;
    private String userName;
    private Long astrologerId;
    private String astrologerName;
    private LocalDateTime meetingTime;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String meetingLink;
    private MeetingStatus meetingStatus;
    private PaymentStatus paymentStatus;
}
