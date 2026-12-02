package com.prjctdis.helpdesk_api.service;

import com.prjctdis.helpdesk_api.entity.TicketAssignee;
import com.prjctdis.helpdesk_api.repository.TicketAssigneeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TicketAssigneeService {

    private final TicketAssigneeRepository repo;

    public TicketAssigneeService(TicketAssigneeRepository repo) {
        this.repo = repo;
    }

    public TicketAssignee create(TicketAssignee assignee) {
        if (assignee.getAssignedRole() == null || assignee.getAssignedRole().isBlank()) {
            assignee.setAssignedRole("SUPPORT");
        }
        if (assignee.getAssignedAt() == null) {
            assignee.setAssignedAt(LocalDate.now());
        }
        return repo.save(assignee);
    }

    public TicketAssignee update(String code, TicketAssignee updated) {
        TicketAssignee existing = findByCode(code);
        existing.setTicketCode(updated.getTicketCode());
        existing.setUserId(updated.getUserId());
        if (updated.getAssignedRole() != null && !updated.getAssignedRole().isBlank()) {
            existing.setAssignedRole(updated.getAssignedRole());
        }
        existing.setNotes(updated.getNotes());
        return repo.save(existing);
    }

    public List<TicketAssignee> search(String ticketCode, String userId, String role) {
        if (ticketCode != null && !ticketCode.isBlank() && userId != null && !userId.isBlank()) {
            return repo.findByTicketCodeAndUserId(ticketCode, userId);
        }
        if (ticketCode != null && !ticketCode.isBlank()) {
            return repo.findByTicketCode(ticketCode);
        }
        if (userId != null && !userId.isBlank()) {
            return repo.findByUserId(userId);
        }
        if (role != null && !role.isBlank()) {
            return repo.findByAssignedRoleIgnoreCase(role);
        }
        return repo.findAll();
    }

    public TicketAssignee findByCode(String code) {
        return repo.findById(code)
                .orElseThrow(() -> new RuntimeException("Data assignment tidak ditemukan: " + code));
    }

    public void delete(String code) {
        repo.deleteById(code);
    }
}
