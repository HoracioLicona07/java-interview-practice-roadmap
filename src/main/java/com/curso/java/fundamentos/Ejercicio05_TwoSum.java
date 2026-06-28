package com.curso.java.fundamentos;

import java.util.HashMap;
import java.util.Map;

/**
 * Ejercicio 05 — Two Sum
 *
 * OBJETIVO: Aprender a usar HashMap para reducir complejidad de O(n²) a O(n).
 * NIVEL: 🟢 Básico → 🟡 Intermedio
 *
 * DESCRIPCIÓN:
 *   Dado un arreglo de enteros y un objetivo (target), devuelve los ÍNDICES
 *   de los dos números que suman el objetivo. Garantizado que existe exactamente
 *   una solución y no puedes usar el mismo elemento dos veces.
 *
 * ENTRADA:  nums=[2,7,11,15], target=9  → [0,1]  (porque 2+7=9)
 *           nums=[3,2,4],     target=6  → [1,2]  (porque 2+4=6)
 *           nums=[3,3],       target=6  → [0,1]
 *
 * RESTRICCIONES:
 *   - 2 <= nums.length <= 10_000
 *   - Solo existe una solución válida
 *
 * PISTAS:
 *   - Solución bruta: dos bucles anidados O(n²)
 *   - Solución óptima: usa un HashMap que guarde {valor → índice}
 *   - Para cada número pregunta: ¿su complemento (target - numero) ya está en el mapa?
 *
 * PREGUNTAS DE ENTREVISTA:
 *   - ¿Cuál es la complejidad temporal y espacial de cada solución?
 *   - ¿Por qué HashMap tiene búsqueda O(1) en promedio?
 *   - ¿Qué pasa si hay duplicados? ¿Cómo afecta tu lógica?
 */
public class Ejercicio05_TwoSum {

    // Solución bruta — O(n²) tiempo, O(1) espacio
    public int[] twoSumBruta(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        throw new IllegalArgumentException("No hay solución para los valores dados");
    }

    // Solución óptima con HashMap — O(n) tiempo, O(n) espacio
    public int[] twoSumOptimo(int[] nums, int target) {
        // Mapa: valor → índice donde está ese valor
        Map<Integer, Integer> visto = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complemento = target - nums[i];

            if (visto.containsKey(complemento)) {
                return new int[]{visto.get(complemento), i};
            }

            visto.put(nums[i], i);
        }

        throw new IllegalArgumentException("No hay solución para los valores dados");
    }
}
