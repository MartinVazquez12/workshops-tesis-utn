package com.ps.workshops.services;

import com.ps.workshops.entities.Workshop;
import com.ps.workshops.entities.WorkshopNotice;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface WorkshopNoticeService {
    //TODO CREAR DTOS
    WorkshopNotice createWorkshopNotice(WorkshopNotice workshopNotice);
    List<WorkshopNotice> getWorkshopNoticesByWorkshop(Long workshopId);
    WorkshopNotice getWorkshopNoticeById(Long id);
}
