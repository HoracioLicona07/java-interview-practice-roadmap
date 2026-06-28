package com.curso.java.concurrencia;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

/**
 * ============================================================
 * MÓDULO 07 — CONCURRENCIA
 * ============================================================
 * Temas: Thread, Runnable, synchronized, volatile, atomic,
 *        ExecutorService, CompletableFuture, locks, semáforos.
 *
 * Preguntas de entrevista frecuentes:
 *  - ¿Diferencia entre Thread y Runnable?
 *  - ¿Qué es race condition y cómo se evita?
 *  - ¿Qué hace volatile? ¿Es suficiente para thread-safety?
 *  - ¿Diferencia entre synchronized y ReentrantLock?
 *  - ¿Qué es deadlock y cómo prevenirlo?
 * ============================================================
 */
public class EjerciciosConcurrencia {

    // =====================================================================
    // Ejercicio 01 — Contador Thread-Safe con synchronized
    // Nivel: Básico
    // Objetivo: Demostrar race condition y cómo corregirla con synchronized.
    // =====================================================================

    /** Contador NO thread-safe (solo para demostración conceptual). */
    public static class ContadorInseguro {
        private int valor = 0;

        public void incrementar() {
            valor++; // leer + sumar + escribir → NO atómico
        }

        public int getValor() {
            return valor;
        }
    }

    /** Contador thread-safe con synchronized. */
    public static class ContadorSincronizado {
        private int valor = 0;

        public synchronized void incrementar() {
            valor++;
        }

        public synchronized int getValor() {
            return valor;
        }
    }

    /** Contador thread-safe con AtomicInteger (preferido en producción). */
    public static class ContadorAtomico {
        private final AtomicInteger valor = new AtomicInteger(0);

        public void incrementar() {
            valor.incrementAndGet();
        }

        public int getValor() {
            return valor.get();
        }
    }

    // =====================================================================
    // Ejercicio 02 — Productor-Consumidor con BlockingQueue
    // Nivel: Intermedio
    // Objetivo: Comunicación entre hilos sin synchronized explícito.
    // =====================================================================

    public static class SistemaMensajes {
        private final BlockingQueue<String> cola;

        public SistemaMensajes(int capacidad) {
            this.cola = new LinkedBlockingQueue<>(capacidad);
        }

        /** El productor publica mensajes (bloquea si la cola está llena). */
        public void publicar(String mensaje) throws InterruptedException {
            cola.put(mensaje);
        }

        /** El consumidor toma mensajes (bloquea si la cola está vacía). */
        public String consumir() throws InterruptedException {
            return cola.take();
        }

        public int tamaño() {
            return cola.size();
        }
    }

    // =====================================================================
    // Ejercicio 03 — ExecutorService: pool de hilos
    // Nivel: Intermedio
    // Objetivo: Gestionar hilos con un pool en lugar de crearlos manualmente.
    // =====================================================================

    public static class ProcesadorTareas {
        private final ExecutorService executor;

        public ProcesadorTareas(int numHilos) {
            this.executor = Executors.newFixedThreadPool(numHilos);
        }

        /**
         * Envía una tarea que retorna un resultado (Future).
         * Pregunta de entrevista: ¿Diferencia entre submit() y execute()?
         *   execute() → Runnable, sin resultado.
         *   submit()  → Callable, retorna Future con resultado o excepción.
         */
        public <T> Future<T> enviar(Callable<T> tarea) {
            return executor.submit(tarea);
        }

        /**
         * Procesa una lista de tareas en paralelo y espera todos los resultados.
         */
        public <T> List<T> procesarTodas(List<Callable<T>> tareas)
                throws InterruptedException, ExecutionException {
            List<Future<T>> futuros = executor.invokeAll(tareas);
            List<T> resultados = new ArrayList<>();
            for (Future<T> f : futuros) {
                resultados.add(f.get());
            }
            return resultados;
        }

