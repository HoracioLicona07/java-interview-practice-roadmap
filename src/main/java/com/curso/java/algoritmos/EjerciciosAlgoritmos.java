package com.curso.java.algoritmos;

import java.util.*;

/**
 * ═══════════════════════════════════════════════════════
 * Módulo 09 — Algoritmos Comunes de Entrevistas
 * ═══════════════════════════════════════════════════════
 */
public class EjerciciosAlgoritmos {

    // ════════════════════════════════════
    // 01 — Merge Sort
    // Complejidad: O(n log n) tiempo, O(n) espacio
    // PREGUNTA: ¿Cuál es la diferencia entre Merge Sort y Quick Sort?
    //           ¿Cuándo es preferible cada uno?
    // ════════════════════════════════════

    public int[] mergeSort(int[] arr) {
        if (arr.length <= 1) return arr;

        int mid = arr.length / 2;
        int[] izq = mergeSort(Arrays.copyOfRange(arr, 0, mid));
        int[] der = mergeSort(Arrays.copyOfRange(arr, mid, arr.length));

        return merge(izq, der);
    }

    private int[] merge(int[] izq, int[] der) {
        int[] resultado = new int[izq.length + der.length];
        int i = 0, j = 0, k = 0;

        while (i < izq.length && j < der.length) {
            if (izq[i] <= der[j]) resultado[k++] = izq[i++];
            else                   resultado[k++] = der[j++];
        }
        while (i < izq.length) resultado[k++] = izq[i++];
        while (j < der.length) resultado[k++] = der[j++];

        return resultado;
    }

    // ════════════════════════════════════
    // 02 — Árbol Binario de Búsqueda (BST)
    // PREGUNTA: ¿Cuál es la complejidad de búsqueda en BST?
    //           ¿Cuándo se degenera a O(n)?
    //           ¿Qué son los árboles AVL y Red-Black?
    // ════════════════════════════════════

    public static class NodoBST {
        int valor;
        NodoBST izquierdo, derecho;
        NodoBST(int v) { valor = v; }
    }

    public static class BST {
        private NodoBST raiz;

        public void insertar(int valor) {
            raiz = insertarRec(raiz, valor);
        }

        private NodoBST insertarRec(NodoBST nodo, int valor) {
            if (nodo == null) return new NodoBST(valor);
            if (valor < nodo.valor)      nodo.izquierdo = insertarRec(nodo.izquierdo, valor);
            else if (valor > nodo.valor) nodo.derecho   = insertarRec(nodo.derecho,   valor);
            return nodo;
        }

        public boolean buscar(int valor) {
            return buscarRec(raiz, valor);
        }

        private boolean buscarRec(NodoBST nodo, int valor) {
            if (nodo == null)         return false;
            if (valor == nodo.valor)  return true;
            if (valor < nodo.valor)   return buscarRec(nodo.izquierdo, valor);
            return buscarRec(nodo.derecho, valor);
        }

        // Recorrido in-order → devuelve elementos ordenados
        public List<Integer> inOrder() {
            List<Integer> resultado = new ArrayList<>();
            inOrderRec(raiz, resultado);
            return resultado;
        }

        private void inOrderRec(NodoBST nodo, List<Integer> lista) {
            if (nodo == null) return;
            inOrderRec(nodo.izquierdo, lista);
            lista.add(nodo.valor);
            inOrderRec(nodo.derecho, lista);
        }

        // Altura del árbol
        public int altura() {
            return alturaRec(raiz);
        }

        private int alturaRec(NodoBST nodo) {
            if (nodo == null) return 0;
            return 1 + Math.max(alturaRec(nodo.izquierdo), alturaRec(nodo.derecho));
        }

        // Verificar si un árbol binario ES un BST válido
        public boolean esValido() {
            return esValidoRec(raiz, Long.MIN_VALUE, Long.MAX_VALUE);
        }

        private boolean esValidoRec(NodoBST nodo, long min, long max) {
            if (nodo == null) return true;
            if (nodo.valor <= min || nodo.valor >= max) return false;
            return esValidoRec(nodo.izquierdo, min, nodo.valor)
                && esValidoRec(nodo.derecho,   nodo.valor, max);
        }
    }

    // ════════════════════════════════════
    // 03 — Búsqueda en Grafos: BFS y DFS
    // PREGUNTA: ¿Cuándo usas BFS vs DFS?
    //           BFS → camino más corto en grafo no ponderado
    //           DFS → ciclos, componentes conectados, topological sort
    // ════════════════════════════════════

    // Representación: lista de adyacencia
    public static class Grafo {
        private final int vertices;
        private final List<List<Integer>> adj;

        public Grafo(int vertices) {
            this.vertices = vertices;
            adj = new ArrayList<>();
            for (int i = 0; i < vertices; i++) adj.add(new ArrayList<>());
        }

        public void agregarArista(int u, int v) {
            adj.get(u).add(v);
            adj.get(v).add(u); // no dirigido
        }

        // BFS: nivel por nivel, ideal para encontrar el camino más corto
        public List<Integer> bfs(int inicio) {
            boolean[] visitado = new boolean[vertices];
            List<Integer> orden = new ArrayList<>();
            Queue<Integer> cola = new LinkedList<>();

            visitado[inicio] = true;
            cola.offer(inicio);

            while (!cola.isEmpty()) {
                int nodo = cola.poll();
                orden.add(nodo);

                for (int vecino : adj.get(nodo)) {
                    if (!visitado[vecino]) {
                        visitado[vecino] = true;
                        cola.offer(vecino);
                    }
                }
            }
            return orden;
        }

