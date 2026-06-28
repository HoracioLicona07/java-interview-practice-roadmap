package com.curso.java.fundamentos;

/**
 * Ejercicio 08 — Subarreglo con Suma Máxima (Algoritmo de Kadane)
 *
 * OBJETIVO: Introducción a programación dinámica con una solución elegante.
 * NIVEL: 🟡 Intermedio
 *
 * DESCRIPCIÓN:
 *   Dado un arreglo de enteros (puede contener negativos), encuentra el
 *   subarreglo contiguo con la suma más grande y devuelve esa suma.
 *
 * ENTRADA:  [-2, 1, -3, 4, -1, 2, 1, -5, 4] → 6   (subarreglo: [4,-1,2,1])
 *           [1]                               → 1
 *           [-1, -2, -3]                      → -1  (el menos negativo)
 *
 * RESTRICCIONES:
 *   - El arreglo tiene al menos un elemento
 *   - No puedes usar un subarreglo vacío (devuelve el elemento mayor si todos son negativos)
 *
 * PISTAS:
 *   - En cada posición decide: ¿sigo extendiendo el subarreglo actual o empiezo uno nuevo?
 *   - sumaActual = max(nums[i], sumaActual + nums[i])
 *
 * PREGUNTAS DE ENTREVISTA:
 *   - ¿Qué es un algoritmo "greedy" y cómo se relaciona con Kadane?
 *   - ¿Puedes modificarlo para devolver también los índices del subarreglo?
 *   - ¿Cuál es la complejidad temporal y espacial?
 */
public class Ejercicio08_MaxSubarreglo {

    // Algoritmo de Kadane — O(n) tiempo, O(1) espacio
    public int maxSubarreglo(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("El arreglo no puede ser nulo o vacío");
        }

        int sumaActual = nums[0];
        int sumaMaxima = nums[0];

        for (int i = 1; i < nums.length; i++) {
            // ¿Es mejor empezar desde aquí o continuar el subarreglo anterior?
            sumaActual = Math.max(nums[i], sumaActual + nums[i]);
            sumaMaxima = Math.max(sumaMaxima, sumaActual);
        }

        return sumaMaxima;
    }

    // Versión extendida: también devuelve los índices
    public int[] maxSubarreglConIndices(int[] nums) {
        int sumaActual = nums[0], sumaMaxima = nums[0];
        int inicio = 0, fin = 0, tempInicio = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > sumaActual + nums[i]) {
                sumaActual = nums[i];
                tempInicio = i;
            } else {
                sumaActual += nums[i];
            }
            if (sumaActual > sumaMaxima) {
                sumaMaxima = sumaActual;
                inicio = tempInicio;
                fin = i;
            }
        }
        // Devuelve [suma, indiceInicio, indiceFin]
        return new int[]{sumaMaxima, inicio, fin};
    }
}
