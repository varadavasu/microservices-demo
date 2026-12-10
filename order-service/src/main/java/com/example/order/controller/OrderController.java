package com.example.order.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @GetMapping(value = "/orders", produces = "text/html")
    public String orders() {

        return """
                <!DOCTYPE html>
                <html>
                <head>
                    <title>Order Management</title>

                    <style>

                        body{
                            font-family:Arial,sans-serif;
                            background:#fff8f2;
                            padding:30px;
                        }

                        .card{
                            background:white;
                            padding:30px;
                            border-radius:10px;
                            max-width:1000px;
                            margin:auto;
                            box-shadow:0 2px 10px rgba(0,0,0,0.2);
                        }

                        table{
                            width:100%;
                            border-collapse:collapse;
                        }

                        th{
                            background:#ff6f00;
                            color:white;
                            padding:12px;
                        }

                        td{
                            padding:12px;
                            border-bottom:1px solid #ddd;
                        }

                        .success{
                            color:green;
                            font-weight:bold;
                        }

                        .progress{
                            color:#ff9800;
                            font-weight:bold;
                        }

                    </style>

                </head>

                <body>

                    <div class="card">

                        <h1>Order Management Service</h1>
                        <h3>Recent Customer Orders</h3>

                        <table>

                            <tr>
                                <th>Order ID</th>
                                <th>Customer</th>
                                <th>Product</th>
                                <th>Status</th>
                            </tr>

                            <tr>
                                <td>ORD101</td>
                                <td>John Smith</td>
                                <td>Laptop</td>
                                <td class="success">Delivered</td>
                            </tr>

                            <tr>
                                <td>ORD102</td>
                                <td>Emma Watson</td>
                                <td>Monitor</td>
                                <td class="progress">In Transit</td>
                            </tr>

                            <tr>
                                <td>ORD103</td>
                                <td>Robert Lee</td>
                                <td>Keyboard</td>
                                <td class="success">Delivered</td>
                            </tr>

                        </table>

                    </div>

                </body>
                </html>
                """;
    }
}
