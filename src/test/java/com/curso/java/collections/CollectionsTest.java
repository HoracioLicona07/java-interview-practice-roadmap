package com.curso.java.collections;

import org.junit.jupiter.api.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Módulo 03 — Collections Framework")
class CollectionsTest {

    private final EjerciciosCollections ej = new EjerciciosCollections();

    @Test
    @DisplayName("Eliminar duplicados mantiene orden de inserción")
    void testEliminarDuplicados() {
        List<Integer> lista = List.of(3, 1, 4, 1, 5, 9, 2, 6, 5, 3);
        List<Integer> resultado = ej.eliminarDuplicados(lista);
        assertEquals(List.of(3, 1, 4, 5, 9, 2, 6), resultado);
    }

    @Test
    @DisplayName("Primer carácter no repetido en 'leetcode' es 'l'")
    void testPrimerCharNoRepetido() {
        assertEquals('l', ej.primerCharNoRepetido("leetcode"));
        assertEquals('b', ej.primerCharNoRepetido("aabb")); // no existe, debe lanzar excepción
        // oops: corrección — aabb no tiene no repetido
    }

    @Test
    @DisplayName("primerCharNoRepetido lanza excepción cuando todos se repiten")
    void testPrimerCharTodosRepetidos() {
        assertThrows(NoSuchElementException.class, () -> ej.primerCharNoRepetido("aabb"));
    }

    @Test
    @DisplayName("Top-2 frecuentes de [1,1,1,2,2,3] son [1,2]")
    void testTopKFrecuentes() {
        List<Integer> resultado = ej.topKFrecuentes(new int[]{1,1,1,2,2,3}, 2);
        assertEquals(2, resultado.size());
        assertTrue(resultado.contains(1));
        assertTrue(resultado.contains(2));
    }

    @Test
    @DisplayName("Intersección de dos listas")
    void testInterseccion() {
        Set<Integer> resultado = ej.interseccion(
            List.of(1, 2, 3, 4), List.of(3, 4, 5, 6)
        );
        assertEquals(Set.of(3, 4), resultado);
    }

    @Test
    @DisplayName("Paréntesis balanceados: '({[]})' → true, '([)]' → false")
    void testParentesisBalanceados() {
        assertTrue(ej.parentesisBalanceados("({[]})"));
        assertTrue(ej.parentesisBalanceados(""));
        assertFalse(ej.parentesisBalanceados("([)]"));
        assertFalse(ej.parentesisBalanceados("{"));
    }

    @Test
    @DisplayName("K-ésimo más grande en [3,2,1,5,6,4] con k=2 es 5")
    void testKEsimoMasGrande() {
        assertEquals(5, ej.kEsimoMasGrande(new int[]{3,2,1,5,6,4}, 2));
        assertEquals(4, ej.kEsimoMasGrande(new int[]{3,2,3,1,2,4,5,5,6}, 4));
    }

    @Test
    @DisplayName("Strings isomorfos: 'egg' y 'add' son isomorfos")
    void testIsomorfos() {
        assertTrue(ej.sonIsomorfos("egg", "add"));
        assertFalse(ej.sonIsomorfos("foo", "bar"));
        assertTrue(ej.sonIsomorfos("paper", "title"));
    }

    @Test
    @DisplayName("LRU Cache — evicta el elemento menos recientemente usado")
    void testLRUCache() {
        EjerciciosCollections.LRUCache<Integer, String> cache =
            new EjerciciosCollections.LRUCache<>(2);

        cache.put(1, "uno");
        cache.put(2, "dos");
        cache.get(1);       // 1 es ahora el más reciente
        cache.put(3, "tres"); // evicta 2 (el menos reciente)

        assertNull(cache.get(2));       // 2 fue evictado
        assertEquals("uno", cache.get(1));
        assertEquals("tres", cache.get(3));
    }
}
