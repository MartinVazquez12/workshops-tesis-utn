package com.ps.workshops.controllers;

import com.ps.workshops.dtos.ReportsDtos.*;
import com.ps.workshops.dtos.VolunteerDtos.VolunteerReportDto;
import com.ps.workshops.dtos.WorkshopDtos.GetWorkshopDto;
import com.ps.workshops.dtos.WxUDtos.UserDto;
import com.ps.workshops.entities.EmailCount;
import com.ps.workshops.services.ReportService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/report")
@CrossOrigin
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/average-age")
    public ResponseEntity<AverageAgeDto> averageAge(){
        AverageAgeDto averageAge = reportService.getAverageAge();
        if(averageAge == null){
            return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(averageAge, HttpStatus.OK);
    }

    @GetMapping("/average-registered")
    public ResponseEntity<RegisteredUsersDto> averageRegistered(){
        RegisteredUsersDto averageRegistered = reportService.getInscriptosSobreRegistrados();
        if(averageRegistered == null){
            return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(averageRegistered, HttpStatus.OK);
    }

    @GetMapping("/order-by-enr-cnt")
    public ResponseEntity<List<GetWorkshopDto>> getWorkshopsOrderByEnrolledCount(){
        List<GetWorkshopDto> workshops = reportService.getWorkshopsOrderByEnrolledCount();
        if(workshops == null){
            return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(workshops, HttpStatus.OK);
    }

    @GetMapping("/email-count")
    public ResponseEntity<EmailCount> getCountEmails(){
        EmailCount emailCount = reportService.getEmailCount();
        if(emailCount == null){
            return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(emailCount, HttpStatus.OK);
    }

    @GetMapping("/volunteer-info")
    public ResponseEntity<List<VolunteerReportDto>> getVolunteerForReports(){
        List<VolunteerReportDto> volunteers = reportService.getVolunteerForReports();
        if(volunteers == null){
            return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(volunteers, HttpStatus.OK);
    }

    @GetMapping("/earnings")
    public ResponseEntity<List<WorkshopEarningsDto>> getWorkshopsEarnings(){
        List<WorkshopEarningsDto> earnings = reportService.getWorkshopEarningsForReports();
        if(earnings == null){
            return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(earnings, HttpStatus.OK);
    }

    @GetMapping("/all-subs")
    public ResponseEntity<List<WxUReportDto>> getWxUsReports(){
        List<WxUReportDto> wxus = reportService.getWxUForReports();
        if(wxus == null){
            return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(wxus, HttpStatus.OK);
    }

    @GetMapping("/notices") //TODO CARGAR DATOS
    public ResponseEntity<List<NoticesForReportsDto>> getWorkshopsNotices(){
        List<NoticesForReportsDto> notices = reportService.getNoticesForReports();
        if(notices == null){
            return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(notices, HttpStatus.OK);
    }

}
