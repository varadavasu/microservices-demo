package com.example.product.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    @GetMapping(value = "/products", produces = "text/html")
    public String home() {
        return """
        <!DOCTYPE html>
        <html>
        <head>
            <title>Product Service</title>
            <style>
                body {
                    font-family: Arial, sans-serif;
                    background-color: #f4fff4;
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
                h1 { color: #28A745; }
                h2 { color: green; }
            </style>
        </head>
        <body>
            <div class="card">
                <h1>Product Service</h1>
                <h2>✅ Running Successfully</h2>
                <p>Microservice: Product Catalogue</p>
                <p>Technology: Spring Boot</p>
                <p>CI/CD: Jenkins + Docker + Kubernetes + Argo CD</p>
            </div>
        </body>
        </html>
        """;
    }
}
