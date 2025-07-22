package com.ps.workshops.services.impl;

import com.ps.workshops.clients.FileManagerClient;
import com.ps.workshops.dtos.WorkshopDtos.*;
import com.ps.workshops.entities.Picture;
import com.ps.workshops.entities.Workshop;
import com.ps.workshops.entities.WorkshopAvailability;
import com.ps.workshops.entities.WorkshopType;
import com.ps.workshops.repositories.PictureRepository;
import com.ps.workshops.repositories.WorkshopRepository;
import com.ps.workshops.repositories.WorkshopTypeRepository;
import com.ps.workshops.services.PictureService;
import com.ps.workshops.services.WorkshopService;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class WorkshopServiceImpl implements WorkshopService {
    private final WorkshopRepository workshopRepository;
    private final WorkshopTypeRepository workshopTypeRepository;
    private final PictureRepository pictureRepository;
    private final PictureService pictureService;
    private final ModelMapper modelMapper;
    private final FileManagerClient fileManagerClient;

    public WorkshopServiceImpl(WorkshopRepository workshopRepository, WorkshopTypeRepository workshopTypeRepository, PictureRepository pictureRepository, PictureService pictureService, ModelMapper modelMapper, FileManagerClient fileManagerClient) {
        this.workshopRepository = workshopRepository;
        this.workshopTypeRepository = workshopTypeRepository;
        this.pictureRepository = pictureRepository;
        this.pictureService = pictureService;
        this.modelMapper = modelMapper;
        this.fileManagerClient = fileManagerClient;
    }


    @Override
    public GetWorkshopDto createWorkshop(PostWorkshopDto postWorkshop, MultipartFile file) {
        Optional<WorkshopType> type = workshopTypeRepository.findById(postWorkshop.getWorkshopType());
        if (type.isEmpty()) {
            throw new EntityNotFoundException("Type not found");
        }
        Workshop workshop = new Workshop();
        workshop.setName(postWorkshop.getName());
        workshop.setDescription(postWorkshop.getDescription());
        workshop.setMaxCapacity(postWorkshop.getMaxCapacity());
        workshop.setStartDate(postWorkshop.getStartDate());
        workshop.setEndDate(postWorkshop.getEndDate());
        workshop.setCreatedByEmployeeId(postWorkshop.getCreatedByEmployeeId());
//        workshop.setLogo(postWorkshop.getLogo());
        workshop.setPrice(postWorkshop.getPrice());

        workshop.setWorkshopType(type.get());
        workshop.setEnrolledCount(0);
        workshop.setStatus(true);
        workshop.setCreatedAt(LocalDateTime.now());
        workshop.setDeactivatedAt(null);

        //Guarda las disponibilidades con cascade
        for(AvailabilityDto availabilityDto : postWorkshop.getAvailabilities()) {
            WorkshopAvailability availability = new WorkshopAvailability();
            availability.setWorkshop(workshop);
            availability.setDayOfWeek(availabilityDto.getDayOfWeek());
            availability.setStartTime(availabilityDto.getStartTime());
            availability.setEndTime(availabilityDto.getEndTime());

            workshop.getAvailabilities().add(availability);
        }

        String fileId = fileManagerClient.uploadFile(file);
        if (fileId == null) {
            throw new RuntimeException("Error uploading logo file");
        }

        Workshop workshopSaved = workshopRepository.save(workshop);

        Picture picture = new Picture();
        picture.setPictureUrl(fileId);
        picture.setWorkshop(workshopSaved);

        pictureRepository.save(picture);

        workshopSaved.setPicture(picture);
        workshopRepository.save(workshopSaved);




        GetWorkshopDto getWorkshopDto = new GetWorkshopDto();
        getWorkshopDto.setId(workshopSaved.getId());
        getWorkshopDto.setName(workshopSaved.getName());
        getWorkshopDto.setDescription(workshopSaved.getDescription());
        getWorkshopDto.setMaxCapacity(workshopSaved.getMaxCapacity());
        getWorkshopDto.setEnrolledCount(workshopSaved.getEnrolledCount());
        getWorkshopDto.setStartDate(workshopSaved.getStartDate());
        getWorkshopDto.setEndDate(workshopSaved.getEndDate());
        getWorkshopDto.setStatus(workshopSaved.getStatus());
        getWorkshopDto.setCreatedByEmployeeId(workshopSaved.getCreatedByEmployeeId());
        //getWorkshopDto.setLogo(workshopSaved.getLogo());

        List<String> pictureUUIDs = pictureService.getUUIDsByWorkshopId(workshop.getId().intValue());
        if (!pictureUUIDs.isEmpty()) {
            getWorkshopDto.setLogo(pictureUUIDs.get(0));
        } else {
            // Opcional: setear un valor por defecto o dejarlo null
            getWorkshopDto.setLogo(null);
        }

        getWorkshopDto.setCreatedAt(workshopSaved.getCreatedAt());
        getWorkshopDto.setDeactivatedAt(workshopSaved.getDeactivatedAt());
        getWorkshopDto.setPrice(workshopSaved.getPrice());
        getWorkshopDto.setWorkshopType(workshopSaved.getWorkshopType().getType());
        getWorkshopDto.setAvailabilities(new ArrayList<>());
        for(WorkshopAvailability availability : workshopSaved.getAvailabilities()) {
            AvailabilityDto availabilityDto = new AvailabilityDto();
            availabilityDto.setDayOfWeek(availability.getDayOfWeek());
            availabilityDto.setStartTime(availability.getStartTime());
            availabilityDto.setEndTime(availability.getEndTime());
            getWorkshopDto.getAvailabilities().add(availabilityDto);
        }

        return getWorkshopDto;
    }

    @Override
    public List<GetWorkshopDto> getWorkshops(Long id) {
        List<GetWorkshopDto> workshops = new ArrayList<>();
        if(id == null) {
            List<Workshop> workshops1 = workshopRepository.findAll();
            for(Workshop workshop : workshops1) {
                GetWorkshopDto getWorkshopDto = new GetWorkshopDto();
                getWorkshopDto.setId(workshop.getId());
                getWorkshopDto.setName(workshop.getName());
                getWorkshopDto.setDescription(workshop.getDescription());
                getWorkshopDto.setMaxCapacity(workshop.getMaxCapacity());
                getWorkshopDto.setEnrolledCount(workshop.getEnrolledCount());
                getWorkshopDto.setStartDate(workshop.getStartDate());
                getWorkshopDto.setEndDate(workshop.getEndDate());
                getWorkshopDto.setStatus(workshop.getStatus());
                getWorkshopDto.setCreatedByEmployeeId(workshop.getCreatedByEmployeeId());
                //getWorkshopDto.setLogo(workshop.getLogo());

                List<String> pictureUUIDs = pictureService.getUUIDsByWorkshopId(workshop.getId().intValue());
                if (!pictureUUIDs.isEmpty()) {
                    getWorkshopDto.setLogo(pictureUUIDs.get(0));
                    System.out.println(getWorkshopDto.getLogo());
                } else {
                    // Opcional: setear un valor por defecto o dejarlo null
                    getWorkshopDto.setLogo(null);
                }

                getWorkshopDto.setCreatedAt(workshop.getCreatedAt());
                getWorkshopDto.setDeactivatedAt(workshop.getDeactivatedAt());
                getWorkshopDto.setPrice(workshop.getPrice());
                getWorkshopDto.setWorkshopType(workshop.getWorkshopType().getType());
                getWorkshopDto.setAvailabilities(new ArrayList<>());
                for(WorkshopAvailability availability : workshop.getAvailabilities()) {
                    AvailabilityDto availabilityDto = new AvailabilityDto();
                    availabilityDto.setDayOfWeek(availability.getDayOfWeek());
                    availabilityDto.setStartTime(availability.getStartTime());
                    availabilityDto.setEndTime(availability.getEndTime());
                    getWorkshopDto.getAvailabilities().add(availabilityDto);
                }
                workshops.add(getWorkshopDto);
            }
        }
        else{
            Optional<Workshop> workshop = workshopRepository.findById(id);
            if(workshop.isEmpty()) {
                throw new EntityNotFoundException("Workshop not found");
            }
            GetWorkshopDto getWorkshopDto = new GetWorkshopDto();
            getWorkshopDto.setId(workshop.get().getId());
            getWorkshopDto.setName(workshop.get().getName());
            getWorkshopDto.setDescription(workshop.get().getDescription());
            getWorkshopDto.setMaxCapacity(workshop.get().getMaxCapacity());
            getWorkshopDto.setEnrolledCount(workshop.get().getEnrolledCount());
            getWorkshopDto.setStartDate(workshop.get().getStartDate());
            getWorkshopDto.setEndDate(workshop.get().getEndDate());
            getWorkshopDto.setStatus(workshop.get().getStatus());
            getWorkshopDto.setCreatedByEmployeeId(workshop.get().getCreatedByEmployeeId());
            //getWorkshopDto.setLogo(workshop.get().getLogo());

            List<String> pictureUUIDs = pictureService.getUUIDsByWorkshopId(workshop.get().getId().intValue());
            if (!pictureUUIDs.isEmpty()) {
                getWorkshopDto.setLogo(pictureUUIDs.get(0));
            } else {
                // Opcional: setear un valor por defecto o dejarlo null
                getWorkshopDto.setLogo(null);
            }

            getWorkshopDto.setCreatedAt(workshop.get().getCreatedAt());
            getWorkshopDto.setDeactivatedAt(workshop.get().getDeactivatedAt());
            getWorkshopDto.setPrice(workshop.get().getPrice());
            getWorkshopDto.setWorkshopType(workshop.get().getWorkshopType().getType());
            getWorkshopDto.setAvailabilities(new ArrayList<>());
            for(WorkshopAvailability availability : workshop.get().getAvailabilities()) {
                AvailabilityDto availabilityDto = new AvailabilityDto();
                availabilityDto.setDayOfWeek(availability.getDayOfWeek());
                availabilityDto.setStartTime(availability.getStartTime());
                availabilityDto.setEndTime(availability.getEndTime());
                getWorkshopDto.getAvailabilities().add(availabilityDto);
            }
            workshops.add(getWorkshopDto);
        }

        return workshops;
    }

    @Override
    public GetWorkshopDto updateWorkshop(UpdateWorkshopDto workshop) {
        if(!workshopRepository.existsById(workshop.getId())){
            throw new EntityNotFoundException("Workshop not found");
        }

        Optional<Workshop> workshopE = workshopRepository.findById(workshop.getId());
        if(workshopE.isEmpty()) {
            throw new EntityNotFoundException("Workshop not found");
        }
        workshopE.get().setName(workshop.getName());
        workshopE.get().setDescription(workshop.getDescription());
        workshopE.get().setMaxCapacity(workshop.getMaxCapacity());
        workshopE.get().setEndDate(workshop.getEndDate());
        //workshopE.get().setLogo(workshop.getLogo());
        workshopE.get().setPrice(workshop.getPrice());

        Workshop updated = workshopRepository.save(workshopE.get());
        GetWorkshopDto getWorkshopDto = new GetWorkshopDto();
        getWorkshopDto.setId(updated.getId());
        getWorkshopDto.setName(updated.getName());
        getWorkshopDto.setDescription(updated.getDescription());
        getWorkshopDto.setMaxCapacity(updated.getMaxCapacity());
        getWorkshopDto.setEnrolledCount(updated.getEnrolledCount());
        getWorkshopDto.setStartDate(updated.getStartDate());
        getWorkshopDto.setEndDate(updated.getEndDate());
        getWorkshopDto.setStatus(updated.getStatus());
        getWorkshopDto.setCreatedByEmployeeId(updated.getCreatedByEmployeeId());
       // getWorkshopDto.setLogo(updated.getLogo());
        getWorkshopDto.setCreatedAt(updated.getCreatedAt());
        getWorkshopDto.setDeactivatedAt(updated.getDeactivatedAt());
        getWorkshopDto.setPrice(updated.getPrice());
        getWorkshopDto.setWorkshopType(updated.getWorkshopType().getType());

        return getWorkshopDto;
    }

    @Override
    public GetWorkshopDto updateStatus(UpdateStateWorkshopDto workshop) {
        //private LocalDateTime deactivatedAt; se setea con el .now()
        if(!workshopRepository.existsById(workshop.getId())){
            throw new EntityNotFoundException("Workshop not found");
        }

        Optional<Workshop> workshopE = workshopRepository.findById(workshop.getId());
        if(workshopE.isEmpty()) {
            throw new EntityNotFoundException("Workshop not found");
        }

        workshopE.get().setStatus(workshop.getStatus());
        workshopE.get().setDeactivatedAt(LocalDateTime.now());

        Workshop updated = workshopRepository.save(workshopE.get());
        GetWorkshopDto getWorkshopDto = new GetWorkshopDto();
        getWorkshopDto.setId(updated.getId());
        getWorkshopDto.setName(updated.getName());
        getWorkshopDto.setDescription(updated.getDescription());
        getWorkshopDto.setMaxCapacity(updated.getMaxCapacity());
        getWorkshopDto.setEnrolledCount(updated.getEnrolledCount());
        getWorkshopDto.setStartDate(updated.getStartDate());
        getWorkshopDto.setEndDate(updated.getEndDate());
        getWorkshopDto.setStatus(updated.getStatus());
        getWorkshopDto.setCreatedByEmployeeId(updated.getCreatedByEmployeeId());
        //getWorkshopDto.setLogo(updated.getLogo());
        getWorkshopDto.setCreatedAt(updated.getCreatedAt());
        getWorkshopDto.setDeactivatedAt(updated.getDeactivatedAt());
        getWorkshopDto.setPrice(updated.getPrice());
        getWorkshopDto.setWorkshopType(updated.getWorkshopType().getType());

        return getWorkshopDto;
    }

    @Override
    public TypeDto createWorkshopType(TypeDto workshopType) {
        WorkshopType type = workshopTypeRepository.findByType(workshopType.getType());
        if (type != null) {
            throw new IllegalArgumentException("Type already exists");
        }
        WorkshopType toSave = new WorkshopType();
        toSave.setType(workshopType.getType());
        WorkshopType saved = workshopTypeRepository.save(toSave);

        return modelMapper.map(saved, TypeDto.class);
    }

    @Override
    public List<TypeDto> getWorkshopTypes(Long id) {
        List<WorkshopType> workshopTypes;
        if(id == null) {
            workshopTypes = workshopTypeRepository.findAll();
        }
        else {
            Optional<WorkshopType> type = workshopTypeRepository.findById(id);
            if (type.isEmpty()) {
                throw new EntityNotFoundException("Type not found with id " + id);
            }
            workshopTypes = Arrays.asList(type.get());
        }

        List<TypeDto> workshopTypesDto = new ArrayList<>();
        for (WorkshopType workshopType : workshopTypes) {
            TypeDto typeDto = modelMapper.map(workshopType, TypeDto.class);
            workshopTypesDto.add(typeDto);
        }

        return workshopTypesDto;
    }
}
