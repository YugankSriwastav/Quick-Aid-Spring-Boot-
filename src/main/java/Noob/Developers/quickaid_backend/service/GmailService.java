package Noob.Developers.quickaid_backend.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class GmailService {

    @Autowired
    private JavaMailSender javaMailSender;

    // for use this we need configuration

    public void sendEmail(String to, String subject, String body){

        try{

            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);
            javaMailSender.send(message);
            // Esse humare gmail jo humne configure ki hai usse ek massage chala jane ke liye bilkul ready hai

        }catch(Exception exception){
            log.error("error while sending massage to gmail", exception);
        }
    }

}
