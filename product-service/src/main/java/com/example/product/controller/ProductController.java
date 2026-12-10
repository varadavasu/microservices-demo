package com.example.product.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    @GetMapping(value = "/products", produces = "text/html")
    public String products() {

        return """
                <!DOCTYPE html>
                <html>
                <head>
                    <title>Product Catalog</title>

                    <style>
                        body{
                            font-family: Arial, sans-serif;
                            background:#f5f6fa;
                            padding:30px;
                        }

                        .header{
                            text-align:center;
                            color:#2e7d32;
                        }

                        .container{
                            display:flex;
                            justify-content:center;
                            gap:20px;
                            flex-wrap:wrap;
                            margin-top:30px;
                        }

                        .card{
                            background:white;
                            width:250px;
                            padding:20px;
                            border-radius:10px;
                            box-shadow:0 2px 10px rgba(0,0,0,0.2);
                            text-align:center;
                        }

                        .price{
                            color:#28a745;
                            font-size:22px;
                            font-weight:bold;
                        }

                        button{
                            background:#28a745;
                            color:white;
                            border:none;
                            padding:10px 15px;
                            border-radius:5px;
                            cursor:pointer;
                        }
                    </style>

                </head>
                <body>

                    <div class="header">
                        <h1>Product Catalog Service</h1>
                        <h3>E-Commerce Microservice</h3>
                    </div>

                    <div class="container">

                        <div class="card">
                            <h2>Laptop</h2>
                            <p>Intel i7 | 16GB RAM</p>
                            <p class="price">₹55,000</p>
                            <button>Add To Cart</button>
                        </div>

                        <div class="card">
                            <h2>Monitor</h2>
                            <p>27 Inch Full HD</p>
                            <p class="price">₹12,000</p>
                            <button>Add To Cart</button>
                        </div>

                        <div class="card">
                            <h2>Keyboard</h2>
                            <p>Mechanical
