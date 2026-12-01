package com.prjctdis.helpdesk_api.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "ticket_assignees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketAssignee {

    @Id
    @Column(name = "assign_code", length = 6)
    private String assignCode;

    @Column(name = "ticket_code", nullable = false, length = 6)
    private String ticketCode;

    @Column(name = "user_id", nullable = false, length = 5)
    private String userId;

    @Column(name = "assigned_role", nullable = false, length = 20)
    private String assignedRole;

    @Column(name = "assigned_at", nullable = false)
    private LocalDate assignedAt;

    @Column(name = "notes", length = 255)
    private String notes;
}