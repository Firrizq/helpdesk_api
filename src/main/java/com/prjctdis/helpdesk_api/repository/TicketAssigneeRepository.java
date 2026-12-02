package com.prjctdis.helpdesk_api.repository;

import com.prjctdis.helpdesk_api.entity.TicketAssignee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TicketAssigneeRepository extends JpaRepository<TicketAssignee, String> {

    List<TicketAssignee> findByTicketCode(String ticketCode);

    List<TicketAssignee> findByUserId(String userId);

    List<TicketAssignee> findByTicketCodeAndUserId(String ticketCode, String userId);

    List<TicketAssignee> findByAssignedRoleIgnoreCase(String assignedRole);
}
