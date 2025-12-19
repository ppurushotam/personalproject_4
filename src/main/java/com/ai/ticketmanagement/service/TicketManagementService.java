package com.ai.ticketmanagement.service;

import com.ai.ticketmanagement.Constants;
import com.ai.ticketmanagement.dto.TicketDto;
import com.ai.ticketmanagement.entities.Ticket;
import com.ai.ticketmanagement.events.NewTicketEvent;
import com.ai.ticketmanagement.repositories.TicketRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class TicketManagementService {
    private final TicketRepository ticketRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;


    @Transactional(readOnly = false)
    public TicketDto newTicket(TicketDto ticketDto) throws JsonProcessingException {
        final Ticket ticket = toTicketEntity(ticketDto);
        int id = ticketRepository.save(ticket).getId();
        ticketDto.setId(id);
        ticketDto.setStatus(Constants.TICKET_PENDING_STATUS);

        // publish the event for payment processing
        NewTicketEvent newTicketEvent = NewTicketEvent.of().ticketNo(id).amount(ticketDto.getAmount()).build();
        ObjectMapper objectMapper = new ObjectMapper();
        String ticketEvent = objectMapper.writeValueAsString(newTicketEvent);
        kafkaTemplate.send("ai-payment-topic", String.valueOf(id), ticketEvent);

        return ticketDto;
    }

    @Transactional(readOnly = false)
    public TicketDto getTicket(int id) {
        final Ticket ticket = ticketRepository.findById(id).orElseThrow();
        return toTicketDto(ticket);
    }

    @Transactional(readOnly = false)
    public void updateTicketStatus(int ticketNo, String status) {
        ticketRepository.updateTicketStatus(ticketNo, status);
    }


    private Ticket toTicketEntity(TicketDto ticketDto) {
        final Ticket ticket = Ticket.of()
                .source(ticketDto.getSource())
                .destination(ticketDto.getDestination())
                .journeyDate(ticketDto.getJourneyDate())
                .passengerName(ticketDto.getPassengerName())
                .gender(ticketDto.getGender())
                .age(ticketDto.getAge())
                .amount(ticketDto.getAmount())
                .status(Constants.TICKET_PENDING_STATUS)
                .build();
        return ticket;
    }

    private TicketDto toTicketDto(Ticket ticket) {
        final TicketDto ticketDto = TicketDto.of()
                .source(ticket.getSource())
                .destination(ticket.getDestination())
                .journeyDate(ticket.getJourneyDate())
                .passengerName(ticket.getPassengerName())
                .gender(ticket.getGender())
                .age(ticket.getAge())
                .amount(ticket.getAmount())
                .status(ticket.getStatus())
                .build();
        return ticketDto;
    }
}
