package com.curso.java.fundamentos;

/**
 * Ejercicio 01 — FizzBuzz
 *
 * OBJETIVO: Practicar estructuras de control (if/else, bucles) y operador módulo.
 * NIVEL: 🟢 Básico
 *
 * DESCRIPCIÓN:
 *   Dado un número entero n, devuelve una lista con los números del 1 al n
 *   pero con las siguientes reglas:
 *     - Si el número es divisible por 3 → "Fizz"
 *     - Si el número es divisible por 5 → "Buzz"
 *     - Si es divisible por ambos      → "FizzBuzz"
 *     - En caso contrario              → el número como String
 *
 * ENTRADA:  n = 15
 * SALIDA:   ["1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz"]
 *
 * RESTRICCIONES:
 *   - 1 <= n <= 10_000
 *   - No uses librerías externas
 *
 * PISTAS:
 *   - Primero evalúa el caso divisible por 3 Y 5 (orden importa).
 *   - El operador módulo es %
 *
 * PREGUNTAS DE ENTREVISTA RELACIONADAS:
 *   - ¿Por qué es importante evaluar "FizzBuzz" antes que "Fizz" y "Buzz" por separado?
 *   - ¿Cómo cambiaría tu solución si tuvieras que agregar "Jazz" para múltiplos de 7?
 *   - ¿Cuál es la complejidad temporal y espacial de tu solución?
 */
public class Ejercicio01_FizzBuzz {

    public String[] fizzBuzz(int n) {
        String[] resultado = new String[n];

        for (int i = 1; i <= n; i++) {
            // Primero evaluamos el caso combinado
            if (i % 3 == 0 && i % 5 == 0) {
                resultado[i - 1] = "FizzBuzz";
            } else if (i % 3 == 0) {
                resultado[i - 1] = "Fizz";
            } else if (i % 5 == 0) {
                resultado[i - 1] = "Buzz";
            } else {
                resultado[i - 1] = String.valueOf(i);
            }
        }

        return resultado;
    }
}
