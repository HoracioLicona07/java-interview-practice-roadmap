package com.curso.java.fundamentos;

/**
 * Ejercicio 03 — Secuencia Fibonacci
 *
 * OBJETIVO: Entender recursión vs iteración y memoización básica.
 * NIVEL: 🟢 Básico → 🟡 Intermedio (con memoización)
 *
 * DESCRIPCIÓN:
 *   La secuencia Fibonacci: 0, 1, 1, 2, 3, 5, 8, 13, 21, ...
 *   donde F(n) = F(n-1) + F(n-2), con F(0)=0 y F(1)=1.
 *
 *   Implementa tres versiones:
 *   1. Recursiva simple (ineficiente, O(2^n))
 *   2. Iterativa (eficiente, O(n))
 *   3. Con memoización (O(n) tiempo, O(n) espacio)
 *
 * ENTRADA:  n = 10
 * SALIDA:   55
 *
 * RESTRICCIONES:
 *   - 0 <= n <= 50
 *
 * PISTAS:
 *   - La versión recursiva simple recalcula el mismo valor muchas veces
 *   - Memoización = guardar resultados ya calculados en un HashMap o array
 *
 * PREGUNTAS DE ENTREVISTA:
 *   - ¿Qué es el stack overflow y cómo se relaciona con la recursión?
 *   - ¿Cuándo preferirías recursión sobre iteración?
 *   - ¿Qué es la programación dinámica y cómo aplica aquí?
 */
public class Ejercicio03_Fibonacci {

    // Versión 1: Recursiva — O(2^n) tiempo, O(n) espacio (call stack)
    public long fibRecursivo(int n) {
        if (n < 0) throw new IllegalArgumentException("n no puede ser negativo");
        if (n <= 1) return n;
        return fibRecursivo(n - 1) + fibRecursivo(n - 2);
    }

    // Versión 2: Iterativa — O(n) tiempo, O(1) espacio
    public long fibIterativo(int n) {
        if (n < 0) throw new IllegalArgumentException("n no puede ser negativo");
        if (n <= 1) return n;

        long anterior = 0;
        long actual = 1;

        for (int i = 2; i <= n; i++) {
            long siguiente = anterior + actual;
            anterior = actual;
            actual = siguiente;
        }

        return actual;
    }

    // Versión 3: Con memoización — O(n) tiempo, O(n) espacio
    private final long[] memo = new long[51];

    public long fibMemo(int n) {
        if (n < 0) throw new IllegalArgumentException("n no puede ser negativo");
        if (n <= 1) return n;
        if (memo[n] != 0) return memo[n]; // ya calculado

        memo[n] = fibMemo(n - 1) + fibMemo(n - 2);
        return memo[n];
    }
}
