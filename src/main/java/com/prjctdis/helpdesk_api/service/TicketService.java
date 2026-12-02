package com.prjctdis.helpdesk_api.service;

import com.prjctdis.helpdesk_api.entity.Ticket;
import com.prjctdis.helpdesk_api.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TicketService {

    private final TicketRepository repo;

    public TicketService(TicketRepository repo) {
        this.repo = repo;
    }

    public Ticket create(Ticket ticket) {
        if (ticket.getStatus() == null || ticket.getStatus().isBlank()) {
            ticket.setStatus("OPEN");
        }
        if (ticket.getCreatedAt() == null) {
            ticket.setCreatedAt(LocalDate.now());
        }
        return repo.save(ticket);
    }

    public Ticket update(String code, Ticket updated) {
        Ticket existing = findByCode(code);
        existing.setCatCode(updated.getCatCode());
        existing.setReporterName(updated.getReporterName());
        existing.setDepartment(updated.getDepartment());
        existing.setSubject(updated.getSubject());
        existing.setDescription(updated.getDescription());
        existing.setPriority(updated.getPriority());
        if (updated.getStatus() != null && !updated.getStatus().isBlank()) {
            existing.setStatus(updated.getStatus());
        }
        return repo.save(existing);
    }

    public List<Ticket> search(String status, String priority, String keyword, String catCode, String department) {
        if (status != null && !status.isBlank() && priority != null && !priority.isBlank()) {
            return repo.findByStatusIgnoreCaseAndPriorityIgnoreCase(status, priority);
        }
        if (status != null && !status.isBlank()) {
            return repo.findByStatusIgnoreCase(status);
        }
        if (priority != null && !priority.isBlank()) {
            return repo.findByPriorityIgnoreCase(priority);
        }
        if (catCode != null && !catCode.isBlank()) {
            return repo.findByCatCodeIgnoreCase(catCode);
        }
        if (department != null && !department.isBlank()) {
            return repo.findByDepartmentIgnoreCase(department);
        }
        if (keyword != null && !keyword.isBlank()) {
            return repo.findBySubjectContainingIgnoreCase(keyword);
        }
        return repo.findAll();
    }

    public Ticket findByCode(String code) {
        return repo.findById(code)
                .orElseThrow(() -> new RuntimeException("Ticket tidak ditemukan: " + code));
    }

    public void delete(String code) {
        repo.deleteById(code);
    }
}
