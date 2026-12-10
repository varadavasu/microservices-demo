
package com.example.connectfour.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/connect-four")
public class ConnectFourController {

    @GetMapping("/hello")
    public String hello() {
        return "Connect Four Service is running!";
    }
}
