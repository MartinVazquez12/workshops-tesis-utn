package com.ps.workshops.services;

import com.ps.workshops.dtos.NoticesDtos.GetNoticeDto;
import com.ps.workshops.dtos.NoticesDtos.PostNoticeDto;
import com.ps.workshops.entities.Workshop;
import com.ps.workshops.entities.WorkshopNotice;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


public interface WorkshopNoticeService {
    GetNoticeDto createWorkshopNotice(PostNoticeDto workshopNotice, MultipartFile file);
    List<GetNoticeDto> getWorkshopNoticesByWorkshopIdOrNoticeId(Long id, Long workshopId);
    void UpdateStatus(Long id, Boolean status);
}
