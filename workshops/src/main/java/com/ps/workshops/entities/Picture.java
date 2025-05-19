package com.ps.workshops.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;


@Entity
@Table(name = "pictures")
@Data
@EqualsAndHashCode(exclude = {"workshop", "notice"})
public class Picture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String pictureUrl;

    // RELACIÓN CON WORKSHOP
    @OneToOne(mappedBy = "picture")
    private Workshop workshop;

    // RELACIÓN CON NOTICE
    @OneToOne(mappedBy = "picture")
    private WorkshopNotice notice;
}