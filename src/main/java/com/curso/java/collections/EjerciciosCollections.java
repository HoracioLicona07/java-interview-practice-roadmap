package com.curso.java.collections;

import java.util.*;
import java.util.stream.*;

/**
 * ═══════════════════════════════════════════════════════
 * Módulo 03 — Collections Framework
 * ═══════════════════════════════════════════════════════
 */
public class EjerciciosCollections {

    // ────────────────────────────────────────────────
    // Ejercicio 01 — ArrayList vs LinkedList
    // OBJETIVO: Entender cuándo usar cada una y sus trade-offs.
    // PREGUNTA: ¿Cuándo LinkedList es mejor que ArrayList? ¿Por qué ArrayList
    //           es preferida en la mayoría de los casos?
    // ────────────────────────────────────────────────

    /** Elimina duplicados de una lista manteniendo el orden de inserción. */
    public <T> List<T> eliminarDuplicados(List<T> lista) {
        return new ArrayList<>(new LinkedHashSet<>(lista));
    }

    /** Rota los elementos de la lista n posiciones a la derecha. */
    public <T> List<T> rotarDerecha(List<T> lista, int n) {
        if (lista.isEmpty()) return lista;
        int tam = lista.size();
        n = n % tam; // manejar n > tam
        List<T> resultado = new ArrayList<>(lista);
        Collections.rotate(resultado, n);
        return resultado;
    }

    // ────────────────────────────────────────────────
    // Ejercicio 02 — HashMap: frecuencias y operaciones
    // OBJETIVO: Dominar las operaciones más comunes de HashMap.
    // PREGUNTA: ¿Cuál es la complejidad de put y get en HashMap?
    //           ¿Qué pasa con colisiones? ¿Cuándo se convierte en árbol rojo-negro?
    // ────────────────────────────────────────────────

    /** Encuentra el primer carácter no repetido en un String. */
    public char primerCharNoRepetido(String s) {
        Map<Character, Integer> frecuencias = new LinkedHashMap<>();

        for (char c : s.toCharArray()) {
            frecuencias.merge(c, 1, Integer::sum); // merge es más limpio que getOrDefault
        }

        return frecuencias.entrySet().stream()
            .filter(e -> e.getValue() == 1)
            .map(Map.Entry::getKey)
            .findFirst()
            .orElseThrow(() -> new NoSuchElementException("Todos los caracteres se repiten"));
    }

    /** Top-K elementos más frecuentes de una lista. */
    public List<Integer> topKFrecuentes(int[] nums, int k) {
        Map<Integer, Integer> frecuencias = new HashMap<>();
        for (int n : nums) frecuencias.merge(n, 1, Integer::sum);

        return frecuencias.entrySet().stream()
            .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
            .limit(k)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
    }

    // ────────────────────────────────────────────────
    // Ejercicio 03 — HashSet y TreeSet
    // OBJETIVO: Diferencias entre Set sin orden, con orden de inserción y ordenado.
    // PREGUNTA: ¿Cuándo usas HashSet vs TreeSet vs LinkedHashSet?
    //           ¿Qué interfaz implementa TreeSet que HashSet no? (NavigableSet)
    // ────────────────────────────────────────────────

    /** Encuentra la intersección de dos listas (elementos comunes, sin duplicados). */
    public <T> Set<T> interseccion(List<T> a, List<T> b) {
        Set<T> setA = new HashSet<>(a);
        Set<T> resultado = new HashSet<>(b);
        resultado.retainAll(setA);
        return resultado;
    }

    /** Verifica si dos Strings son isomorfos (estructura de patrones igual). */
    public boolean sonIsomorfos(String s, String t) {
        if (s.length() != t.length()) return false;
        Map<Character, Character> mapS = new HashMap<>();
        Set<Character> usados = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {
            char cs = s.charAt(i), ct = t.charAt(i);
            if (mapS.containsKey(cs)) {
                if (mapS.get(cs) != ct) return false;
            } else {
                if (usados.contains(ct)) return false;
                mapS.put(cs, ct);
                usados.add(ct);
            }
        }
        return true;
    }

    // ────────────────────────────────────────────────
    // Ejercicio 04 — Queue y Deque
    // OBJETIVO: FIFO con Queue, doble extremo con Deque.
    // PREGUNTA: ¿Cuál es la diferencia entre Queue y Deque?
    //           ¿Cuándo usarías ArrayDeque vs LinkedList como Queue?
    // ────────────────────────────────────────────────

    /**
     * Verifica si los paréntesis/llaves/corchetes están correctamente balanceados.
     * Problema clásico de entrevista que usa una Pila (Deque como Stack).
     */
    public boolean parentesisBalanceados(String s) {
        Deque<Character> pila = new ArrayDeque<>();
        Map<Character, Character> pares = Map.of(')', '(', '}', '{', ']', '[');

        for (char c : s.toCharArray()) {
            if ("({[".indexOf(c) >= 0) {
                pila.push(c);
            } else if (pares.containsKey(c)) {
                if (pila.isEmpty() || pila.pop() != pares.get(c)) return false;
            }
        }

        return pila.isEmpty();
    }

