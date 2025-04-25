package com.ps.workshops.services.impl;

import com.ps.workshops.dtos.WorkshopDtos.*;
import com.ps.workshops.repositories.WorkshopRepository;
import com.ps.workshops.repositories.WorkshopTypeRepository;
import com.ps.workshops.services.WorkshopService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkshopServiceImpl implements WorkshopService {
    private final WorkshopRepository workshopRepository;
    private final WorkshopTypeRepository workshopTypeRepository;
    private final ModelMapper modelMapper;

    public WorkshopServiceImpl(WorkshopRepository workshopRepository, WorkshopTypeRepository workshopTypeRepository, ModelMapper modelMapper) {
        this.workshopRepository = workshopRepository;
        this.workshopTypeRepository = workshopTypeRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    public GetWorkshopDto createWorkshop(PostWorkshopDto postWorkshop) {
        //private Integer enrolledCount;//Se setea en 0
        //private String status; // Inicia en activo
        //private LocalDateTime createdAt;
        //private LocalDateTime deactivatedAt;

        return null;
    }

    @Override
    public List<GetWorkshopDto> getWorkshops(Long id) {
        return List.of();
    }

    @Override
    public GetWorkshopDto updateWorkshop(UpdateWorkshopDto workshop) {
        return null;
    }

    @Override
    public GetWorkshopDto updateStatus(UpdateStateWorkshopDto workshop) {
        //private LocalDateTime deactivatedAt; se setea con el .now()
        return null;
    }

    @Override
    public TypeDto createWorkshopType(TypeDto workshopType) {
        return null;
    }

    @Override
    public List<TypeDto> getWorkshopTypes(Long id) {
        return List.of();
    }
}
