package com.example.demo.services;

import com.example.demo.models.Email;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

/**
 * Service responsible for publishing messages to the JMS Broker.
 * In a distributed architecture, this class lives in the "Producer" application.
 */
@Service
public class Sender {

    // JmsTemplate is Spring's central class for JMS operations.
    // It simplifies code by handling connections and sessions for you.
    private final JmsTemplate jmsTemplate;
  
    // Constructor-based injection: Spring automatically provides the configured JmsTemplate.
    public Sender(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    /**
     * Sends an Email object to a specific queue.
     * @param email The POJO to be sent as a message.
     */
    public void send(Email email) {
        System.out.println("Sending an email message to: " + email.getTo());

        /* * convertAndSend performs three key steps:
         * 1. Uses the MessageConverter (Jackson) to transform the Java object into JSON.
         * 2. Wraps the JSON string into a standard JMS TextMessage.
         * 3. Dispatches the message to the destination named "mailbox".
         */
        jmsTemplate.convertAndSend("mailbox", email);
    }
}