package com.ps.workshops.entities;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "volunteers_users")
@Data
public class VolunteerXUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Long userId;

    @Column
    private Long volunteerId;

    @Column
    private LocalDate joinedDate;

    @Column
    private String status; // pending / accepted / rejected / finished

    @Column(length = 600)
    private String postulation;
}
