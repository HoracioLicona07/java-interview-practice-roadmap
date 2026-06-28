package com.curso.java.fundamentos;

/**
 * Ejercicio 07 — Manipulación de Strings: Revertir palabras
 *
 * OBJETIVO: Dominar operaciones comunes con Strings que aparecen en entrevistas.
 * NIVEL: 🟢 Básico
 *
 * DESCRIPCIÓN:
 *   Dada una frase, devuelve la frase con las palabras en orden inverso.
 *   Las palabras individuales NO se deben revertir, solo su posición en la frase.
 *
 * ENTRADA:  "Hola mundo Java"       → "Java mundo Hola"
 *           "  espacios   extra  "  → "extra espacios"  (trimear)
 *           "una"                   → "una"
 *
 * RESTRICCIONES:
 *   - Manejar espacios múltiples entre palabras
 *   - Eliminar espacios al inicio y final
 *
 * PISTAS:
 *   - split("\\s+") divide por uno o más espacios
 *   - Puedes iterar el arreglo de atrás hacia adelante
 *   - String.join(" ", arreglo) une con espacios
 *
 * PREGUNTAS DE ENTREVISTA:
 *   - ¿Cuál es la diferencia entre String, StringBuilder y StringBuffer?
 *   - ¿Por qué String es inmutable en Java? ¿Qué ventajas tiene?
 *   - ¿Qué hace intern() en String?
 */
public class Ejercicio07_RevertirPalabras {

    public String revertirPalabras(String frase) {
        if (frase == null || frase.isBlank()) return "";

        // split("\\s+") maneja múltiples espacios; trim() quita los extremos
        String[] palabras = frase.trim().split("\\s+");

        StringBuilder resultado = new StringBuilder();

        for (int i = palabras.length - 1; i >= 0; i--) {
            resultado.append(palabras[i]);
            if (i > 0) resultado.append(" ");
        }

        return resultado.toString();
    }

    /**
     * Cuenta la frecuencia de cada carácter en un String.
     * También muy común en entrevistas.
     */
    public java.util.Map<Character, Integer> contarCaracteres(String texto) {
        java.util.Map<Character, Integer> frecuencias = new java.util.LinkedHashMap<>();

        for (char c : texto.toCharArray()) {
            frecuencias.put(c, frecuencias.getOrDefault(c, 0) + 1);
        }

        return frecuencias;
    }
}
