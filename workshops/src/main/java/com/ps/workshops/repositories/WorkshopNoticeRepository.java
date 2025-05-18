package com.ps.workshops.repositories;

import com.ps.workshops.entities.WorkshopNotice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkshopNoticeRepository extends JpaRepository<WorkshopNotice, Long> {
    List<WorkshopNotice> findAllByOrderByCreatedAtDesc();

    List<WorkshopNotice> getWorkshopNoticeByWorkshop_IdOrderByCreatedAtDesc(Long workshopId);

    List<WorkshopNotice> getWorkshopNoticeByIdOrderByCreatedAtDesc(Long id);

}
