package com.ps.workshops.services;

import com.ps.workshops.dtos.ReportsDtos.AverageAgeDto;
import com.ps.workshops.dtos.ReportsDtos.RegisteredUsersDto;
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
    //Ganancias aprox talleres

    //Cant subs por taller

    //Cant taller con mas ganancia/subs

    //TODO AÑADIR LOS METODOS SIGUIENTES ACA
    //Cant Avisos por taller(Mes/año) (FRONT)

    //Preguntas al FAQ
}



//List<UserDto> getNewRegisteredUsersInMonth(Long month, Long year); //Desde el front
//List<UserDto> getNewUsersInSelectedMonthAndYear(Long month, Long year); /Desde el front
