package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.support.converter.MappingJackson2MessageConverter;
import org.springframework.jms.support.converter.MessageConverter;
import org.springframework.jms.support.converter.MessageType;

/**
 * Configuration class for JMS (Java Message Service) settings.
 * In a distributed system, this ensures the Producer and Consumer speak the same "language".
 */
@Configuration
public class JmsConfig {

    /**
     * Defines the strategy for converting Java objects to JMS messages.
     * This bean is used by JmsTemplate to automatically serialize POJOs into JSON.
     */
    @Bean 
    public MessageConverter jacksonJmsMessageConverter() {
        MappingJackson2MessageConverter converter = new MappingJackson2MessageConverter();
        
        // Tells Jackson to send the message as a plain TEXT message (JSON string)
        // rather than a binary ByteMessage.
        converter.setTargetType(MessageType.TEXT);
        
       // Crucial: Sets the property name that stores the Java class type information.
        // The Consumer uses this "_type" field in the JSON header to know 
        // that the incoming data should be mapped back to an 'Email' object.
        // By default, it stores the fully qualified class name: _type = "com.example.demo.models.Email"
        converter.setTypeIdPropertyName("_type");
        
        return converter;
    }
}