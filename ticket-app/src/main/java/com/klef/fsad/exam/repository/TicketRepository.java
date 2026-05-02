package com.klef.fsad.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.exam.model.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
}
