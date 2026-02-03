package Noob.Developers.quickaid_backend.mailTesting;

import Noob.Developers.quickaid_backend.service.GmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class GmailServiceTesting {

    @Autowired
    private GmailService gmailService;

    @Test
    void sendMailTest(){
        gmailService.sendEmail(
                "yuganksriwastav@gmail.com",
                "Your account is created",
                "Thanks for your account"
        );
    }

}
