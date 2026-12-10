package com.example.tictactoe.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TicTacToeController {

    @GetMapping(value = "/tictactoe", produces = "text/html")
    public String home() {

        return """
        <!DOCTYPE html>
        <html>
        <head>
            <title>Tic Tac Toe</title>

            <style>

            body{
                font-family:Arial;
                text-align:center;
                background:#f4f6f9;
                padding:40px;
            }

            h1{
                color:#6c5ce7;
            }

            .board{
                display:grid;
                grid-template-columns:repeat(3,100px);
                gap:10px;
                justify-content:center;
                margin-top:30px;
            }

            .cell{
                width:100px;
                height:100px;
                font-size:40px;
                cursor:pointer;
                border:none;
                background:white;
                box-shadow:0 0 10px rgba(0,0,0,0.2);
            }

            </style>
        </head>

        <body>

        <h1>Tic Tac Toe Service</h1>

        <h3 id="status">Player X Turn</h3>

        <div class="board">

            <button class="cell" onclick="move(this)"></button>
            <button class="cell" onclick="move(this)"></button>
            <button class="cell" onclick="move(this)"></button>

            <button class="cell" onclick="move(this)"></button>
            <button class="cell" onclick="move(this)"></button>
            <button class="cell" onclick="move(this)"></button>

            <button class="cell" onclick="move(this)"></button>
            <button class="cell" onclick="move(this)"></button>
            <button class="cell" onclick="move(this)"></button>

        </div>

        <script>

            let player='X';

            function move(cell){

                if(cell.innerHTML==''){

                    cell.innerHTML=player;

                    player=(player=='X')?'O':'X';

                    document.getElementById('status').innerHTML=
                    "Player "+player+" Turn";
                }
            }

        </script>

        </body>
        </html>
        """;
    }
}
