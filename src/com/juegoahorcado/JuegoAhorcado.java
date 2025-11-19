package com.juegoahorcado;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class JuegoAhorcado {

    // Lista de palabras disponibles para el juego
    private static final List<String> PALABRAS_DISPONIBLES = Arrays.asList(
            "PROGRAMACION", "INTELIJ", "VARIABLE", "JAVA", "CODIGO", "COMPILADOR"
    );

    // Propiedades del juego
    private final String palabraSecreta;
    private char[] palabraAdivinada;
    private int intentosRestantes;
    private final Set<Character> letrasIntentadas;

    /**
     * Constructor 1 (USO PRINCIPAL): Selecciona una palabra al azar.
     */
    public JuegoAhorcado(int intentosIniciales) {
        Random random = new Random();
        int indice = random.nextInt(PALABRAS_DISPONIBLES.size());
        this.palabraSecreta = PALABRAS_DISPONIBLES.get(indice).toUpperCase();

        this.intentosRestantes = intentosIniciales;
        this.letrasIntentadas = new HashSet<>();

        this.palabraAdivinada = new char[this.palabraSecreta.length()];
        Arrays.fill(this.palabraAdivinada, '_');
    }

    /**
     * Constructor 2 (USO EN PRUEBAS): Permite establecer la palabra secreta.
     */
    public JuegoAhorcado(String palabra, int intentosIniciales) {
        this.palabraSecreta = palabra.toUpperCase();
        this.intentosRestantes = intentosIniciales;
        this.letrasIntentadas = new HashSet<>();
        this.palabraAdivinada = new char[this.palabraSecreta.length()];
        Arrays.fill(this.palabraAdivinada, '_');
    }

    /**
     * Intenta adivinar una letra, maneja aciertos, fallos y repeticiones.
     */
    public String intentarLetra(char letra) {
        char letraMayuscula = Character.toUpperCase(letra);
        boolean acierto = false;

        // 1. Verificar si la letra ya fue intentada
        if (letrasIntentadas.contains(letraMayuscula)) {
            return "REPETIDA";
        }

        // Agregar la letra al conjunto
        letrasIntentadas.add(letraMayuscula);

        // 2. Comprobar si la letra está en la palabra
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letraMayuscula) {
                palabraAdivinada[i] = letraMayuscula;
                acierto = true;
            }
        }

        // 3. Actualizar intentos si fue un fallo
        if (!acierto) {
            intentosRestantes--;
            return "FALLO";
        }

        return "ACIERTO";
    }

    // --- Métodos Getters y de Estado ---

    public String getPalabraActual() {
        return String.valueOf(palabraAdivinada);
    }

    public int getIntentosRestantes() {
        return intentosRestantes;
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }

    public boolean haGanado() {
        return getPalabraActual().equals(palabraSecreta);
    }

    public boolean haPerdido() {
        return intentosRestantes <= 0;
    }

    public String getLetrasIntentadas() {
        return letrasIntentadas.toString();
    }
}