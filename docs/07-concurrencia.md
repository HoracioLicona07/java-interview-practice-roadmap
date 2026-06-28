# Módulo 07 — Concurrencia

## Objetivo del módulo

Dominar la programación concurrente en Java: desde `Thread` y `synchronized` hasta `CompletableFuture` y colecciones thread-safe. Este módulo cubre los temas de concurrencia más frecuentes en entrevistas senior.

---

## Mapa de conceptos

```
Thread / Runnable
    └── synchronized / volatile
            └── java.util.concurrent
                    ├── Atomic (AtomicInteger, AtomicReference)
                    ├── Locks (ReentrantLock, ReadWriteLock)
                    ├── Semaphore
                    ├── CountDownLatch / CyclicBarrier
                    ├── ExecutorService / Callable / Future
                    ├── CompletableFuture
                    └── Colecciones concurrentes (ConcurrentHashMap, BlockingQueue)
```

---

## Ejercicios

| # | Nombre | Nivel | Concepto clave |
|---|--------|-------|----------------|
| 01 | Contador Thread-Safe | Básico | synchronized, AtomicInteger, race condition |
| 02 | Productor-Consumidor | Intermedio | BlockingQueue, comunicación entre hilos |
| 03 | Pool de Hilos | Intermedio | ExecutorService, Callable, Future |
| 04 | CompletableFuture | Intermedio-Avanzado | Programación asíncrona, encadenamiento |
| 05 | ReentrantLock | Avanzado | Lock, Condition, tryLock |
| 06 | Semáforo | Avanzado | Semaphore, pool de recursos |
| 07 | volatile | Intermedio | Visibilidad de memoria, flag de parada |
| 08 | CountDownLatch / CyclicBarrier | Avanzado | Sincronización de fases |
| 09 | ConcurrentHashMap | Intermedio | Colecciones thread-safe |
| 10 | Anti-Deadlock | Avanzado | Orden de bloqueo, ReentrantLock |

---

## Conceptos fundamentales

### Race Condition

Ocurre cuando dos hilos acceden y modifican datos compartidos simultáneamente:

```java
// INCORRECTO — no thread-safe
int valor = 0;
valor++; // leer (1) + incrementar (2) + escribir (3) — no atómico

// CORRECTO — AtomicInteger
AtomicInteger valor = new AtomicInteger(0);
valor.incrementAndGet(); // operación atómica
```

### synchronized vs ReentrantLock

| Característica | synchronized | ReentrantLock |
|----------------|-------------|---------------|
| Sintaxis | bloque / método | lock() / unlock() |
| tryLock() | ❌ | ✅ con timeout |
| Interruptible | ❌ | ✅ lockInterruptibly() |
| Múltiples Conditions | ❌ (1 monitor) | ✅ newCondition() |
| Fairness | ❌ | ✅ new ReentrantLock(true) |
| Performance | Similar | Similar (ligera ventaja en alta contención) |

**Regla general:** usa `synchronized` por defecto; usa `ReentrantLock` cuando necesites alguna de sus características adicionales.

### volatile

```java
private volatile boolean activa = false;
```

- **Garantiza:** visibilidad (todos los hilos ven el valor actualizado).
- **No garantiza:** atomicidad (`i++` NO es seguro con volatile).
- **Úsalo para:** flags de control, estado de inicialización.

### CompletableFuture — métodos clave

```java
// Crear
CompletableFuture.supplyAsync(() -> "valor")      // con resultado
CompletableFuture.runAsync(() -> System.out.println()) // sin resultado

// Transformar (como map/flatMap)
.thenApply(v -> v.toUpperCase())    // transforma resultado
.thenCompose(v -> otroCF(v))        // encadena otro CF (flatMap)

// Combinar
.thenCombine(otroCF, (a, b) -> a + b)  // combina dos CFs
.allOf(cf1, cf2, cf3)                  // espera todos

// Errores
.exceptionally(ex -> "fallback")
.handle((resultado, ex) -> ...)
```

### Deadlock — prevención por orden de bloqueo

```java
// PELIGRO: A bloquea lock1 luego lock2; B bloquea lock2 luego lock1 → DEADLOCK
// SOLUCIÓN: siempre bloquear en el mismo orden (por ID, por hashCode, etc.)

if (lock1.id < lock2.id) {
    lock1.adquirir(); lock2.adquirir();
} else {
    lock2.adquirir(); lock1.adquirir();
}
```

---

## Preguntas de entrevista frecuentes

**Básicas:**
1. ¿Cuál es la diferencia entre `Thread` y `Runnable`?
2. ¿Qué es una race condition? Da un ejemplo.
3. ¿Qué hace `synchronized`? ¿Qué es el monitor?
4. ¿Qué garantiza `volatile`? ¿Es suficiente para `i++`?

**Intermedias:**
5. ¿Diferencia entre `wait()` y `sleep()`?
6. ¿Qué ventajas tiene `ExecutorService` sobre crear `Thread`s manualmente?
7. ¿Cuándo usarías `ConcurrentHashMap` sobre `HashMap`?
8. ¿Qué es `Future` y cuál es su limitación respecto a `CompletableFuture`?

**Avanzadas:**
9. ¿Cómo detectas y evitas un deadlock?
10. ¿Diferencia entre `CountDownLatch` y `CyclicBarrier`?
11. ¿Qué es el modelo de memoria de Java (JMM)?
12. ¿Cuándo usarías `ReentrantReadWriteLock`?
13. ¿Qué es `ForkJoinPool`? ¿Cuándo es apropiado?

---

## Patrones comunes

### Patrón Productor-Consumidor
```java
BlockingQueue<Tarea> cola = new LinkedBlockingQueue<>(100);

// Productor
ejecutor.submit(() -> cola.put(nuevaTarea()));

// Consumidor
ejecutor.submit(() -> {
    while (true) { procesar(cola.take()); }
});
```

### Patrón de Inicialización Segura (Holder)
```java
public class Singleton {
    private static class Holder {
        private static final Singleton INSTANCE = new Singleton();
    }
    public static Singleton getInstance() {
        return Holder.INSTANCE;
    }
}
```

---

## Consejos para el día a día

- **Prefiere colecciones concurrentes** (`ConcurrentHashMap`, `CopyOnWriteArrayList`) sobre `Collections.synchronizedXxx()`.
- **Minimiza el scope de synchronized** — bloquea solo lo necesario.
- **Siempre cierra `ExecutorService`** con `shutdown()` para liberar hilos.
- **Prefiere `AtomicXxx`** para contadores y referencias simples.
- **Nunca llames a métodos externos** mientras sostienes un lock (riesgo de deadlock).
