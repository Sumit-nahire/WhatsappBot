package com.example.whatsappbot.controller;

import com.example.whatsappbot.model.MessageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
public class WebhookController {

    @PostMapping("/webhook")
    public String receiveMessage(@RequestBody MessageRequest request) {

        String userMessage = request.getMessage();
        
        // Log incoming message
        System.out.println("Received message: " + userMessage);

        if (userMessage.equalsIgnoreCase("Hi")) {
            return "Hello";
        } 
        else if (userMessage.equalsIgnoreCase("Bye")) {
            return "Goodbye";
        } 
        else {
            return "I don't understand.";
        }
    }
}
