package com.example.user.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping(value = "/users", produces = "text/html")
    public String home() {
        return """
        <!DOCTYPE html>
        <html>
        <head>
            <title>User Service</title>
            <style>
                body {
                    font-family: Arial, sans-serif;
                    background-color: #f0f8ff;
                    text-align: center;
                    padding-top: 100px;
                }
                .card {
                    background: white;
                    width: 500px;
                    margin: auto;
                    padding: 30px;
                    border-radius: 10px;
                    box-shadow: 0 4px 10px rgba(0,0,0,0.2);
                }
                h1 { color: #0078D7; }
                h2 { color: green; }
            </style>
        </head>
        <body>
            <div class="card">
                <h1>User Service</h1>
                <h2>✅ Running Successfully</h2>
                <p>Microservice: User Management</p>
                <p>Technology: Spring Boot</p>
                <p>CI/CD: Jenkins + Docker + Kubernetes + Argo CD</p>
            </div>
        </body>
        </html>
        """;
    }
}
