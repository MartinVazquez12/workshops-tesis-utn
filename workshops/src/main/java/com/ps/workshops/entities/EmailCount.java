package com.ps.workshops.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "email_count")
@Data
public class EmailCount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    private Long totalEmails;
    @Column
    private Long totalNewAccounts;
    @Column
    private Long totalDelAccounts;
    @Column
    private Long totalChangePasswords;
}
