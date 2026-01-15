package com.example.demo.controllers;

import com.example.demo.models.Email;
import com.example.demo.services.Sender;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller that acts as the entry point for the Producer application.
 * It converts an incoming HTTP GET request into a JMS message.
 */
@RestController
public class EmailController {

    private final Sender sender;

    // Constructor injection: Spring provides the Sender service automatically.
    public EmailController(Sender sender) {
        this.sender = sender;
    }

    /**
     * Endpoint to trigger the email sending process.
     * Example URL: http://localhost:8081/send?to=user@example.com&body=HelloJMS
     * * @param to   The recipient email address from the URL parameter.
     * @param body The email content from the URL parameter.
     * @return A confirmation message sent back to the browser.
     */
    @GetMapping("/send")
    public String sendEmail(
            @RequestParam String to, 
            @RequestParam String body) {
        
        // 1. Create a new Email object from the request parameters.
        // 2. Hand it over to the Sender service to be put into the JMS queue.
        sender.send(new Email(to, body));
        
        // This response is sent back to the user immediately, 
        // even if the Consumer hasn't processed the message yet.
        return "Message successfully sent to the JMS queue!";
    }
}
