package com.ai.ticketmanagement.controller;

import com.ai.ticketmanagement.dto.TicketDto;
import com.ai.ticketmanagement.service.TicketManagementService;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ticket")
@AllArgsConstructor
public class TicketController {
    private final TicketManagementService ticketManagementService;

    @PostMapping(value = "/new", produces = {MediaType.APPLICATION_JSON_VALUE}, consumes = {MediaType.APPLICATION_JSON_VALUE})
    public TicketDto newTicket(@RequestBody TicketDto ticketDto) throws JsonProcessingException {
        return ticketManagementService.newTicket(ticketDto);
    }

    @GetMapping("/{id}")
    public TicketDto getTicket(@PathVariable("id") int ticketNo) {
        return ticketManagementService.getTicket(ticketNo);
    }

}
