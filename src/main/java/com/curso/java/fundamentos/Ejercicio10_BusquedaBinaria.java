package com.curso.java.fundamentos;

/**
 * Ejercicio 10 — Búsqueda Binaria
 *
 * OBJETIVO: Entender divide y vencerás y el principio de reducción del espacio de búsqueda.
 * NIVEL: 🟡 Intermedio
 *
 * DESCRIPCIÓN:
 *   Dado un arreglo ORDENADO de enteros y un valor objetivo (target),
 *   devuelve el índice donde se encuentra el target, o -1 si no existe.
 *   Implementa tanto la versión iterativa como la recursiva.
 *
 * ENTRADA:  nums=[-1, 0, 3, 5, 9, 12], target=9  → 4
 *           nums=[-1, 0, 3, 5, 9, 12], target=2  → -1
 *
 * RESTRICCIONES:
 *   - El arreglo está ordenado de forma ascendente
 *   - No hay duplicados
 *   - Complejidad objetivo: O(log n)
 *
 * PISTAS:
 *   - Mantén dos punteros: izquierda y derecha
 *   - El medio es (izquierda + derecha) / 2  — ¡cuidado con overflow para números grandes!
 *   - Forma segura: izquierda + (derecha - izquierda) / 2
 *
 * PREGUNTAS DE ENTREVISTA:
 *   - ¿Por qué la búsqueda binaria requiere que el arreglo esté ordenado?
 *   - ¿Cuántas comparaciones como máximo hace la búsqueda binaria en un arreglo de 1 millón de elementos?
 *   - ¿Cómo la modificarías para encontrar el primer elemento mayor que target?
 */
public class Ejercicio10_BusquedaBinaria {

    // Versión iterativa — O(log n) tiempo, O(1) espacio
    public int busquedaBinariaIterativa(int[] nums, int target) {
        if (nums == null || nums.length == 0) return -1;

        int izquierda = 0;
        int derecha = nums.length - 1;

        while (izquierda <= derecha) {
            // Evitamos overflow con esta forma en lugar de (i+d)/2
            int medio = izquierda + (derecha - izquierda) / 2;

            if (nums[medio] == target) {
                return medio;
            } else if (nums[medio] < target) {
                izquierda = medio + 1; // buscar en mitad derecha
            } else {
                derecha = medio - 1;   // buscar en mitad izquierda
            }
        }

        return -1; // no encontrado
    }

    // Versión recursiva — O(log n) tiempo, O(log n) espacio (call stack)
    public int busquedaBinariaRecursiva(int[] nums, int target) {
        return buscar(nums, target, 0, nums.length - 1);
    }

    private int buscar(int[] nums, int target, int izquierda, int derecha) {
        if (izquierda > derecha) return -1;

        int medio = izquierda + (derecha - izquierda) / 2;

        if (nums[medio] == target)  return medio;
        if (nums[medio] < target)   return buscar(nums, target, medio + 1, derecha);
        return buscar(nums, target, izquierda, medio - 1);
    }
}
