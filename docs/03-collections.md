# Módulo 03 — Collections Framework

## Objetivo

Dominar las estructuras de datos del JDK, sus complejidades O(n) y cuándo usar cada una. Es uno de los temas más preguntados en entrevistas.

---

## Mapa de Collections

```
Collection
├── List (ordenada, duplicados permitidos)
│   ├── ArrayList  — O(1) get, O(n) insert al inicio
│   └── LinkedList — O(1) insert extremos, O(n) get por índice
├── Set (sin duplicados)
│   ├── HashSet        — O(1) add/contains, sin orden
│   ├── LinkedHashSet  — O(1), mantiene orden de inserción
│   └── TreeSet        — O(log n), orden natural o Comparator
└── Queue / Deque
    ├── LinkedList  — como cola y deque
    ├── ArrayDeque  — más eficiente que LinkedList
    └── PriorityQueue — O(log n) poll, orden por comparador

Map (clave-valor)
├── HashMap        — O(1) amortizado, sin orden
├── LinkedHashMap  — O(1), orden inserción o acceso (LRU)
└── TreeMap        — O(log n), orden por clave
```

---

## Ejercicios

| # | Nombre | Nivel | Estructura usada |
|---|--------|-------|-----------------|
| 01 | Eliminar duplicados | Básico | LinkedHashSet |
| 02 | Primer char no repetido | Intermedio | LinkedHashMap |
| 03 | Top K frecuentes | Intermedio | PriorityQueue (min-heap) |
| 04 | Intersección de listas | Básico | HashSet.retainAll |
| 05 | Strings isomorfos | Intermedio | HashMap bidireccional |
| 06 | Paréntesis balanceados | Intermedio | Deque como stack |
| 07 | K-ésimo más grande | Intermedio | PriorityQueue |
| 08 | Precio escalonado | Avanzado | TreeMap.floorKey |
| 09 | Ordenar estudiantes | Básico | Comparator encadenado |
| 10 | LRU Cache | Avanzado | LinkedHashMap con accessOrder |

---

## Preguntas de entrevista frecuentes

1. ¿Diferencia entre `ArrayList` y `LinkedList`? ¿Cuándo usar cada uno?
2. ¿Cómo funciona `HashMap` internamente? ¿Qué es el factor de carga?
3. ¿Por qué no sincronizar con `Collections.synchronizedMap` cuando iteras?
4. ¿Cómo implementarías un LRU Cache con las Collections del JDK?
5. ¿Diferencia entre `Comparator` y `Comparable`?
6. ¿Qué hace `floorKey` en `TreeMap`?
7. ¿Por qué `PriorityQueue` no garantiza orden al iterar?
8. ¿Diferencia entre `Set.of()`, `new HashSet<>()`, y `Collections.unmodifiableSet()`?
