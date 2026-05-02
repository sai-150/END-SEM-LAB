package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.klef.fsad.exam.model.Ticket;
import com.klef.fsad.exam.service.TicketService;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    @Autowired
    private TicketService service;

    @PostMapping
    public Ticket create(@RequestBody Ticket t) {
        return service.save(t);
    }

    @GetMapping
    public List<Ticket> getAll() {
        return service.getAll();
    }
}