        // DFS: va tan profundo como puede antes de retroceder
        public List<Integer> dfs(int inicio) {
            boolean[] visitado = new boolean[vertices];
            List<Integer> orden = new ArrayList<>();
            dfsRec(inicio, visitado, orden);
            return orden;
        }

        private void dfsRec(int nodo, boolean[] visitado, List<Integer> orden) {
            visitado[nodo] = true;
            orden.add(nodo);
            for (int vecino : adj.get(nodo)) {
                if (!visitado[vecino]) dfsRec(vecino, visitado, orden);
            }
        }

        // Verifica si hay camino entre dos nodos
        public boolean hayCamino(int origen, int destino) {
            return bfs(origen).contains(destino);
        }
    }

    // ════════════════════════════════════
    // 04 — Ventana Deslizante (Sliding Window)
    // PREGUNTA: ¿Cuándo se aplica el patrón Sliding Window?
    //           ¿Cómo convierte un O(n²) en O(n)?
    // ════════════════════════════════════

    /** Máxima suma de subarray de tamaño k — Sliding Window. */
    public int maxSumaVentana(int[] nums, int k) {
        if (k > nums.length) throw new IllegalArgumentException("k mayor que el array");

        // Calcular la suma de la primera ventana
        int sumaActual = 0;
        for (int i = 0; i < k; i++) sumaActual += nums[i];

        int sumaMax = sumaActual;

        // Deslizar: quita el elemento que sale, agrega el que entra
        for (int i = k; i < nums.length; i++) {
            sumaActual += nums[i] - nums[i - k];
            sumaMax = Math.max(sumaMax, sumaActual);
        }

        return sumaMax;
    }

    /** Longitud del substring más largo sin caracteres repetidos. */
    public int longitudSinRepetidos(String s) {
        Map<Character, Integer> posicion = new HashMap<>();
        int maxLen = 0, inicio = 0;

        for (int fin = 0; fin < s.length(); fin++) {
            char c = s.charAt(fin);
            if (posicion.containsKey(c) && posicion.get(c) >= inicio) {
                inicio = posicion.get(c) + 1; // mover inicio pasado el duplicado
            }
            posicion.put(c, fin);
            maxLen = Math.max(maxLen, fin - inicio + 1);
        }

        return maxLen;
    }

    // ════════════════════════════════════
    // 05 — Dos Punteros (Two Pointers)
    // PREGUNTA: ¿Cuándo usas Two Pointers? ¿Qué ventaja tiene sobre fuerza bruta?
    // ════════════════════════════════════

    /** Dado un arreglo ordenado, encuentra todos los pares que suman target. */
    public List<int[]> paresSumaTarget(int[] sortedNums, int target) {
        List<int[]> pares = new ArrayList<>();
        int izq = 0, der = sortedNums.length - 1;

        while (izq < der) {
            int suma = sortedNums[izq] + sortedNums[der];
            if (suma == target) {
                pares.add(new int[]{sortedNums[izq], sortedNums[der]});
                izq++; der--;
            } else if (suma < target) {
                izq++;
            } else {
                der--;
            }
        }
        return pares;
    }

    // ════════════════════════════════════
    // 06 — Programación Dinámica: Coin Change
    // PREGUNTA: ¿Cuál es la diferencia entre top-down y bottom-up DP?
    //           ¿Qué es el "estado" en DP?
    // ════════════════════════════════════

    /**
     * Mínimo número de monedas para completar el monto.
     * Devuelve -1 si no es posible.
     */
    public int minMonedas(int[] monedas, int monto) {
        int[] dp = new int[monto + 1];
        Arrays.fill(dp, monto + 1); // "infinito"
        dp[0] = 0;

        for (int i = 1; i <= monto; i++) {
            for (int moneda : monedas) {
                if (moneda <= i) {
                    dp[i] = Math.min(dp[i], dp[i - moneda] + 1);
                }
            }
        }

        return dp[monto] > monto ? -1 : dp[monto];
    }

    // ════════════════════════════════════
    // 07-10 — Más algoritmos clásicos
    // ════════════════════════════════════

    /** Detecta ciclo en lista enlazada — Algoritmo de Floyd (dos punteros). */
    public static class NodoLista {
        int val;
        NodoLista siguiente;
        NodoLista(int val) { this.val = val; }
    }

    public boolean tieneCiclo(NodoLista cabeza) {
        NodoLista lento = cabeza, rapido = cabeza;
        while (rapido != null && rapido.siguiente != null) {
            lento  = lento.siguiente;
            rapido = rapido.siguiente.siguiente;
            if (lento == rapido) return true; // se encontraron → hay ciclo
        }
        return false;
    }

    /** Potencia rápida: x^n en O(log n) usando exponenciación por cuadrados. */
    public double potencia(double x, int n) {
        long N = n;
        if (N < 0) { x = 1 / x; N = -N; }

        double resultado = 1.0;
        while (N > 0) {
            if ((N & 1) == 1) resultado *= x; // si N es impar
            x *= x;
            N >>= 1; // N = N / 2
        }
        return resultado;
    }

    /** Palíndromo numérico: 121 → true, -121 → false. */
    public boolean esPalindromoNumerico(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) return false;

        int revertido = 0;
        while (x > revertido) {
            revertido = revertido * 10 + x % 10;
            x /= 10;
        }
        // Para longitud impar: revertido/10 quita el dígito central
        return x == revertido || x == revertido / 10;
    }

    /** Contar bits en 1 (Hamming Weight) — O(n donde n = número de bits 1). */
    public int contarBits(int n) {
        int conteo = 0;
        while (n != 0) {
            n &= (n - 1); // elimina el bit más bajo en 1
            conteo++;
        }
        return conteo;
    }
}
