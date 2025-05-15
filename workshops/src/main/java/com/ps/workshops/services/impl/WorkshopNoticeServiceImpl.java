package com.ps.workshops.services.impl;

import com.ps.workshops.dtos.NoticesDtos.GetNoticeDto;
import com.ps.workshops.dtos.NoticesDtos.PostNoticeDto;
import com.ps.workshops.entities.WorkshopNotice;
import com.ps.workshops.services.WorkshopNoticeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkshopNoticeServiceImpl implements WorkshopNoticeService {

    @Override
    public GetNoticeDto createWorkshopNotice(PostNoticeDto workshopNotice) {
        return null;
    }

    @Override
    public List<GetNoticeDto> getWorkshopNoticesByWorkshop(Long workshopId) {
        return List.of();
    }

    @Override
    public GetNoticeDto getWorkshopNoticeById(Long id) {
        return null;
    }
}
