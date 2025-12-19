package com.ai.ticketmanagement.events;

import lombok.Builder;
import lombok.Data;

@Data
@Builder(builderMethodName = "of")
public class NewTicketEvent {
    private int ticketNo;
    private double amount;
}
