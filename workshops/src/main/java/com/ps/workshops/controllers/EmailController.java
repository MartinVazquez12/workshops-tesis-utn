package com.ps.workshops.controllers;

import com.ps.workshops.dtos.NoticesDtos.EmailBodyDto;
import com.ps.workshops.dtos.NoticesDtos.EmailDto;
import com.ps.workshops.dtos.WxUDtos.UserDto;
import com.ps.workshops.entities.EmailBody;
import com.ps.workshops.entities.EmailCount;
import com.ps.workshops.repositories.EmailBodyRepository;
import com.ps.workshops.repositories.EmailCountRepository;
import com.ps.workshops.services.EmailService;
import jakarta.mail.internet.MimeMessage;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/email")
@CrossOrigin
public class EmailController {

    private final JavaMailSender mailSender;
    private final EmailService emailService;
    private final RestTemplate restTemplate;
    private final EmailBodyRepository emailBodyRepository;
    private final EmailCountRepository emailCountRepository;

    public EmailController(JavaMailSender mailSender, RestTemplate restTemplate, EmailBodyRepository emailBodyRepository, EmailService emailService, EmailCountRepository emailCountRepository) {
        this.mailSender = mailSender;
        this.restTemplate = restTemplate;
        this.emailBodyRepository = emailBodyRepository;
        this.emailService = emailService;
        this.emailCountRepository = emailCountRepository;
    }

    @PostMapping("/send-email")
    public String sendEmail(@RequestBody EmailDto configToEmail) {

        //OBTENGO EL USUARIO
        String url = "http://localhost:8081/user/get";
        ResponseEntity<List<UserDto>> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<UserDto>>() {}
        );

        List<UserDto> usersAPI = response.getBody();

        UserDto userToSend = new UserDto();
        for (UserDto user : usersAPI) {
            if(user.getId() == configToEmail.getUserId()){
                userToSend = user;
            }
        }
        //OBTENGO EL USUARIO

        //OBTENGO EL TEMPLATE DEL BODY
        EmailBody emailBody = emailBodyRepository.findByType(configToEmail.getTypeOfEmail());
        if(emailBody == null){
            return null;
        }

        //CONFIGURO PARA ENVIAR
        try{
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("gestion.talleres.municipales@gmail.com"); //Usuario que envia
            message.setTo(userToSend.getEmail()); //Usuario al que se lo envio
            message.setSubject(emailBody.getSubject()); //Titulo
            message.setText(emailBody.getText()); //Cuerpo del email

            mailSender.send(message);
            return "Email sent!!";
        }
        catch (Exception e){
            return e.getMessage();
        }
    }


    @PostMapping("/send-html-email")
    public String sendHTMLEmail(@RequestBody EmailDto configToEmail) {

        //OBTENGO EL USUARIO
        String url = "http://localhost:8081/user/get";
        ResponseEntity<List<UserDto>> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<UserDto>>() {}
        );

        List<UserDto> usersAPI = response.getBody();

        UserDto userToSend = new UserDto();
        for (UserDto user : usersAPI) {
            if(user.getId() == configToEmail.getUserId()){
                userToSend = user;
            }
        }
        //OBTENGO EL USUARIO

        //OBTENGO EL TEMPLATE DEL BODY
        EmailBody emailBody = emailBodyRepository.findByType(configToEmail.getTypeOfEmail());
        if(emailBody == null){
            return null;
        }

        //CONFIGURO PARA ENVIAR
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            // Usuario que envía
            helper.setFrom("gestion.talleres.municipales@gmail.com");

            // Usuario que recibe
            helper.setTo(userToSend.getEmail());

            // Título
            String subject;
            if(configToEmail.getTypeOfEmail().equals("CREADO")){
                subject = "!" + emailBody.getSubject() + " " + userToSend.getFirstName() + " " + userToSend.getLastName() + "!";
                helper.setSubject(subject);
            }
            else {
                subject = emailBody.getSubject();
                helper.setSubject(subject);
            }

            // Leer el template HTML
            String htmlTemplate = new String(
                    Files.readAllBytes(Paths.get("src/main/resources/templates/email-template.html")),
                    StandardCharsets.UTF_8
            );

            // Reemplazar placeholders
            String htmlContent = htmlTemplate
                    .replace("{{subject}}", subject)
                    .replace("{{text}}", emailBody.getText());

            // Setear el cuerpo del correo como HTML
            helper.setText(htmlContent, true);

            // Incluir el logo como recurso embebido
            File logoFile = new ClassPathResource("static/logo.jpg").getFile();
            helper.addInline("logoImage", logoFile);

            mailSender.send(message);
            Optional<EmailCount> emailCount = emailCountRepository.findById(1L);
            if(emailCount.isEmpty()){
                return null;
            }
            EmailCount count = emailCount.get();
            count.setTotalEmails(count.getTotalEmails() + 1);
            if(configToEmail.getTypeOfEmail().equals("CREADO")){
                count.setTotalNewAccounts(count.getTotalNewAccounts() + 1);
            }
            else {
                count.setTotalDelAccounts(count.getTotalDelAccounts() + 1);
            }
            emailCountRepository.save(count);
            return "Email sent!!";
        } catch (Exception e) {
            return e.getMessage();
        }

    }

    @PutMapping("/put")
    public ResponseEntity<EmailBodyDto> putEmail(@RequestBody EmailBodyDto emailBodyDto) {
        EmailBodyDto emailPut = emailService.updateEmailBody(emailBodyDto);
        if(emailPut == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(emailBodyDto);
    }

    @GetMapping("/get")
    public ResponseEntity<List<EmailBodyDto>> getEmails(@RequestParam(required = false) String type) {
        List<EmailBodyDto> emails = emailService.getAllEmails(type);
        if(emails == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(emails);
    }

}
