package com.curso.java.fundamentos;

import java.util.Arrays;

/**
 * Ejercicio 04 — Verificar Anagramas
 *
 * OBJETIVO: Practicar manipulación de Strings y ordenamiento de arreglos.
 * NIVEL: 🟢 Básico
 *
 * DESCRIPCIÓN:
 *   Dos palabras son anagramas si contienen exactamente las mismas letras
 *   pero en diferente orden. Ejemplo: "listen" y "silent" son anagramas.
 *
 * ENTRADA:  "listen", "silent" → true
 *           "hello",  "world"  → false
 *           "Astronomer", "Moon starer" → true (ignorar espacios y case)
 *
 * RESTRICCIONES:
 *   - Ignorar espacios y mayúsculas/minúsculas
 *   - Solo letras del alfabeto inglés
 *
 * PISTAS:
 *   - Una forma: ordenar ambos Strings y comparar
 *   - Otra forma: contar la frecuencia de cada letra con un array int[26]
 *
 * PREGUNTAS DE ENTREVISTA:
 *   - ¿Cuál de las dos soluciones es más eficiente y por qué?
 *   - ¿Qué estructura de datos usarías si el alfabeto fuera Unicode completo?
 *   - ¿Cómo manejarías Strings nulos?
 */
public class Ejercicio04_Anagramas {

    // Solución 1: Ordenar y comparar — O(n log n)
    public boolean sonAnagramasOrdenando(String s1, String s2) {
        if (s1 == null || s2 == null) return false;

        String limpio1 = s1.replaceAll("\\s", "").toLowerCase();
        String limpio2 = s2.replaceAll("\\s", "").toLowerCase();

        if (limpio1.length() != limpio2.length()) return false;

        char[] arr1 = limpio1.toCharArray();
        char[] arr2 = limpio2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
    }

    // Solución 2: Contar frecuencias — O(n), más eficiente
    public boolean sonAnagramasFrecuencias(String s1, String s2) {
        if (s1 == null || s2 == null) return false;

        String limpio1 = s1.replaceAll("\\s", "").toLowerCase();
        String limpio2 = s2.replaceAll("\\s", "").toLowerCase();

        if (limpio1.length() != limpio2.length()) return false;

        int[] frecuencias = new int[26]; // una celda por letra del alfabeto

        for (char c : limpio1.toCharArray()) frecuencias[c - 'a']++;
        for (char c : limpio2.toCharArray()) frecuencias[c - 'a']--;

        for (int freq : frecuencias) {
            if (freq != 0) return false;
        }

        return true;
    }
}
