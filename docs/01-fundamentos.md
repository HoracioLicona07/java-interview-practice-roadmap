# Módulo 01 — Fundamentos de Java

## 🎯 Objetivo del módulo

Dominar los bloques constructivos del lenguaje: tipos de datos, control de flujo, métodos, arreglos y manipulación de Strings. Estos temas aparecen en casi todas las entrevistas técnicas.

---

## 📚 Conceptos clave

### Tipos primitivos vs. objetos
| Primitivo | Wrapper | Tamaño |
|-----------|---------|--------|
| `int`     | `Integer` | 32 bits |
| `long`    | `Long`    | 64 bits |
| `double`  | `Double`  | 64 bits |
| `boolean` | `Boolean` | 1 bit   |
| `char`    | `Character` | 16 bits |

**Autoboxing:** Java convierte automáticamente entre primitivos y wrappers:
```java
Integer x = 5;     // boxing:   int → Integer
int y = x;         // unboxing: Integer → int
```

### Strings en Java
```java
// Inmutables — cada operación crea un nuevo String
String s = "Hola";
s = s + " Mundo"; // crea nuevo objeto, el original no cambia

// StringBuilder — mutable, eficiente para concatenaciones en bucle
StringBuilder sb = new StringBuilder();
for (int i = 0; i < 100; i++) sb.append(i); // O(n), no O(n²)

// Comparación SIEMPRE con .equals(), nunca con ==
"hola".equals("hola"); // true
"hola" == "hola";      // puede ser true por String Pool, pero no garantizado
```

---

## 🏋️ Ejercicios del módulo

| # | Ejercicio | Nivel | Concepto clave |
|---|-----------|-------|----------------|
| 01 | FizzBuzz | 🟢 | if/else, módulo % |
| 02 | Palíndromo | 🟢 | Strings, dos punteros |
| 03 | Fibonacci | 🟢 | Recursión vs iteración |
| 04 | Anagramas | 🟢 | Arrays de frecuencias |
| 05 | Two Sum | 🟡 | HashMap, O(n) |
| 06 | Números Primos | 🟡 | sqrt optimización |
| 07 | Revertir palabras | 🟢 | String split, StringBuilder |
| 08 | Max Subarreglo | 🟡 | Kadane, DP |
| 09 | Números Romanos | 🟡 | Maps, parsing |
| 10 | Búsqueda Binaria | 🟡 | divide y vencerás |

---

## ❓ Preguntas de entrevista más frecuentes

1. ¿Cuál es la diferencia entre `==` y `.equals()` en Java?
2. ¿Por qué `String` es inmutable?
3. ¿Qué es el String Pool?
4. ¿Cuándo usar `StringBuilder` vs `String`?
5. ¿Qué es autoboxing y qué problemas puede causar?
6. Explica la recursión con un ejemplo y menciona sus limitaciones.
7. ¿Qué es un NullPointerException y cómo evitarlo?
8. ¿Cuántas iteraciones hace la búsqueda binaria en un arreglo de 1,000,000 elementos?

---

## 🚀 Ejecutar los ejercicios

```bash
# Ejecutar solo las pruebas de este módulo
mvn test -Dtest="FundamentosTest"

# Ejecutar una prueba específica
mvn test -Dtest="FundamentosTest#testFizzBuzzN15"
```
