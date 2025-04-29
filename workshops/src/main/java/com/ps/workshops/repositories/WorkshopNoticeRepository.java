package com.ps.workshops.repositories;

import com.ps.workshops.entities.WorkshopNotice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkshopNoticeRepository extends JpaRepository<WorkshopNotice, Long> {
}
