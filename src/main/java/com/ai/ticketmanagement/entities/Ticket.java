package com.ai.ticketmanagement.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "tickets")
@Setter
@Getter
@EqualsAndHashCode
@Builder(builderMethodName = "of")
@AllArgsConstructor
@NoArgsConstructor
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String source;
    private String destination;
    @Column(name = "journey_dt")
    private LocalDate journeyDate;
    @Column(name = "passenger_nm")
    private String passengerName;
    private int age;
    private String gender;
    private double amount;
    private String status;

}
