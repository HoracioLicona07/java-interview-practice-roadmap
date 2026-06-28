package com.curso.java.algoritmos;

import org.junit.jupiter.api.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Módulo 09 — Algoritmos Comunes de Entrevistas")
class AlgoritmosTest {

    private final EjerciciosAlgoritmos ej = new EjerciciosAlgoritmos();

    @Test
    @DisplayName("MergeSort ordena correctamente")
    void testMergeSort() {
        assertArrayEquals(new int[]{1, 2, 3, 5, 6}, ej.mergeSort(new int[]{3, 1, 6, 5, 2}));
        assertArrayEquals(new int[]{}, ej.mergeSort(new int[]{}));
        assertArrayEquals(new int[]{1}, ej.mergeSort(new int[]{1}));
    }

    @Test
    @DisplayName("BST: insertar y buscar")
    void testBST() {
        EjerciciosAlgoritmos.BST bst = new EjerciciosAlgoritmos.BST();
        bst.insertar(5); bst.insertar(3); bst.insertar(7); bst.insertar(1);

        assertTrue(bst.buscar(3));
        assertFalse(bst.buscar(99));
    }

    @Test
    @DisplayName("BST: recorrido in-order devuelve elementos ordenados")
    void testBSTInOrder() {
        EjerciciosAlgoritmos.BST bst = new EjerciciosAlgoritmos.BST();
        for (int n : new int[]{5, 3, 7, 1, 4, 6, 8}) bst.insertar(n);

        assertEquals(List.of(1, 3, 4, 5, 6, 7, 8), bst.inOrder());
    }

    @Test
    @DisplayName("BST: esValido() detecta árboles incorrectos")
    void testBSTValido() {
        EjerciciosAlgoritmos.BST bst = new EjerciciosAlgoritmos.BST();
        bst.insertar(5); bst.insertar(2); bst.insertar(8);
        assertTrue(bst.esValido());
    }

    @Test
    @DisplayName("BFS visita nodos en orden de nivel")
    void testBFS() {
        EjerciciosAlgoritmos.Grafo g = new EjerciciosAlgoritmos.Grafo(5);
        g.agregarArista(0, 1); g.agregarArista(0, 2);
        g.agregarArista(1, 3); g.agregarArista(2, 4);

        List<Integer> bfs = g.bfs(0);
        assertEquals(0, bfs.get(0));
        assertTrue(bfs.indexOf(1) < bfs.indexOf(3));
        assertTrue(bfs.indexOf(2) < bfs.indexOf(4));
    }

    @Test
    @DisplayName("Máxima suma de ventana deslizante de tamaño 3")
    void testMaxSumaVentana() {
        assertEquals(9, ej.maxSumaVentana(new int[]{2, 1, 5, 1, 3, 2}, 3));
        assertEquals(7, ej.maxSumaVentana(new int[]{2, 3, 4, 1, 5}, 2));
    }

    @Test
    @DisplayName("Substring más largo sin repetidos en 'abcabcbb' es 3")
    void testLongitudSinRepetidos() {
        assertEquals(3, ej.longitudSinRepetidos("abcabcbb"));
        assertEquals(1, ej.longitudSinRepetidos("bbbbb"));
        assertEquals(3, ej.longitudSinRepetidos("pwwkew"));
    }

    @Test
    @DisplayName("Two Pointers: pares que suman target")
    void testParesSuma() {
        List<int[]> pares = ej.paresSumaTarget(new int[]{1, 2, 3, 4, 5, 6}, 7);
        assertEquals(3, pares.size());
    }

    @Test
    @DisplayName("Coin Change: mínimas monedas para monto")
    void testMinMonedas() {
        assertEquals(3, ej.minMonedas(new int[]{1, 5, 6, 9}, 11));
        assertEquals(-1, ej.minMonedas(new int[]{2}, 3));
        assertEquals(0, ej.minMonedas(new int[]{1}, 0));
    }

    @Test
    @DisplayName("Detección de ciclo en lista enlazada")
    void testCiclo() {
        EjerciciosAlgoritmos.NodoLista n1 = new EjerciciosAlgoritmos.NodoLista(1);
        EjerciciosAlgoritmos.NodoLista n2 = new EjerciciosAlgoritmos.NodoLista(2);
        EjerciciosAlgoritmos.NodoLista n3 = new EjerciciosAlgoritmos.NodoLista(3);
        n1.siguiente = n2; n2.siguiente = n3;

        assertFalse(ej.tieneCiclo(n1));
        n3.siguiente = n1; // crear ciclo
        assertTrue(ej.tieneCiclo(n1));
    }

    @Test
    @DisplayName("Potencia rápida: 2^10 = 1024")
    void testPotencia() {
        assertEquals(1024.0, ej.potencia(2, 10), 0.001);
        assertEquals(0.5, ej.potencia(2, -1), 0.001);
        assertEquals(1.0, ej.potencia(5, 0), 0.001);
    }

    @Test
    @DisplayName("Contar bits: 11 (1011 en binario) tiene 3 bits en 1")
    void testContarBits() {
        assertEquals(3, ej.contarBits(11));
        assertEquals(1, ej.contarBits(16));
        assertEquals(0, ej.contarBits(0));
    }
}