        /** Siempre cerrar el pool al terminar. */
        public void cerrar() throws InterruptedException {
            executor.shutdown();
            executor.awaitTermination(30, TimeUnit.SECONDS);
        }
    }

    // =====================================================================
    // Ejercicio 04 — CompletableFuture: programación asíncrona
    // Nivel: Intermedio-Avanzado
    // Objetivo: Encadenar operaciones asíncronas sin callbacks anidados.
    // =====================================================================

    public static class ServicioAsincrono {

        /**
         * Simula llamada a BD (100ms) → devuelve un usuario.
         */
        public CompletableFuture<String> obtenerUsuario(int id) {
            return CompletableFuture.supplyAsync(() -> {
                simularLatencia(50);
                return "Usuario-" + id;
            });
        }

        /**
         * Simula llamada a API de perfil (80ms).
         */
        public CompletableFuture<String> obtenerPerfil(String usuario) {
            return CompletableFuture.supplyAsync(() -> {
                simularLatencia(30);
                return "Perfil[" + usuario + "]";
            });
        }

        /**
         * Encadena: obtener usuario → obtener perfil → formatear.
         * thenCompose → para encadenar CompletableFutures (flatMap).
         * thenApply   → para transformar el resultado (map).
         */
        public CompletableFuture<String> obtenerResumen(int userId) {
            return obtenerUsuario(userId)
                    .thenCompose(this::obtenerPerfil)
                    .thenApply(perfil -> "Resumen: " + perfil);
        }

        /**
         * Ejecuta dos tareas en paralelo y combina sus resultados.
         * thenCombine → cuando ambos CompletableFutures completan.
         */
        public CompletableFuture<String> consultaParalela(int userId) {
            CompletableFuture<String> usuario = obtenerUsuario(userId);
            CompletableFuture<String> perfil  = obtenerPerfil("directo-" + userId);
            return usuario.thenCombine(perfil,
                    (u, p) -> "Combinado: " + u + " + " + p);
        }

        /**
         * Manejo de errores con exceptionally().
         */
        public CompletableFuture<String> conFallback(int userId) {
            return obtenerUsuario(userId)
                    .thenApply(u -> {
                        if (userId < 0) throw new IllegalArgumentException("ID inválido");
                        return u;
                    })
                    .exceptionally(ex -> "Usuario-Default (error: " + ex.getMessage() + ")");
        }

