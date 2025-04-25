package com.ps.workshops.services.impl;

import com.ps.workshops.entities.WorkshopNotice;
import com.ps.workshops.services.WorkshopNoticeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkshopNoticeServiceImpl implements WorkshopNoticeService {
    @Override
    public WorkshopNotice createWorkshopNotice(WorkshopNotice workshopNotice) {
        return null;
    }

    @Override
    public List<WorkshopNotice> getWorkshopNoticesByWorkshop(Long workshopId) {
        return List.of();
    }

    @Override
    public WorkshopNotice getWorkshopNoticeById(Long id) {
        return null;
    }
}
