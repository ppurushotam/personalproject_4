package com.ai.ticketmanagement.repositories;

import com.ai.ticketmanagement.entities.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TicketRepository extends JpaRepository<Ticket, Integer> {

    @Modifying
    @Query(value = "update Ticket ticket set ticket.status=:status where ticket.id=:id")
    void updateTicketStatus(@Param("id") int id, @Param("status") String status);
}
