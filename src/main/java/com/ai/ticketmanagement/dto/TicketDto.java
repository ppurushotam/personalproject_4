package com.ai.ticketmanagement.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.Value;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder(builderMethodName = "of")
@Getter
@Setter
public class TicketDto {
    private int id;
    private String source;
    private String destination;
    private String passengerName;
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate journeyDate;
    private int age;
    private String gender;
    private double amount;
    private String status;
}
