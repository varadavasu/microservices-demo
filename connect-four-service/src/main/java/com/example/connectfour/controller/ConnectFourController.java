package com.example.connectfour.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConnectFourController {

    @GetMapping("/connectfour")
    public String home() {
        return "<html>"
                + "<head><title>Connect Four</title></head>"
                + "<body style='font-family:Arial;text-align:center;'>"
                + "<h1>Connect Four Service</h1>"
                + "<h2>GameZone Microservice</h2>"
                + "<p>Connect Four is running successfully!</p>"
                + "</body>"
                + "</html>";
    }
}
