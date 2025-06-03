package com.ps.workshops.repositories;

import com.ps.workshops.entities.EmailCount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailCountRepository extends JpaRepository<EmailCount, Long> {
}
