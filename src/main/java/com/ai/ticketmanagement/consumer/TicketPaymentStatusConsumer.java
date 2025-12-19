package com.ai.ticketmanagement.consumer;

import com.ai.ticketmanagement.Constants;
import com.ai.ticketmanagement.events.TicketPaymentStatusEvent;
import com.ai.ticketmanagement.service.TicketManagementService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class TicketPaymentStatusConsumer {
    private final TicketManagementService ticketManagementService;

    @KafkaListener(topics = {"ai-ticket-topic"}, groupId = "ticketGroupId", autoStartup = "true")
    public void consumeTicketPaymentStatus(String paymentStatus) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();

        final TicketPaymentStatusEvent statusEvent = objectMapper.readValue(paymentStatus, TicketPaymentStatusEvent.class);

        if (statusEvent.getPaymentStatus().equals("failed")) {
            ticketManagementService.updateTicketStatus(statusEvent.getTicketNo(), Constants.TICKET_FAILED_STATUS);
        } else {
            ticketManagementService.updateTicketStatus(statusEvent.getTicketNo(), Constants.TICKET_CONFIRMED_STATUS);
        }
    }
}