    // ────────────────────────────────────────────────
    // Ejercicio 05 — PriorityQueue (Heap)
    // OBJETIVO: Cola de prioridad para el K-ésimo elemento más grande.
    // PREGUNTA: ¿Cuál es la complejidad de insertar en una PriorityQueue?
    //           ¿Cómo implementarías un Max-Heap con PriorityQueue?
    // ────────────────────────────────────────────────

    /** Encuentra el K-ésimo elemento más grande sin ordenar todo el arreglo. */
    public int kEsimoMasGrande(int[] nums, int k) {
        // Min-heap de tamaño k: mantiene los k más grandes
        PriorityQueue<Integer> heap = new PriorityQueue<>();

        for (int num : nums) {
            heap.offer(num);
            if (heap.size() > k) {
                heap.poll(); // elimina el más pequeño
            }
        }

        return heap.peek(); // el mínimo del heap = k-ésimo más grande
    }

    // ────────────────────────────────────────────────
    // Ejercicio 06 — TreeMap y NavigableMap
    // OBJETIVO: Mapa ordenado con operaciones de navegación.
    // ────────────────────────────────────────────────

    /** Dado un mapa de precios por rango, encuentra el precio para una cantidad dada. */
    public double precioEscalonado(TreeMap<Integer, Double> tabla, int cantidad) {
        // floorKey: la clave más grande que sea <= cantidad
        Integer key = tabla.floorKey(cantidad);
        return key != null ? tabla.get(key) : -1.0;
    }

    // ────────────────────────────────────────────────
    // Ejercicio 07 — Collections utility methods
    // ────────────────────────────────────────────────

    /** Mezcla una lista y devuelve la primera mitad ordenada y la segunda en reversa. */
    public <T extends Comparable<T>> List<T> mezclarYDividir(List<T> lista) {
        List<T> copia = new ArrayList<>(lista);
        Collections.shuffle(copia, new Random(42)); // seed fija para reproducibilidad

        int mid = copia.size() / 2;
        List<T> primera = new ArrayList<>(copia.subList(0, mid));
        List<T> segunda = new ArrayList<>(copia.subList(mid, copia.size()));

        Collections.sort(primera);
        Collections.sort(segunda, Collections.reverseOrder());

        primera.addAll(segunda);
        return primera;
    }

    // ────────────────────────────────────────────────
    // Ejercicio 08 — Comparator encadenado
    // ────────────────────────────────────────────────

    record Estudiante(String nombre, double gpa, String carrera) {}

    /** Ordena estudiantes por carrera ASC, luego por GPA DESC, luego por nombre ASC. */
    public List<Estudiante> ordenarEstudiantes(List<Estudiante> estudiantes) {
        return estudiantes.stream()
            .sorted(Comparator.comparing(Estudiante::carrera)
                .thenComparing(Comparator.comparingDouble(Estudiante::gpa).reversed())
                .thenComparing(Estudiante::nombre))
            .collect(Collectors.toList());
    }

    // ────────────────────────────────────────────────
    // Ejercicio 09 — Unmodifiable vs Immutable Collections
    // OBJETIVO: Diferencia entre vistas no modificables y colecciones verdaderamente inmutables.
    // PREGUNTA: ¿Cuál es la diferencia entre Collections.unmodifiableList() y List.of()?
    // ────────────────────────────────────────────────

    public List<String> demoInmutables() {
        // List.of() → inmutable desde Java 9
        List<String> inmutable = List.of("a", "b", "c");

        // Collections.unmodifiableList() → vista no modificable (la lista original puede cambiar)
        List<String> modificable = new ArrayList<>(List.of("x", "y"));
        List<String> vista = Collections.unmodifiableList(modificable);

        return inmutable;
    }

    // ────────────────────────────────────────────────
    // Ejercicio 10 — LRU Cache con LinkedHashMap
    // OBJETIVO: Implementar un LRU Cache eficiente usando LinkedHashMap.
    // PREGUNTA: ¿Cómo funciona un LRU Cache? ¿Qué problema resuelve?
    //           ¿Qué es el parámetro accessOrder en LinkedHashMap?
    // ────────────────────────────────────────────────

    public static class LRUCache<K, V> {
        private final int capacidad;
        private final LinkedHashMap<K, V> mapa;

        public LRUCache(int capacidad) {
            this.capacidad = capacidad;
            // accessOrder=true: el orden refleja el acceso (más reciente al final)
            this.mapa = new LinkedHashMap<>(capacidad, 0.75f, true) {
                @Override
                protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
                    return size() > capacidad; // elimina el más antiguo si excede capacidad
                }
            };
        }

        public V get(K key) {
            return mapa.getOrDefault(key, null);
        }

        public void put(K key, V value) {
            mapa.put(key, value);
        }

        public int size() { return mapa.size(); }

        public boolean containsKey(K key) { return mapa.containsKey(key); }
    }
}
