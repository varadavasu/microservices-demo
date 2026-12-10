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
            <title>Product Service</title>
            <style>
                body {
                    font-family: Arial;
                    background-color: #f5f5f5;
                    padding: 30px;
                }

                .card {
                    background: white;
                    padding: 20px;
                    max-width: 800px;
                    margin: auto;
                    border-radius: 10px;
                    box-shadow: 0px 2px 10px rgba(0,0,0,0.2);
                }

                table {
                    width: 100%;
                    border-collapse: collapse;
                }

                th, td {
                    padding: 12px;
                    border-bottom: 1px solid #ddd;
                    text-align: left;
                }

                th {
                    background: #28a745;
                    color: white;
                }
            </style>
        </head>

        <body>

            <div class="card">
                <h1>Product Catalog Service</h1>

                <table>
                    <tr>
                        <th>ID</th>
                        <th>Product</th>
                        <th>Price</th>
                    </tr>

                    <tr>
                        <td>1</td>
                        <td>Laptop</td>
                        <td>₹55,000</td>
                    </tr>

                    <tr>
                        <td>2</td>
                        <td>Monitor</td>
                        <td>₹12,000</td>
                    </tr>

                    <tr>
                        <td>3</td>
                        <td>Keyboard</td>
                        <td>₹2,000</td>
                    </tr>

                </table>

            </div>

        </body>
        </html>
        """;
    }
}
