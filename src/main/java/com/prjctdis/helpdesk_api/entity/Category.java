package com.prjctdis.helpdesk_api.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "categories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {

    @Id
    @Column(name = "cat_code", length = 5)
    private String catCode;

    @Column(name = "cat_name", nullable = false, length = 50)
    private String catName;

    @Column(name = "sla_hours", nullable = false)
    private Integer slaHours;
}