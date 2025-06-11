package com.ps.workshops.services;

import com.ps.workshops.dtos.ReportsDtos.*;
import com.ps.workshops.dtos.VolunteerDtos.VolunteerReportDto;
import com.ps.workshops.dtos.WorkshopDtos.GetWorkshopDto;
import com.ps.workshops.dtos.WxUDtos.UserDto;
import com.ps.workshops.entities.EmailCount;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ReportService {
    AverageAgeDto getAverageAge();
    RegisteredUsersDto getInscriptosSobreRegistrados(); //Usuarios inscriptos del total de usuarios
    List<GetWorkshopDto> getWorkshopsOrderByEnrolledCount();
    EmailCount getEmailCount();
    //Cant voluntariados al mes(Mes/año) (FRONT)
    List<VolunteerReportDto> getVolunteerForReports();
    //Ganancias aprox talleres/cant subs
    List<WorkshopEarningsDto> getWorkshopEarningsForReports();
    //subs por periodo (con nombre taller)
    List<WxUReportDto> getWxUForReports();
    //Cant Avisos por taller(Mes/año) (FRONT)
    List<NoticesForReportsDto> getNoticesForReports();
}
