package com.juegoahorcado;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class JuegoAhorcadoTest {

    private JuegoAhorcado juego;
    private final String PALABRA_PRUEBA = "TEST";
    private final int INTENTOS_INICIALES = 3; // Usamos un número pequeño para probar la derrota

    /**
     * Inicializa un nuevo juego con la palabra "TEST" antes de cada prueba.
     */
    @BeforeEach
    void setUp() {
        // Usamos el constructor especial para pruebas
        juego = new JuegoAhorcado(PALABRA_PRUEBA, INTENTOS_INICIALES);
    }

    // --- PRUEBAS DE LA NUEVA LÓGICA ---

    @Test
    void testLetraRepetidaNoRestaIntento() {
        // Acierto la 'T'
        juego.intentarLetra('T');

        // Intento la 'T' de nuevo
        String resultadoRepetido = juego.intentarLetra('T');

        // 1. Debe retornar "REPETIDA"
        assertEquals("REPETIDA", resultadoRepetido, "Debe indicar que la letra es repetida.");
        // 2. Los intentos deben ser los mismos
        assertEquals(INTENTOS_INICIALES, juego.getIntentosRestantes(), "La letra repetida no debe restar intentos.");
    }

    @Test
    void testAcierto() {
        // La palabra es "TEST"
        String resultado = juego.intentarLetra('E');

        // 1. Debe retornar "ACIERTO"
        assertEquals("ACIERTO", resultado, "La letra 'E' debería ser un acierto.");
        // 2. La palabra debe actualizarse
        assertEquals("_E__", juego.getPalabraActual(), "La palabra actual debe ser '_E__'.");
        // 3. Los intentos no deben cambiar
        assertEquals(INTENTOS_INICIALES, juego.getIntentosRestantes(), "Un acierto no debe restar intentos.");
    }

    @Test
    void testFalloRestaIntento() {
        // La letra 'X' no está en "TEST"
        String resultado = juego.intentarLetra('X');

        // 1. Debe retornar "FALLO"
        assertEquals("FALLO", resultado, "La letra 'X' debería ser un fallo.");
        // 2. Los intentos deben disminuir en 1
        assertEquals(INTENTOS_INICIALES - 1, juego.getIntentosRestantes(), "Un fallo debe restar un intento.");
        // 3. La palabra no debe cambiar
        assertEquals("____", juego.getPalabraActual(), "La palabra no debe cambiar.");
    }

    @Test
    void testPerdida() {
        // La palabra es "TEST", Intentos iniciales: 3
        juego.intentarLetra('X'); // Intento 1 (2 restantes)
        juego.intentarLetra('Y'); // Intento 2 (1 restante)
        juego.intentarLetra('Z'); // Intento 3 (0 restante)

        // 1. Debe haber perdido
        assertTrue(juego.haPerdido(), "El juego debe reportar que ha perdido al agotar los intentos.");
        // 2. Los intentos deben ser cero
        assertEquals(0, juego.getIntentosRestantes(), "Los intentos restantes deben ser 0.");
        // 3. No debe haber ganado
        assertFalse(juego.haGanado(), "No debe haber ganado.");
    }

    @Test
    void testVictoria() {
        // La palabra es "TEST"
        juego.intentarLetra('T');
        juego.intentarLetra('E');
        juego.intentarLetra('S');

        // 1. Debe haber ganado
        assertTrue(juego.haGanado(), "El juego debe reportar que ha ganado.");
        // 2. La palabra debe estar completa
        assertEquals("TEST", juego.getPalabraActual(), "La palabra debe estar completamente adivinada.");
    }
}