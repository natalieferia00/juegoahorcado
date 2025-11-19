package com.juegoahorcado;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Inicializar el juego con 7 intentos (la palabra es aleatoria)
        JuegoAhorcado juego = new JuegoAhorcado(7);

        System.out.println("--- ¡Ahorcado Avanzado! ---");
        System.out.println("La palabra tiene " + juego.getPalabraSecreta().length() + " letras.");

        // Bucle principal
        while (!juego.haGanado() && !juego.haPerdido()) {

            // Mostrar estado actual
            System.out.println("\nPalabra: " + juego.getPalabraActual());
            System.out.println("Letras usadas: " + juego.getLetrasIntentadas());
            System.out.println("Intentos restantes: " + juego.getIntentosRestantes());

            // 1. Pedir la letra
            System.out.print("Ingresa una letra: ");
            String entrada = scanner.next();

            if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Entrada inválida. Por favor, ingresa una sola letra.");
                continue;
            }

            char letra = entrada.charAt(0);

            // 2. Ejecutar la lógica del juego
            String resultado = juego.intentarLetra(letra);

            // 3. Mostrar el resultado
            switch (resultado) {
                case "ACIERTO":
                    System.out.println("¡Acierto! Letra revelada.");
                    break;
                case "FALLO":
                    System.out.println("Fallo. Te quedan " + juego.getIntentosRestantes() + " intentos.");
                    break;
                case "REPETIDA":
                    System.out.println("Ya intentaste la letra '" + letra + "'. No pierdes intento.");
                    break;
            }
        }

        // Resultados finales
        System.out.println("\n*** JUEGO TERMINADO ***");
        if (juego.haGanado()) {
            System.out.println("¡GANASTE! La palabra era: " + juego.getPalabraSecreta());
        } else {
            System.out.println("PERDISTE. La palabra secreta era: " + juego.getPalabraSecreta());
        }

        scanner.close();
    }
}