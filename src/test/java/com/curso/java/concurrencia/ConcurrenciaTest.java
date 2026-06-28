package com.curso.java.concurrencia;

import org.junit.jupiter.api.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;
import static org.assertj.core.api.Assertions.*;

/**
 * Tests del Módulo 07 — Concurrencia.
 *
 * Nota: los tests de concurrencia son inherentemente no deterministas.
 * Se usan timeouts y counters para detectar race conditions.
 */
@DisplayName("Módulo 07 — Concurrencia")
class ConcurrenciaTest {

    // -------------------------------------------------------------------------
    // Ejercicio 01 — ContadorAtomico
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("01a - ContadorAtomico: 100 hilos incrementan sin pérdidas")
    void contadorAtomico_sinRaceCondition() throws InterruptedException {
        var contador = new EjerciciosConcurrencia.ContadorAtomico();
        int NUM_HILOS = 100;
        int INCREMENTOS_POR_HILO = 1000;

        List<Thread> hilos = new ArrayList<>();
        for (int i = 0; i < NUM_HILOS; i++) {
            hilos.add(new Thread(() -> {
                for (int j = 0; j < INCREMENTOS_POR_HILO; j++) {
                    contador.incrementar();
                }
            }));
        }
        hilos.forEach(Thread::start);
        for (Thread t : hilos) t.join();

        assertThat(contador.getValor()).isEqualTo(NUM_HILOS * INCREMENTOS_POR_HILO);
    }

    @Test
    @DisplayName("01b - ContadorSincronizado: resultado exacto con múltiples hilos")
    void contadorSincronizado_resultadoExacto() throws InterruptedException {
        var contador = new EjerciciosConcurrencia.ContadorSincronizado();
        int NUM_HILOS = 50;

        List<Thread> hilos = new ArrayList<>();
        for (int i = 0; i < NUM_HILOS; i++) {
            hilos.add(new Thread(contador::incrementar));
        }
        hilos.forEach(Thread::start);
        for (Thread t : hilos) t.join();

        assertThat(contador.getValor()).isEqualTo(NUM_HILOS);
    }

