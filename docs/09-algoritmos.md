# Módulo 09 — Algoritmos de Entrevista

## Objetivo

Resolver los algoritmos más frecuentes en entrevistas técnicas en empresas medianas y grandes: ordenamiento, árboles, grafos, DP y técnicas de dos punteros / ventana deslizante.

---

## Ejercicios

| # | Nombre | Nivel | Técnica | Complejidad |
|---|--------|-------|---------|-------------|
| 01 | MergeSort | Intermedio | Divide y vencerás | O(n log n) / O(n) |
| 02 | BST (insertar, buscar, inOrder) | Intermedio | Árbol binario | O(h) |
| 03 | Grafo BFS/DFS | Intermedio | Grafos | O(V+E) |
| 04 | Max suma ventana | Intermedio | Sliding Window | O(n) |
| 05 | Longitud sin repetidos | Intermedio | Sliding Window + Set | O(n) |
| 06 | Pares con suma K | Básico | Two Pointers | O(n) |
| 07 | Cambio de monedas | Avanzado | DP (Bottom-up) | O(n·m) |
| 08 | Ciclo en lista enlazada | Intermedio | Floyd (tortuga/liebre) | O(n) / O(1) |
| 09 | Potencia rápida | Intermedio | Exponenciación binaria | O(log n) |
| 10 | Palíndromo numérico | Básico | Matemáticas | O(log n) |
| 11 | Contar bits (Hamming) | Básico | Bit manipulation | O(1) |

---

## Técnicas clave

### Sliding Window
```
[l....r]  → expande r hasta violar condición → mueve l
```
Ideal para: subarreglos contiguos, substrings.

### Two Pointers
```
l → ← r  (array ordenado)
```
Ideal para: pares con suma, palíndromos, fusión.

### DP (Programación Dinámica)
```
dp[i] = f(dp[i-1], dp[i-2], ...)
```
Patrón: definir estado → transición → caso base.

---

## Preguntas de entrevista frecuentes

1. ¿Cuál es la diferencia entre BFS y DFS? ¿Cuándo usar cada uno?
2. Implementa MergeSort en vivo. Explica su complejidad.
3. ¿Cómo detectarías un ciclo en una lista enlazada?
4. ¿Qué es memoización? ¿Diferencia con tabulación (bottom-up DP)?
5. Dado un array ordenado, encuentra todos los pares que sumen K. O(n).
6. ¿Cuándo usarías BFS para encontrar el camino más corto?
7. Implementa LRU Cache con O(1) get y put.
