package com.prjctdis.helpdesk_api.repository;

import com.prjctdis.helpdesk_api.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, String> {

    List<Ticket> findByStatusIgnoreCase(String status);

    List<Ticket> findByPriorityIgnoreCase(String priority);

    List<Ticket> findBySubjectContainingIgnoreCase(String keyword);

    List<Ticket> findByStatusIgnoreCaseAndPriorityIgnoreCase(String status, String priority);

    List<Ticket> findByCatCodeIgnoreCase(String catCode);

    List<Ticket> findByDepartmentIgnoreCase(String department);
}
