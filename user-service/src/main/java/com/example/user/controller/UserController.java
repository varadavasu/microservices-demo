package com.example.user.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping(value = "/users", produces = "text/html")
    public String users() {
        return """
        <!DOCTYPE html>
        <html>
        <head>
            <title>User Service</title>
            <style>
                body {
                    font-family: Arial, sans-serif;
                    background: #f5f7fa;
                    padding: 30px;
                }

                .card {
                    background: white;
                    padding: 20px;
                    border-radius: 10px;
                    max-width: 900px;
                    margin: auto;
                    box-shadow: 0 2px 10px rgba(0,0,0,0.2);
                }

                table {
                    width: 100%;
                    border-collapse: collapse;
                }

                th, td {
                    padding: 12px;
                    border-bottom: 1px solid #ddd;
                }

                th {
                    background: #0078d7;
                    color: white;
                }
            </style>
        </head>
        <body>

            <div class="card">
                <h1>User Management Service</h1>
                <h3>Registered Customers</h3>

                <table>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Status</th>
                    </tr>

                    <tr>
                        <td>101</td>
                        <td>John Smith</td>
                        <td>john@example.com</td>
                        <td>Active</td>
                    </tr>

                    <tr>
                        <td>102</td>
                        <td>Emma Watson</td>
                        <td>emma@example.com</td>
                        <td>Active</td>
                    </tr>

                    <tr>
                        <td>103</td>
                        <td>Robert Lee</td>
                        <td>robert@example.com</td>
                        <td>Premium</td>
                    </tr>
                </table>

            </div>

        </body>
        </html>
        """;
    }
}
