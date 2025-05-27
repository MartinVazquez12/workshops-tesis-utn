package com.ps.workshops.repositories;

import com.ps.workshops.entities.EmailBody;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailBodyRepository extends JpaRepository<EmailBody, Long> {
    EmailBody findByType(String type);
    boolean existsByType(String type);
}
