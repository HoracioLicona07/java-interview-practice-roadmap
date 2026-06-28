package com.curso.java.fundamentos;

/**
 * Ejercicio 02 — Verificar Palíndromo
 *
 * OBJETIVO: Practicar manejo de Strings, índices y bucles.
 * NIVEL: 🟢 Básico
 *
 * DESCRIPCIÓN:
 *   Un palíndromo es una palabra o frase que se lee igual de izquierda
 *   a derecha que de derecha a izquierda (ignorando espacios, puntuación
 *   y mayúsculas/minúsculas).
 *   Implementa un método que devuelva true si el String dado es palíndromo.
 *
 * ENTRADA:  "racecar"    → true
 *           "A man a plan a canal Panama" → true
 *           "hello"      → false
 *
 * RESTRICCIONES:
 *   - Ignora espacios y caracteres no alfanuméricos
 *   - No distingue mayúsculas/minúsculas
 *   - No uses StringBuilder.reverse() (hazlo manual para practicar)
 *
 * PISTAS:
 *   - Usa dos índices: uno desde el inicio y otro desde el final
 *   - Limpia el String primero con regex: replaceAll("[^a-zA-Z0-9]", "")
 *
 * PREGUNTAS DE ENTREVISTA:
 *   - ¿Cuál es la diferencia entre == y .equals() para comparar Strings en Java?
 *   - ¿Cómo funciona el String pool en Java?
 *   - ¿Cuándo usarías StringBuilder en lugar de String?
 */
public class Ejercicio02_Palindromo {

    public boolean esPalindromo(String texto) {
        if (texto == null) return false;

        // Normalizar: solo alfanuméricos en minúsculas
        String limpio = texto.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        int izquierda = 0;
        int derecha = limpio.length() - 1;

        while (izquierda < derecha) {
            if (limpio.charAt(izquierda) != limpio.charAt(derecha)) {
                return false;
            }
            izquierda++;
            derecha--;
        }

        return true;
    }
}
