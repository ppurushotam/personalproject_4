package com.ai.ticketmanagement.events;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(builderMethodName = "of")
@AllArgsConstructor
@NoArgsConstructor
public class TicketPaymentStatusEvent {
    private int ticketNo;
    private double amount;
    private String paymentStatus;

}
