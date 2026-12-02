package com.prjctdis.helpdesk_api.controller;

import com.prjctdis.helpdesk_api.entity.TicketAssignee;
import com.prjctdis.helpdesk_api.service.TicketAssigneeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignees")
public class TicketAssigneeController {

    private final TicketAssigneeService service;

    public TicketAssigneeController(TicketAssigneeService service) {
        this.service = service;
    }

    @PostMapping
    public TicketAssignee create(@RequestBody TicketAssignee assignee) {
        return service.create(assignee);
    }

    @GetMapping
    public List<TicketAssignee> list(
            @RequestParam(required = false) String ticketCode,
            @RequestParam(required = false) String userId,
            @RequestParam(required = false) String role) {
        return service.search(ticketCode, userId, role);
    }

    @GetMapping("/{code}")
    public TicketAssignee detail(@PathVariable String code) {
        return service.findByCode(code);
    }

    @PutMapping("/{code}")
    public TicketAssignee update(@PathVariable String code, @RequestBody TicketAssignee assignee) {
        return service.update(code, assignee);
    }

    @DeleteMapping("/{code}")
    public void delete(@PathVariable String code) {
        service.delete(code);
    }
}
