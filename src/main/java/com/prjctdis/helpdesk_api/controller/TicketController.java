package com.prjctdis.helpdesk_api.controller;

import com.prjctdis.helpdesk_api.entity.Ticket;
import com.prjctdis.helpdesk_api.service.TicketService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = service;
    }

    @PostMapping
    public Ticket create(@RequestBody Ticket ticket) {
        return service.create(ticket);
    }

    @GetMapping
    public List<Ticket> list(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String priority,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String catCode,
            @RequestParam(required = false) String department) {
        return service.search(status, priority, keyword, catCode, department);
    }
    
    @GetMapping("/{code}")
    public Ticket detail(@PathVariable String code) {
        return service.findByCode(code);
    }

    @PutMapping("/{code}")
    public Ticket update(@PathVariable String code, @RequestBody Ticket ticket) {
        return service.update(code, ticket);
    }

    @DeleteMapping("/{code}")
    public void delete(@PathVariable String code) {
        service.delete(code);
    }
}