        private void simularLatencia(long ms) {
            try { Thread.sleep(ms); } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    // =====================================================================
    // Ejercicio 05 — ReentrantLock y condiciones
    // Nivel: Avanzado
    // Objetivo: Control fino de bloqueos; comparar con synchronized.
    // Ventajas de ReentrantLock:
    //   - tryLock() con timeout
    //   - Múltiples Condition variables
    //   - Bloqueo interrumpible
    //   - Fairness configurable
    // =====================================================================

    public static class BuzonLimitado {
        private final Queue<String> mensajes = new LinkedList<>();
        private final int capacidad;
        private final ReentrantLock lock = new ReentrantLock(true); // fair
        private final Condition hayEspacio = lock.newCondition();
        private final Condition hayMensajes = lock.newCondition();

        public BuzonLimitado(int capacidad) {
            this.capacidad = capacidad;
        }

        public void poner(String mensaje) throws InterruptedException {
            lock.lock();
            try {
                while (mensajes.size() == capacidad) {
                    hayEspacio.await(); // libera el lock y espera
                }
                mensajes.add(mensaje);
                hayMensajes.signal(); // notifica al consumidor
            } finally {
                lock.unlock(); // SIEMPRE en finally
            }
        }

        public String tomar() throws InterruptedException {
            lock.lock();
            try {
                while (mensajes.isEmpty()) {
                    hayMensajes.await();
                }
                String msg = mensajes.poll();
                hayEspacio.signal(); // notifica al productor
                return msg;
            } finally {
                lock.unlock();
            }
        }

        /** tryLock: intenta obtener el lock sin bloquear indefinidamente. */
        public Optional<String> tomarConTimeout(long ms) throws InterruptedException {
            if (lock.tryLock(ms, TimeUnit.MILLISECONDS)) {
                try {
                    return mensajes.isEmpty()
                            ? Optional.empty()
                            : Optional.of(mensajes.poll());
                } finally {
                    lock.unlock();
                }
            }
            return Optional.empty();
        }

        public int tamaño() {
            lock.lock();
            try { return mensajes.size(); }
            finally { lock.unlock(); }
        }
    }

    // =====================================================================
    // Ejercicio 06 — Semáforo: control de acceso concurrente
    // Nivel: Avanzado
    // Objetivo: Limitar el número de hilos que acceden a un recurso.
    // =====================================================================

    public static class PoolConexiones {
        private final Semaphore semaforo;
        private final int maxConexiones;
        private final AtomicInteger conexionesActivas = new AtomicInteger(0);

        public PoolConexiones(int maxConexiones) {
            this.maxConexiones = maxConexiones;
            this.semaforo = new Semaphore(maxConexiones, true);
        }

        /**
         * Adquiere un permiso (bloquea si no hay disponibles).
         * Simula abrir una conexión.
         */
        public String adquirirConexion() throws InterruptedException {
            semaforo.acquire();
            int num = conexionesActivas.incrementAndGet();
            return "Conexion-" + num;
        }

        /** Libera el permiso al cerrar la conexión. */
        public void liberarConexion(String conexion) {
            conexionesActivas.decrementAndGet();
            semaforo.release();
        }

        public int permisosDisponibles() {
            return semaforo.availablePermits();
        }

        public int getMaxConexiones() {
            return maxConexiones;
        }
    }

    // =====================================================================
    // Ejercicio 07 — volatile: visibilidad entre hilos
    // Nivel: Intermedio
    // Objetivo: Garantizar visibilidad sin atomicidad (para flags).
    // =====================================================================

    public static class TareaBackground {
        // volatile garantiza que todos los hilos lean el valor actualizado
        // NO garantiza atomicidad (no usar para i++)
        private volatile boolean activa = false;
        private final AtomicInteger iteraciones = new AtomicInteger(0);

        public void iniciar() {
            activa = true;
            Thread hilo = new Thread(() -> {
                while (activa) {
                    iteraciones.incrementAndGet();
                    try { Thread.sleep(1); } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            });
            hilo.setDaemon(true);
            hilo.start();
        }

        public void detener() {
            activa = false; // el hilo verá este cambio gracias a volatile
        }

        public int getIteraciones() {
            return iteraciones.get();
        }

        public boolean isActiva() {
            return activa;
        }
    }

    // =====================================================================
    // Ejercicio 08 — CountDownLatch y CyclicBarrier
    // Nivel: Avanzado
    // Objetivo: Sincronización de fases entre múltiples hilos.
    // =====================================================================

    public static class CoordinadorFases {

        /**
         * CountDownLatch: esperar que N hilos completen antes de continuar.
         * Uso típico: esperar que todos los servicios arranquen.
         * NO reutilizable.
         */
        public List<String> esperarInicializacion(int numServicios)
                throws InterruptedException {
            CountDownLatch latch = new CountDownLatch(numServicios);
            List<String> resultado = Collections.synchronizedList(new ArrayList<>());

            for (int i = 1; i <= numServicios; i++) {
                final int num = i;
                new Thread(() -> {
                    try { Thread.sleep(10 * num); } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    resultado.add("Servicio-" + num + " listo");
                    latch.countDown();
                }).start();
            }

            latch.await(); // bloquea hasta que todos cuenten
            return resultado;
        }

        /**
         * CyclicBarrier: todos los hilos esperan en el punto de sincronización.
         * Uso típico: fases de cómputo paralelo.
         * SÍ reutilizable.
         */
        public List<Integer> computacionParalela(int numHilos, int iteraciones)
                throws InterruptedException, BrokenBarrierException {
            List<Integer> parciales = Collections.synchronizedList(new ArrayList<>());
            CyclicBarrier barrier = new CyclicBarrier(numHilos, () ->
                    System.out.println("Fase completada. Parciales: " + parciales.size()));

            List<Thread> hilos = new ArrayList<>();
            for (int i = 0; i < numHilos; i++) {
                final int id = i;
                Thread t = new Thread(() -> {
                    for (int it = 0; it < iteraciones; it++) {
                        parciales.add(id * 10 + it);
                        try {
                            barrier.await(); // todos esperan aquí
                        } catch (InterruptedException | BrokenBarrierException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                });
                hilos.add(t);
                t.start();
            }
            for (Thread t : hilos) t.join();
            return parciales;
        }
    }

    // =====================================================================
    // Ejercicio 09 — ConcurrentHashMap vs HashMap
    // Nivel: Intermedio
    // Objetivo: Entender colecciones thread-safe y cuándo usarlas.
    // =====================================================================

    public static class CacheDistribuido {
        // ConcurrentHashMap: lecturas sin bloqueo, escrituras por segmento
        private final ConcurrentHashMap<String, String> cache = new ConcurrentHashMap<>();
        private final AtomicInteger hits  = new AtomicInteger(0);
        private final AtomicInteger misses = new AtomicInteger(0);

        /**
         * computeIfAbsent: thread-safe, atómico.
         * Evita el patrón if(!map.containsKey) → map.put que NO es thread-safe.
         */
        public String obtener(String clave, Callable<String> cargador) {
            String valor = cache.computeIfAbsent(clave, k -> {
                try {
                    misses.incrementAndGet();
                    return cargador.call();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });
            if (cache.containsKey(clave) && misses.get() > 0) {
                // simplificado para demo
            }
            return valor;
        }

        public void poner(String clave, String valor) {
            cache.put(clave, valor);
        }

        public String get(String clave) {
            String v = cache.get(clave);
            if (v != null) hits.incrementAndGet();
            else misses.incrementAndGet();
            return v;
        }

        public int tamaño() { return cache.size(); }
        public int getHits() { return hits.get(); }
        public int getMisses() { return misses.get(); }
    }

    // =====================================================================
    // Ejercicio 10 — Detección de Deadlock (conceptual)
    // Nivel: Avanzado
    // Objetivo: Entender deadlock y estrategia de prevención con orden fijo.
    // =====================================================================

    public static class CuentaBancariaConcurrente {
        private final int id;
        private double saldo;
        // Usar id para ordenar y evitar deadlock
        private final ReentrantLock lock = new ReentrantLock();

        public CuentaBancariaConcurrente(int id, double saldoInicial) {
            this.id = id;
            this.saldo = saldoInicial;
        }

        /**
         * Transferencia thread-safe SIN deadlock.
         * Estrategia: siempre bloquear en orden ascendente de ID.
         * Si A→B y B→A ocurren simultáneamente sin orden fijo → DEADLOCK.
         */
        public static void transferir(CuentaBancariaConcurrente origen,
                                      CuentaBancariaConcurrente destino,
                                      double monto) throws InterruptedException {
            // Siempre bloquear la cuenta con menor ID primero
            CuentaBancariaConcurrente primero  = origen.id < destino.id ? origen : destino;
            CuentaBancariaConcurrente segundo = origen.id < destino.id ? destino : origen;

            primero.lock.lock();
            try {
                segundo.lock.lock();
                try {
                    if (origen.saldo < monto)
                        throw new IllegalStateException("Saldo insuficiente");
                    origen.saldo  -= monto;
                    destino.saldo += monto;
                } finally {
                    segundo.lock.unlock();
                }
            } finally {
                primero.lock.unlock();
            }
        }

        public double getSaldo() {
            lock.lock();
            try { return saldo; }
            finally { lock.unlock(); }
        }

        public int getId() { return id; }
    }
}
