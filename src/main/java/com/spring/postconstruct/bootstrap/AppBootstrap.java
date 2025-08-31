package com.spring.postconstruct.bootstrap;

import com.spring.postconstruct.services.EmailService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class AppBootstrap {

    private final EmailService emailService;

    public AppBootstrap(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostConstruct
    public void testEmailServer() {
        if (emailService.testEmail()) {
            System.out.println("Email Server is working Properly");
        } else {
            System.out.println("Email Server is not working");
        }
    }
}