    // -------------------------------------------------------------------------
    // Ejercicio 02 — SistemaMensajes (Productor-Consumidor)
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("02 - Productor-Consumidor: mensajes llegan en orden FIFO")
    void sistemaMensajes_ordenFifo() throws InterruptedException {
        var sistema = new EjerciciosConcurrencia.SistemaMensajes(10);
        List<String> recibidos = Collections.synchronizedList(new ArrayList<>());

        Thread productor = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                try { sistema.publicar("msg-" + i); }
                catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
        });

        Thread consumidor = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                try { recibidos.add(sistema.consumir()); }
                catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
        });

        productor.start();
        consumidor.start();
        productor.join(2000);
        consumidor.join(2000);

        assertThat(recibidos).containsExactly("msg-1", "msg-2", "msg-3", "msg-4", "msg-5");
    }

    // -------------------------------------------------------------------------
    // Ejercicio 03 — ProcesadorTareas (ExecutorService)
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("03 - ExecutorService: procesar tareas en paralelo")
    void procesadorTareas_resultadosCorrectos() throws Exception {
        var procesador = new EjerciciosConcurrencia.ProcesadorTareas(4);
        List<Callable<Integer>> tareas = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            final int n = i;
            tareas.add(() -> n * n);
        }

        List<Integer> resultados = procesador.procesarTodas(tareas);
        procesador.cerrar();

        assertThat(resultados).containsExactlyInAnyOrder(1, 4, 9, 16, 25, 36, 49, 64, 81, 100);
    }

    @Test
    @DisplayName("03b - Future: obtener resultado individual")
    void procesadorTareas_futureResultado() throws Exception {
        var procesador = new EjerciciosConcurrencia.ProcesadorTareas(2);
        Future<String> futuro = procesador.enviar(() -> {
            Thread.sleep(10);
            return "ok";
        });

        assertThat(futuro.get(2, TimeUnit.SECONDS)).isEqualTo("ok");
        procesador.cerrar();
    }

    // -------------------------------------------------------------------------
    // Ejercicio 04 — ServicioAsincrono (CompletableFuture)
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("04a - CompletableFuture: encadenamiento thenCompose")
    void completableFuture_encadenamiento() throws Exception {
        var servicio = new EjerciciosConcurrencia.ServicioAsincrono();
        String resumen = servicio.obtenerResumen(42).get(3, TimeUnit.SECONDS);

        assertThat(resumen).startsWith("Resumen: Perfil[Usuario-42]");
    }

    @Test
    @DisplayName("04b - CompletableFuture: ejecución paralela con thenCombine")
    void completableFuture_paralelo() throws Exception {
        var servicio = new EjerciciosConcurrencia.ServicioAsincrono();
        String resultado = servicio.consultaParalela(7).get(3, TimeUnit.SECONDS);

        assertThat(resultado).startsWith("Combinado:");
        assertThat(resultado).contains("Usuario-7");
    }

    @Test
    @DisplayName("04c - CompletableFuture: fallback con exceptionally")
    void completableFuture_fallback() throws Exception {
        var servicio = new EjerciciosConcurrencia.ServicioAsincrono();
        // ID negativo → debería activar fallback
        String resultado = servicio.conFallback(-1).get(2, TimeUnit.SECONDS);

        assertThat(resultado).startsWith("Usuario-Default");
    }

    // -------------------------------------------------------------------------
    // Ejercicio 05 — BuzonLimitado (ReentrantLock)
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("05a - ReentrantLock: mensajes insertados y tomados correctamente")
    void buzonLimitado_operacionesBasicas() throws InterruptedException {
        var buzon = new EjerciciosConcurrencia.BuzonLimitado(3);

        buzon.poner("A");
        buzon.poner("B");

        assertThat(buzon.tamaño()).isEqualTo(2);
        assertThat(buzon.tomar()).isEqualTo("A");
        assertThat(buzon.tamaño()).isEqualTo(1);
    }

    @Test
    @DisplayName("05b - ReentrantLock: tryLock con timeout retorna vacío si no hay mensajes")
    void buzonLimitado_tryLock() throws InterruptedException {
        var buzon = new EjerciciosConcurrencia.BuzonLimitado(5);

        Optional<String> resultado = buzon.tomarConTimeout(50);
        assertThat(resultado).isEmpty();
    }

    @Test
    @DisplayName("05c - ReentrantLock: productor-consumidor concurrente")
    void buzonLimitado_concurrente() throws InterruptedException {
        var buzon = new EjerciciosConcurrencia.BuzonLimitado(2);
        List<String> recibidos = Collections.synchronizedList(new ArrayList<>());

        Thread prod = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                try { buzon.poner("item-" + i); }
                catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
        });

        Thread cons = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                try { recibidos.add(buzon.tomar()); }
                catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
        });

        prod.start(); cons.start();
        prod.join(3000); cons.join(3000);

        assertThat(recibidos).hasSize(5);
    }

    // -------------------------------------------------------------------------
    // Ejercicio 06 — PoolConexiones (Semaphore)
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("06a - Semáforo: límite de conexiones simultáneas")
    void poolConexiones_limiteRespetado() throws InterruptedException {
        var pool = new EjerciciosConcurrencia.PoolConexiones(3);

        assertThat(pool.permisosDisponibles()).isEqualTo(3);

        String c1 = pool.adquirirConexion();
        String c2 = pool.adquirirConexion();
        assertThat(pool.permisosDisponibles()).isEqualTo(1);

        pool.liberarConexion(c1);
        assertThat(pool.permisosDisponibles()).isEqualTo(2);

        pool.liberarConexion(c2);
        assertThat(pool.permisosDisponibles()).isEqualTo(3);
    }

    @Test
    @DisplayName("06b - Semáforo: 10 hilos compiten por 3 conexiones")
    void poolConexiones_competencia() throws InterruptedException {
        var pool = new EjerciciosConcurrencia.PoolConexiones(3);
        AtomicInteger maxSimultaneos = new java.util.concurrent.atomic.AtomicInteger(0);
        AtomicInteger actuales = new java.util.concurrent.atomic.AtomicInteger(0);
        CountDownLatch latch = new CountDownLatch(10);

        for (int i = 0; i < 10; i++) {
            new Thread(() -> {
                try {
                    String conn = pool.adquirirConexion();
                    int n = actuales.incrementAndGet();
                    maxSimultaneos.updateAndGet(prev -> Math.max(prev, n));
                    Thread.sleep(20);
                    actuales.decrementAndGet();
                    pool.liberarConexion(conn);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    latch.countDown();
                }
            }).start();
        }

        latch.await(5, TimeUnit.SECONDS);
        assertThat(maxSimultaneos.get()).isLessThanOrEqualTo(3);
    }

    // -------------------------------------------------------------------------
    // Ejercicio 07 — TareaBackground (volatile)
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("07 - volatile: la tarea se detiene cuando se llama detener()")
    void tareaBackground_volatile() throws InterruptedException {
        var tarea = new EjerciciosConcurrencia.TareaBackground();
        tarea.iniciar();
        Thread.sleep(100);
        assertThat(tarea.isActiva()).isTrue();

        tarea.detener();
        Thread.sleep(50); // dar tiempo al hilo para detenerse
        assertThat(tarea.isActiva()).isFalse();
        assertThat(tarea.getIteraciones()).isGreaterThan(0);
    }

    // -------------------------------------------------------------------------
    // Ejercicio 08 — CountDownLatch
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("08 - CountDownLatch: esperar N servicios antes de continuar")
    void countDownLatch_esperaServicios() throws InterruptedException {
        var coord = new EjerciciosConcurrencia.CoordinadorFases();
        List<String> servicios = coord.esperarInicializacion(3);

        assertThat(servicios).hasSize(3);
        assertThat(servicios).allMatch(s -> s.contains("listo"));
    }

    // -------------------------------------------------------------------------
    // Ejercicio 09 — CacheDistribuido (ConcurrentHashMap)
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("09a - ConcurrentHashMap: put/get thread-safe")
    void cacheDistribuido_putGet() {
        var cache = new EjerciciosConcurrencia.CacheDistribuido();
        cache.poner("clave1", "valor1");

        assertThat(cache.get("clave1")).isEqualTo("valor1");
        assertThat(cache.get("noexiste")).isNull();
    }

    @Test
    @DisplayName("09b - ConcurrentHashMap: 100 hilos escriben sin corrupción")
    void cacheDistribuido_escrituraConcurrente() throws InterruptedException {
        var cache = new EjerciciosConcurrencia.CacheDistribuido();
        int NUM_HILOS = 100;
        CountDownLatch latch = new CountDownLatch(NUM_HILOS);

        for (int i = 0; i < NUM_HILOS; i++) {
            final int id = i;
            new Thread(() -> {
                cache.poner("clave-" + id, "valor-" + id);
                latch.countDown();
            }).start();
        }

        latch.await(3, TimeUnit.SECONDS);
        assertThat(cache.tamaño()).isEqualTo(NUM_HILOS);
    }

    // -------------------------------------------------------------------------
    // Ejercicio 10 — Transferencia sin deadlock
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("10a - Anti-deadlock: transferencia simple")
    void cuentaConcurrente_transferenciaSimple() throws Exception {
        var cuentaA = new EjerciciosConcurrencia.CuentaBancariaConcurrente(1, 1000.0);
        var cuentaB = new EjerciciosConcurrencia.CuentaBancariaConcurrente(2, 500.0);

        EjerciciosConcurrencia.CuentaBancariaConcurrente.transferir(cuentaA, cuentaB, 300.0);

        assertThat(cuentaA.getSaldo()).isEqualTo(700.0);
        assertThat(cuentaB.getSaldo()).isEqualTo(800.0);
    }

    @Test
    @DisplayName("10b - Anti-deadlock: transferencias cruzadas concurrentes sin bloqueo")
    void cuentaConcurrente_sinDeadlock() throws InterruptedException {
        var cuentaA = new EjerciciosConcurrencia.CuentaBancariaConcurrente(1, 10_000.0);
        var cuentaB = new EjerciciosConcurrencia.CuentaBancariaConcurrente(2, 10_000.0);

        CountDownLatch latch = new CountDownLatch(100);

        // 50 hilos: A→B y 50 hilos: B→A — sin orden fijo esto causaría deadlock
        for (int i = 0; i < 50; i++) {
            new Thread(() -> {
                try { EjerciciosConcurrencia.CuentaBancariaConcurrente.transferir(cuentaA, cuentaB, 10); }
                catch (Exception e) { /* saldo insuficiente, ok */ }
                finally { latch.countDown(); }
            }).start();

            new Thread(() -> {
                try { EjerciciosConcurrencia.CuentaBancariaConcurrente.transferir(cuentaB, cuentaA, 10); }
                catch (Exception e) { /* ok */ }
                finally { latch.countDown(); }
            }).start();
        }

        boolean termino = latch.await(5, TimeUnit.SECONDS);
        assertThat(termino).isTrue(); // si hay deadlock, esto falla por timeout

        // El total siempre debe conservarse
        assertThat(cuentaA.getSaldo() + cuentaB.getSaldo()).isEqualTo(20_000.0);
    }

    @Test
    @DisplayName("10c - Anti-deadlock: saldo insuficiente lanza excepción")
    void cuentaConcurrente_saldoInsuficiente() {
        var cuentaA = new EjerciciosConcurrencia.CuentaBancariaConcurrente(1, 100.0);
        var cuentaB = new EjerciciosConcurrencia.CuentaBancariaConcurrente(2, 50.0);

        assertThatThrownBy(() ->
            EjerciciosConcurrencia.CuentaBancariaConcurrente.transferir(cuentaA, cuentaB, 500.0)
        ).isInstanceOf(IllegalStateException.class)
         .hasMessageContaining("Saldo insuficiente");
    }
}
