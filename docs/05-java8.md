# Módulo 05 — Java 8: Lambdas, Streams, Optional

## Objetivo

Dominar la programación funcional en Java: interfaces funcionales, la API de Streams y Optional como alternativa a null.

---

## Interfaces funcionales esenciales

| Interfaz | Método | Firma |
|----------|--------|-------|
| `Predicate<T>` | `test` | `T → boolean` |
| `Function<T,R>` | `apply` | `T → R` |
| `Consumer<T>` | `accept` | `T → void` |
| `Supplier<T>` | `get` | `() → T` |
| `BiFunction<T,U,R>` | `apply` | `(T,U) → R` |
| `UnaryOperator<T>` | `apply` | `T → T` |

---

## Stream — operaciones

```
Fuente → [Intermedias (lazy)] → Terminal (eager)

list.stream()
    .filter(p -> p.activo())    // intermedia
    .map(Persona::getNombre)    // intermedia
    .sorted()                   // intermedia
    .collect(toList())          // terminal — ejecuta todo
```

---

## Preguntas de entrevista frecuentes

1. ¿Qué es una interfaz funcional? ¿Qué hace `@FunctionalInterface`?
2. ¿Diferencia entre `map` y `flatMap`?
3. ¿Cuándo usar `Optional`? ¿Cuándo NO?
4. ¿`stream()` vs `parallelStream()`? ¿Cuándo es parallelStream contraproducente?
5. ¿Diferencia entre `Collector` y `reduce`?
6. ¿Qué es lazy evaluation en Streams?
7. Dado: `List<List<String>>`, aplana a `List<String>` usando Streams.
