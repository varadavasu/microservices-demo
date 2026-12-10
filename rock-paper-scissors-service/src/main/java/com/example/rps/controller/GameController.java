package com.example.rps.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GameController {

    @GetMapping(value = "/rps", produces = "text/html")
    public String home() {

        return """
        <!DOCTYPE html>
        <html>
        <head>
            <title>Rock Paper Scissors</title>

            <style>

            body{
                font-family:Arial,sans-serif;
                background:#f5f6fa;
                text-align:center;
                padding:40px;
            }

            .container{
                max-width:800px;
                margin:auto;
                background:white;
                padding:30px;
                border-radius:10px;
                box-shadow:0 0 15px rgba(0,0,0,0.2);
            }

            button{
                font-size:20px;
                padding:15px;
                margin:10px;
                cursor:pointer;
            }

            h1{
                color:#6c5ce7;
            }

            #result{
                margin-top:20px;
                font-size:22px;
                font-weight:bold;
            }

            </style>
        </head>

        <body>

            <div class="container">

                <h1>Rock Paper Scissors Service</h1>

                <h3>Player 1 vs Player 2</h3>

                <button onclick="choose('Rock')">🪨 Rock</button>

                <button onclick="choose('Paper')">📄 Paper</button>

                <button onclick="choose('Scissors')">✂️ Scissors</button>

                <div id="result">
                    Select a move to begin
                </div>

            </div>

            <script>

            let playerOne = null;

            function choose(move){

                if(playerOne == null){

                    playerOne = move;

                    document.getElementById('result').innerHTML =
                    "Player 1 selected " + move +
                    "<br><br>Player 2 Turn";

                }

                else{

                    let playerTwo = move;

                    let result = "";

                    if(playerOne === playerTwo){

                        result = "Draw";

                    }

                    else if(

                    (playerOne==="Rock" && playerTwo==="Scissors") ||

                    (playerOne==="Paper" && playerTwo==="Rock") ||

                    (playerOne==="Scissors" && playerTwo==="Paper")

                    ){

                        result = "Player 1 Wins";

                    }

                    else{

                        result = "Player 2 Wins";

                    }

                    document.getElementById('result').innerHTML =
                    "<h2>" + result + "</h2>";

                    playerOne = null;
                }
            }

            </script>

        </body>
        </html>
        """;
    }
}
