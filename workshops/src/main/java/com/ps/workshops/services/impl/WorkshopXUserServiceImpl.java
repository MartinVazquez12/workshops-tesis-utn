package com.ps.workshops.services.impl;

import com.ps.workshops.dtos.WorkshopDtos.GetWorkshopDto;
import com.ps.workshops.dtos.WxUDtos.PostWxUDto;
import com.ps.workshops.dtos.WxUDtos.UserDto;
import com.ps.workshops.entities.Workshop;
import com.ps.workshops.entities.WorkshopXUser;
import com.ps.workshops.repositories.WorkshopRepository;
import com.ps.workshops.repositories.WorkshopXUserRepository;
import com.ps.workshops.services.WorkshopXUserService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class WorkshopXUserServiceImpl implements WorkshopXUserService {

    private final WorkshopXUserRepository workshopXUserRepository;
    private final WorkshopRepository workshopRepository;
    private final ModelMapper modelMapper;

    public WorkshopXUserServiceImpl(WorkshopXUserRepository workshopXUserRepository, WorkshopRepository workshopRepository, ModelMapper modelMapper) {
        this.workshopXUserRepository = workshopXUserRepository;
        this.workshopRepository = workshopRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public PostWxUDto createWorkshopXUser(PostWxUDto workshopXUser) {
        if(workshopXUserRepository.existsByWorkshopIdAndUserId(workshopXUser.getWorkshopId(), workshopXUser.getUserId())) {
            throw new IllegalArgumentException("El usuario ya existe en ese taller");
        }

        WorkshopXUser workshopXUser1 = new WorkshopXUser();
        workshopXUser1.setUserId(workshopXUser.getUserId());
        workshopXUser1.setWorkshopId(workshopXUser.getWorkshopId());
        workshopXUser1.setEnrollmentDate(LocalDate.now());
        workshopXUser1.setExpirationDate(LocalDate.now().plusDays(30));

        workshopXUserRepository.save(workshopXUser1);
        Optional<Workshop> workshop = workshopRepository.findById(workshopXUser.getWorkshopId());
        if(workshop.isEmpty()) {
            return null;
        }
        workshop.get().setEnrolledCount(workshop.get().getEnrolledCount() + 1);
        workshopRepository.save(workshop.get());

        return workshopXUser;
    }

    @Override
    public List<GetWorkshopDto> getAllWorkshopsXUser(Long userId) {


        return List.of();
    }

    @Override
    public List<UserDto> getAllUsersXWorkshop(Long workshopId) {


        return List.of();
    }

    @Override
    public void deleteWorkshopXUser(Long userId) {

    }
}
