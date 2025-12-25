package com.example.demo.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Data Transfer Object (DTO) representing the message payload.
 * * IMPORTANT FOR DISTRIBUTED SYSTEMS:
 * When splitting the project, the Consumer must have this exact class in the 
 * exact same package (com.example.demo.models) so that the JMS converter 
 * can map the "_type" header correctly.
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor // Required by Jackson for deserialization
@ToString
public class Email {

    // The recipient's address - will be serialized into the JSON "to" field
    private String to;

    // The message content - will be serialized into the JSON "body" field
    private String body;
}