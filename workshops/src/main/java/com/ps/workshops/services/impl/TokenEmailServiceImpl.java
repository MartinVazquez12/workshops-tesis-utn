package com.ps.workshops.services.impl;

import com.ps.workshops.dtos.WxUDtos.UserDto;
import com.ps.workshops.entities.EmailBody;
import com.ps.workshops.entities.EmailCount;
import com.ps.workshops.entities.TokenEmail;
import com.ps.workshops.repositories.EmailBodyRepository;
import com.ps.workshops.repositories.EmailCountRepository;
import com.ps.workshops.repositories.TokenEmailRepository;
import com.ps.workshops.services.TokenEmailService;
import jakarta.mail.internet.MimeMessage;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

@Service
public class TokenEmailServiceImpl implements TokenEmailService {

    private final TokenEmailRepository tokenEmailRepository;
    private final EmailBodyRepository emailBodyRepository;
    private final RestTemplate restTemplate;
    private final JavaMailSender mailSender;
    private final EmailCountRepository emailCountRepository;

    public TokenEmailServiceImpl(TokenEmailRepository tokenEmailRepository, RestTemplate restTemplate, EmailBodyRepository emailBodyRepository, JavaMailSender mailSender, EmailCountRepository emailCountRepository) {
        this.tokenEmailRepository = tokenEmailRepository;
        this.restTemplate = restTemplate;
        this.emailBodyRepository = emailBodyRepository;
        this.mailSender = mailSender;
        this.emailCountRepository = emailCountRepository;
    }

    @Override
    public void processPasswordReset(String email) {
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
            if(user.getEmail().equalsIgnoreCase(email)) {
                userToSend = user;
            }
        }
        if (!userToSend.getEmail().equals(email)) {
            return;
        }

        String token = generateRandomString(email);
        //System.out.println(token);
        TokenEmail tokenEmail = new TokenEmail();
        tokenEmail.setToken(token);
        tokenEmail.setEmail(userToSend.getEmail());
        tokenEmail.setExpirationDate(LocalDateTime.now().plusHours(1));
        tokenEmailRepository.save(tokenEmail);

        //Enviar email
        String result = sendEmail(email, token);
    }

    private String generateRandomString(String email) {
        try {
            SecureRandom random = new SecureRandom();
            long timestamp = System.currentTimeMillis();
            int randomNum = random.nextInt(1_000_000);

            String raw = email + ":" + timestamp + ":" + randomNum;

            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(raw.getBytes());

            return Base64.getUrlEncoder().withoutPadding().encodeToString(hash);
        } catch (Exception e) {
            throw new RuntimeException("Error generando token", e);
        }
    }

    private String sendEmail(String email, String token) {
        EmailBody emailBody = emailBodyRepository.findByType("CAMBIOCONTRA");
        if(emailBody == null){
            return "error";
        }

        //CONFIGURO PARA ENVIAR
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            // Usuario que envía
            helper.setFrom("gestion.talleres.municipales@gmail.com");

            // Usuario que recibe
            helper.setTo(email);

            // Título
            String subject;
            subject = emailBody.getSubject();
            helper.setSubject(subject);


            // Leer el template HTML
            String htmlTemplate = new String(
                    Files.readAllBytes(Paths.get("src/main/resources/templates/email-template-contra.html")),
                    StandardCharsets.UTF_8
            );

            // Reemplazar placeholders
            //TODO LINK DE NGROK SI ESTA LEVANTADO
            String resetLinkHtml = "";
            if (token != null && !token.isBlank()) {
                //String link = "https://4ee4-190-11-137-58.ngrok-free.app/change-password?token=" + token;
                String link = "http://localhost:4200/change-password?token=" + token;
                resetLinkHtml = "<p>" +
                        "<a href=\"" + link + "\" style=\"display: inline-block; padding: 10px 20px; background-color: #009872; color: white; text-decoration: none; border-radius: 5px;\">" +
                        "Cambiar contraseña" +
                        "</a>" +
                        "</p>";
            }

            String htmlContent = htmlTemplate
                    .replace("{{subject}}", subject)
                    .replace("{{text}}", emailBody.getText())
                    .replace("{{resetLink}}", resetLinkHtml);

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
            count.setTotalChangePasswords(count.getTotalChangePasswords() + 1);
            emailCountRepository.save(count);
            return "";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    @Override
    public boolean tokenExists(String token) {
        TokenEmail tokenEmail = tokenEmailRepository.findByToken(token);
        return tokenEmail != null && tokenEmail.getExpirationDate().isAfter(LocalDateTime.now());
    }

    @Override
    public String validateTokenWithReturn(String token) {
        TokenEmail tokenEmail = tokenEmailRepository.findByToken(token);
        if(tokenEmail == null || tokenEmail.getExpirationDate().isBefore(LocalDateTime.now())){
            return "error";
        }
        return tokenEmail.getEmail();
    }

    @Scheduled(cron = "0 0 * * * *") // Cada hora
    public void cleanExpiredTokens() {
        tokenEmailRepository.deleteAllByExpirationDateBefore(LocalDateTime.now());
    }
}
