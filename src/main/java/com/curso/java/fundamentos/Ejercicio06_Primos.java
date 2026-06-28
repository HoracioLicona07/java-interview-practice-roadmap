package com.curso.java.fundamentos;

/**
 * Ejercicio 06 — Número primo y Criba de Eratóstenes
 *
 * OBJETIVO: Practicar bucles, optimización de algoritmos y matemáticas básicas.
 * NIVEL: 🟢 Básico → 🟡 Intermedio
 *
 * DESCRIPCIÓN:
 *   1. esPrimo(n): devuelve true si n es un número primo.
 *   2. cribaEratostenes(n): devuelve todos los primos hasta n.
 *
 * ENTRADA:  esPrimo(7) → true | esPrimo(12) → false
 *           cribaEratostenes(20) → [2,3,5,7,11,13,17,19]
 *
 * RESTRICCIONES:
 *   - Para esPrimo: solo necesitas verificar hasta sqrt(n)
 *   - 1 no es primo por definición
 *
 * PISTAS:
 *   - Si n % i == 0 para algún i entre 2 y sqrt(n), no es primo.
 *   - La criba usa un boolean[] donde index = número, value = ¿es primo?
 *
 * PREGUNTAS DE ENTREVISTA:
 *   - ¿Por qué solo necesitas verificar hasta sqrt(n) para saber si n es primo?
 *   - ¿Cuál es la complejidad temporal de la criba de Eratóstenes?
 *   - ¿Cómo optimizarías para números muy grandes (como en criptografía)?
 */
public class Ejercicio06_Primos {

    public boolean esPrimo(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;

        // Solo verificamos divisores impares hasta sqrt(n)
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }

        return true;
    }

    public int[] cribaEratostenes(int limite) {
        if (limite < 2) return new int[0];

        boolean[] esPrimo = new boolean[limite + 1];
        java.util.Arrays.fill(esPrimo, true);
        esPrimo[0] = esPrimo[1] = false;

        for (int i = 2; i * i <= limite; i++) {
            if (esPrimo[i]) {
                // Marcar todos los múltiplos de i como no primos
                for (int j = i * i; j <= limite; j += i) {
                    esPrimo[j] = false;
                }
            }
        }

        return java.util.stream.IntStream.rangeClosed(2, limite)
                .filter(i -> esPrimo[i])
                .toArray();
    }
}
