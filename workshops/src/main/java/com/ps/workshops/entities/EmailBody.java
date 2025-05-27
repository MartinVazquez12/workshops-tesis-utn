package com.ps.workshops.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "emailbodies")
@Data
public class EmailBody {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String subject;

    @Column
    private String text;

    @Column
    private String type;
}
