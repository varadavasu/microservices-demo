package com.example.connectfour.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConnectFourController {

    @GetMapping(value = "/connectfour", produces = "text/html")
    public String home() {

        return """
        <!DOCTYPE html>
        <html>
        <head>

            <title>Connect Four</title>

            <style>

                body {
                    font-family: Arial, sans-serif;
                    background: #eef2f7;
                    text-align: center;
                    padding: 30px;
                }

                h1 {
                    color: #0984e3;
                }

                #status {
                    font-size: 20px;
                    margin-bottom: 20px;
                }

                .board {
                    display: grid;
                    grid-template-columns: repeat(7, 70px);
                    gap: 5px;
                    justify-content: center;
                    background: #1e90ff;
                    padding: 15px;
                    border-radius: 10px;
                    width: fit-content;
                    margin: auto;
                }

                .cell {
                    width: 70px;
                    height: 70px;
                    border-radius: 50%;
                    background: white;
                    cursor: pointer;
                }

                .red {
                    background: red;
                }

                .yellow {
                    background: gold;
                }

                button {
                    margin-top: 20px;
                    padding: 10px 20px;
                    border: none;
                    background: #0984e3;
                    color: white;
                    border-radius: 5px;
      
