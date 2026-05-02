package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.klef.fsad.exam.model.Ticket;
import com.klef.fsad.exam.repository.TicketRepository;

@Service
public class TicketService {

    @Autowired
    private TicketRepository repo;

    public Ticket save(Ticket t) {
        return repo.save(t);
    }

    public List<Ticket> getAll() {
        return repo.findAll();
    }
}
