package com.example.saludo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SaludoController {

    @GetMapping("/saluditos")
    public String saludar(){
        String mensaje = "Hola esto al parecer es un endpoint :P";
        return mensaje;
    }

    @GetMapping("/adiosito")
    public String despedirse(){
        String mensaje = "Adios esto fue un endpoint malavilloso";
        return mensaje;
    }

    @GetMapping("/adiosito_pancito")
    public String pancito(){
        String mensaje = "me gustan las tostadas con quesito y jamon";
        return mensaje;
    }

    @GetMapping("/hola boli")
    public String boli(){
        String mensaje = "funcionara????";
        return mensaje;
    }

    @GetMapping("/yio")
    public String presentarse() {
        String mensaje = """
    <!DOCTYPE html>
    <html>
    <head>
        <meta charset="UTF-8">
        <title>Presentación Cute</title>
        <link href="https://fonts.googleapis.com/css2?family=Patrick+Hand&family=Pacifico&family=Comic+Neue:wght@700&display=swap" rel="stylesheet">
        <style>
            body {
                background: linear-gradient(120deg, #FFDEE9, #B5FFFC); /* Fondo degradado cute */
                font-family: 'Patrick Hand', cursive;
                color: #4B0082; /* Morado oscuro bonito */
                text-align: center;
                padding: 50px;
            }
            h1 {
                font-family: 'Pacifico', cursive;
                color: #FF4500; /* Naranja vibrante */
                font-size: 3em;
                margin-bottom: 20px;
            }
            h2 {
                font-family: 'Comic Neue', sans-serif;
                color: #008B8B; /* Verde azulado */
            }
            p {
                font-size: 1.3em;
                line-height: 1.6;
                margin: 10px 0;
            }
            .emoji {
                font-size: 1.5em;
                margin: 5px;
            }
            button {
                background-color: #FFD700; /* Amarillo dorado */
                border: none;
                padding: 12px 25px;
                margin: 10px;
                font-size: 1em;
                border-radius: 12px;
                cursor: pointer;
                transition: transform 0.2s, background-color 0.3s;
                font-family: 'Patrick Hand', cursive;
            }
            button:hover {
                transform: scale(1.1);
                background-color: #FFA500; /* Naranja */
            }
            .hellokitty {
                margin-top: 40px;
                width: 250px;
                border-radius: 20px;
                box-shadow: 0 5px 15px rgba(0,0,0,0.2);
            }
        </style>
    </head>
    <body>
        <h1>¡Hola! 😺🐶</h1>
        <p>Me llamo <b>Joss</b> y tengo <b>20 años</b> 🎉</p>
        <p>Mis comidas favoritas son <b>tostadas, pizza, pollito, papas y cevichochito con fritadita</b> 🍕🍗🥔</p>
        <p>También adoro los <b>gatitos, perritos y los animales</b> 🐱🐶🐰</p>
        <p>Tengo fobia a los roedores 🐭😱, pero aún así me parecen interesantes</p>

        <h2>¡Adiooos! 🌸</h2>

        <!-- Imagen de Hello Kitty al final -->
        <img class="img" src="https://cdn.shopify.com/s/files/1/0635/8479/6761/files/gif-hello-kitty.webp?v=1747140687" alt="img">
    </body>
    </html>
    """;

        return mensaje;
    }



}
