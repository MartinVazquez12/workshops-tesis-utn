package com.ps.workshops.services.impl;

import com.ps.workshops.clients.FileManagerClient;
import com.ps.workshops.dtos.NoticesDtos.GetNoticeDto;
import com.ps.workshops.dtos.NoticesDtos.PostNoticeDto;
import com.ps.workshops.entities.Picture;
import com.ps.workshops.entities.Workshop;
import com.ps.workshops.entities.WorkshopNotice;
import com.ps.workshops.repositories.PictureRepository;
import com.ps.workshops.repositories.WorkshopNoticeRepository;
import com.ps.workshops.repositories.WorkshopRepository;
import com.ps.workshops.services.PictureService;
import com.ps.workshops.services.WorkshopNoticeService;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class WorkshopNoticeServiceImpl implements WorkshopNoticeService {

    private final WorkshopNoticeRepository workshopNoticeRepository;
    private final WorkshopRepository workshopRepository;
    private final PictureRepository pictureRepository;
    private final PictureService pictureService;
    private final FileManagerClient fileManagerClient;

    public WorkshopNoticeServiceImpl(WorkshopNoticeRepository workshopNoticeRepository, WorkshopRepository workshopRepository, PictureRepository pictureRepository, PictureService pictureService, FileManagerClient fileManagerClient) {
        this.workshopNoticeRepository = workshopNoticeRepository;
        this.workshopRepository = workshopRepository;
        this.pictureRepository = pictureRepository;
        this.pictureService = pictureService;
        this.fileManagerClient = fileManagerClient;
    }

    @Override
    public GetNoticeDto createWorkshopNotice(PostNoticeDto workshopNotice, MultipartFile file) {
        Optional<Workshop> workshop = workshopRepository.findById(workshopNotice.getWorkshopId());
        if(workshop.isEmpty()) {
            throw new EntityNotFoundException("Workshop not found");
        }

        WorkshopNotice notice = new WorkshopNotice();
        notice.setWorkshop(workshop.get());
        //notice.setImage(workshopNotice.getImage());
        notice.setTitle(workshopNotice.getTitle());
        notice.setMessage(workshopNotice.getMessage());
        notice.setRol(workshopNotice.getRol());
        notice.setCreatedAt(LocalDateTime.now());
        notice.setDeactivatedAt(null);
        notice.setActive(true);

        String fileId = fileManagerClient.uploadFile(file);
        if (fileId == null) {
            throw new RuntimeException("Error uploading logo file");
        }
        
        WorkshopNotice noticeSaved = workshopNoticeRepository.save(notice);

        Picture picture = new Picture();
        picture.setPictureUrl(fileId);
        picture.setNotice(noticeSaved);

        pictureRepository.save(picture);

        noticeSaved.setPicture(picture);
        workshopNoticeRepository.save(noticeSaved);

        return toGetNotice(noticeSaved);
    }

    public GetNoticeDto toGetNotice(WorkshopNotice noticeSaved) {
        GetNoticeDto getNoticeDto = new GetNoticeDto();
        getNoticeDto.setWorkshopId(noticeSaved.getWorkshop().getId());
        //getNoticeDto.setImage(noticeSaved.getImage());
        getNoticeDto.setTitle(noticeSaved.getTitle());
        getNoticeDto.setMessage(noticeSaved.getMessage());
        getNoticeDto.setCreatedAt(noticeSaved.getCreatedAt());
        getNoticeDto.setDeactivatedAt(noticeSaved.getDeactivatedAt());
        getNoticeDto.setActive(noticeSaved.isActive());
        getNoticeDto.setId(noticeSaved.getId());
        getNoticeDto.setRol(noticeSaved.getRol());

        List<String> pictureUUIDs = pictureService.getUUIDsByNoticeId(noticeSaved.getId().intValue());
        if (!pictureUUIDs.isEmpty()) {
            getNoticeDto.setImage(pictureUUIDs.get(0));
        } else {
            // Opcional: setear un valor por defecto o dejarlo null
            getNoticeDto.setImage(null);
        }

        return getNoticeDto;
    }

    @Override
    public List<GetNoticeDto> getWorkshopNoticesByWorkshopIdOrNoticeId(Long id, Long workshopId) {
        List<GetNoticeDto> noticesDto = new ArrayList<>();
        
        if(id == null && workshopId == null) {
           List<WorkshopNotice> notices = workshopNoticeRepository.findAllByOrderByCreatedAtDesc();
           for(WorkshopNotice notice : notices) {
               GetNoticeDto getNoticeDto = toGetNotice(notice);
               noticesDto.add(getNoticeDto);
           }
        } else if (workshopId != null && id == null) {
            List<WorkshopNotice> notices = workshopNoticeRepository.getWorkshopNoticeByWorkshop_IdOrderByCreatedAtDesc(workshopId);
            for(WorkshopNotice notice : notices) {
                GetNoticeDto getNoticeDto = toGetNotice(notice);
                noticesDto.add(getNoticeDto);
            }
        }else if(workshopId == null) {
            List<WorkshopNotice> notices = workshopNoticeRepository.getWorkshopNoticeByIdOrderByCreatedAtDesc(id);
            for(WorkshopNotice notice : notices) {
                GetNoticeDto getNoticeDto = toGetNotice(notice);
                noticesDto.add(getNoticeDto);
            }
        }
        else {
            return null;
        }

        return noticesDto;
    }


    @Override
    public void UpdateStatus(Long id, Boolean status) {
        Optional<WorkshopNotice> notice = workshopNoticeRepository.findById(id);
        if(notice.isEmpty()) {
            throw new EntityNotFoundException("WorkshopNotice not found");
        }
        notice.get().setActive(status);
        notice.get().setDeactivatedAt(LocalDateTime.now());
        workshopNoticeRepository.save(notice.get());
    }
}
