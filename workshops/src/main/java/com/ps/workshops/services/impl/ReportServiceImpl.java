package com.ps.workshops.services.impl;

import com.ps.workshops.dtos.ReportsDtos.*;
import com.ps.workshops.dtos.VolunteerDtos.VolunteerReportDto;
import com.ps.workshops.dtos.WorkshopDtos.GetWorkshopDto;
import com.ps.workshops.dtos.WxUDtos.UserDto;
import com.ps.workshops.entities.*;
import com.ps.workshops.repositories.*;
import com.ps.workshops.services.ReportService;
import org.modelmapper.ModelMapper;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class ReportServiceImpl implements ReportService {

    private final WorkshopRepository workshopRepository;
    private final WorkshopXUserRepository workshopXUserRepository;
    private final VolunteerXUserRepository volunteerXUserRepository;
    private final WorkshopNoticeRepository workshopNoticeRepository;
    private final VolunteerRepository volunteerRepository;
    private final EmailCountRepository emailCountRepository;
    private final ModelMapper modelMapper;
    private final RestTemplate restTemplate;

    public ReportServiceImpl(WorkshopRepository workshopRepository, WorkshopXUserRepository workshopXUserRepository, VolunteerXUserRepository volunteerXUserRepository, WorkshopNoticeRepository workshopNoticeRepository, ModelMapper modelMapper, RestTemplate restTemplate, EmailCountRepository emailCountRepository, VolunteerRepository volunteerRepository) {
        this.workshopRepository = workshopRepository;
        this.workshopXUserRepository = workshopXUserRepository;
        this.volunteerXUserRepository = volunteerXUserRepository;
        this.workshopNoticeRepository = workshopNoticeRepository;
        this.modelMapper = modelMapper;
        this.restTemplate = restTemplate;
        this.emailCountRepository = emailCountRepository;
        this.volunteerRepository = volunteerRepository;
    }

    public List<UserDto> getUsers() {
        String url = "http://localhost:8081/user/get";
        ResponseEntity<List<UserDto>> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<UserDto>>() {}
        );

        return response.getBody();
    }

    @Override
    public AverageAgeDto getAverageAge() {
        List<UserDto> users = getUsers();
        List<Double> ages = new ArrayList<>();
        List<UserAgeDto> userAgeDtos = new ArrayList<>();
        for (UserDto userDto : users) {
            LocalDate birthDate = userDto.getBirthDate();
            if(birthDate != null) {
                int age = Period.between(birthDate, LocalDate.now()).getYears();
                ages.add((double) age);
                UserAgeDto userAgeDto = new UserAgeDto();
                userAgeDto.setName(userDto.getFirstName() + " " + userDto.getLastName());
                userAgeDto.setAge((long) age);
                userAgeDto.setEmail(userDto.getEmail());
                userAgeDtos.add(userAgeDto);
            }
        }

        if(ages.isEmpty()){
            return null;
        }

        double sum = 0.0;
        for(Double age : ages){
            sum += age;
        }

        AverageAgeDto averageAgeDto = new AverageAgeDto();
        averageAgeDto.setAverageAge(sum / ages.size());
        averageAgeDto.setAllUsers(userAgeDtos);

        return averageAgeDto;
    }

    @Override
    public RegisteredUsersDto getInscriptosSobreRegistrados() {
        List<UserDto> users = getUsers();
        long countTotalUsers = users.size();
        long countRegistered = workshopXUserRepository.countDistinctActiveUsers();

        RegisteredUsersDto registeredUsersDto = new RegisteredUsersDto();
        registeredUsersDto.setTotalUsers(countTotalUsers);
        registeredUsersDto.setRegistered(countRegistered);
        registeredUsersDto.setAverage((double)countRegistered/countTotalUsers);

        return registeredUsersDto;
    }

    @Override
    public List<GetWorkshopDto> getWorkshopsOrderByEnrolledCount() {
        List<Workshop> workshops = workshopRepository.getWorkshopByStatusOrderByEnrolledCountDesc(true);
        if(workshops.isEmpty()){
            return null;
        }
        List<GetWorkshopDto> getWorkshopDtos = new ArrayList<>();
        for(Workshop workshop : workshops){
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
            // getWorkshopDto.setLogo(updated.getLogo());
            getWorkshopDto.setCreatedAt(workshop.getCreatedAt());
            getWorkshopDto.setDeactivatedAt(workshop.getDeactivatedAt());
            getWorkshopDto.setPrice(workshop.getPrice());
            getWorkshopDto.setWorkshopType(workshop.getWorkshopType().getType());
            getWorkshopDtos.add(getWorkshopDto);
        }
        return getWorkshopDtos;
    }

    @Override
    public EmailCount getEmailCount() {
        Optional<EmailCount> emailCountOptional = emailCountRepository.findById(1L);
        return emailCountOptional.orElse(null);
    }

    @Override
    public List<VolunteerReportDto> getVolunteerForReports() {
        List<VolunteerXUser> volunteerXUsers = volunteerXUserRepository.findAll();
        List<UserDto> users = getUsers();
        List<Volunteer> volunteers = volunteerRepository.findAll();

        Map<Long, UserDto> userMap = users.stream()
                .collect(Collectors.toMap(UserDto::getId, Function.identity()));

        Map<Long, Volunteer> volunteerMap = volunteers.stream()
                .collect(Collectors.toMap(Volunteer::getId, Function.identity()));

        List<VolunteerReportDto> volunteerReportDtos = new ArrayList<>();

        for (VolunteerXUser volunteerXUser : volunteerXUsers) {
            UserDto user = userMap.get(volunteerXUser.getUserId());
            Volunteer volunteer = volunteerMap.get(volunteerXUser.getVolunteerId());

            if (user != null && volunteer != null) {
                Workshop workshop = volunteer.getWorkshop();

                VolunteerReportDto dto = new VolunteerReportDto();
                dto.setFullName(user.getFirstName() + " " + user.getLastName());
                dto.setWorkshopName(workshop != null ? workshop.getName() : "Sin taller");
                dto.setJoinedDate(volunteerXUser.getJoinedDate());

                volunteerReportDtos.add(dto);
            }
        }

        return volunteerReportDtos;
    }

    @Override
    public List<WorkshopEarningsDto> getWorkshopEarningsForReports() {
        List<Workshop> workshops = workshopRepository.findAll();
        List<WorkshopEarningsDto> workshopEarningsDtos = new ArrayList<>();

        for(Workshop workshop : workshops){
            WorkshopEarningsDto dto = new WorkshopEarningsDto();
            dto.setName(workshop.getName());
            dto.setWorkshopType(workshop.getWorkshopType().getType());
            dto.setStatus(workshop.getStatus());
            List<WorkshopXUser> workshopXUsers = workshopXUserRepository.findByWorkshopIdAndStatus(workshop.getId(), "ACTIVO");
            dto.setEarningsAprox(workshop.getPrice() * workshopXUsers.size());
            dto.setEnrolledCount((long) workshopXUsers.size());
            workshopEarningsDtos.add(dto);
        }

        return workshopEarningsDtos;
    }

    @Override
    public List<WxUReportDto> getWxUForReports() {
        List<WorkshopXUser> workshopXUsers = workshopXUserRepository.findAll();
        List<WxUReportDto> wxUReportDtos = new ArrayList<>();

        List<UserDto> users = getUsers();
        List<Workshop> workshops = workshopRepository.findAll();

        Map<Long, UserDto> userMap = users.stream()
                .collect(Collectors.toMap(UserDto::getId, Function.identity()));

        Map<Long, Workshop> worshopMap = workshops.stream()
                .collect(Collectors.toMap(Workshop::getId, Function.identity()));

        for(WorkshopXUser workshopXUser : workshopXUsers){
            UserDto user = userMap.get(workshopXUser.getUserId());
            Workshop workshop = worshopMap.get(workshopXUser.getWorkshopId());

            if (user != null && workshop != null) {
                WxUReportDto dto = new WxUReportDto();
                dto.setFullName(user.getFirstName() + " " + user.getLastName());
                dto.setWorkshopName(workshop.getName());
                dto.setStatus(workshopXUser.getStatus());
                dto.setEnrollmentDate(workshopXUser.getEnrollmentDate());
                wxUReportDtos.add(dto);
            }
        }

        return wxUReportDtos;
    }

    @Override
    public List<NoticesForReportsDto> getNoticesForReports() {
        List<WorkshopNotice> notices = workshopNoticeRepository.findAll();
        List<NoticesForReportsDto> noticesForReportsDtos = new ArrayList<>();
        for(WorkshopNotice notice : notices){
            NoticesForReportsDto dto = new NoticesForReportsDto();
            dto.setWorkshopName(notice.getWorkshop().getName());
            dto.setActive(notice.isActive());
            dto.setTitle(notice.getTitle());
            dto.setCreatedAt(notice.getCreatedAt());
            noticesForReportsDtos.add(dto);
        }

        return noticesForReportsDtos;
    }


}
