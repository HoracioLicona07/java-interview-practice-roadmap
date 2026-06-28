package com.curso.java.miniproyectos;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * ═══════════════════════════════════════════════════════
 * Mini Proyecto 01 — Sistema Bancario Simplificado
 *
 * OBJETIVO: Integrar POO, Collections, Streams, Excepciones,
 *           Records (Java 17) y Optional en una aplicación cohesiva.
 * NIVEL: 🔴 Avanzado
 *
 * Conceptos integrados:
 *   - Records (Java 17): Transaccion
 *   - Sealed classes: TipoTransaccion
 *   - Optional: busquedas que pueden fallar
 *   - Streams: reportes y filtros
 *   - Excepciones personalizadas
 *   - Collections: HashMap, ArrayList, TreeMap
 *   - Builder pattern: Cliente
 *   - Inmutabilidad
 * ═══════════════════════════════════════════════════════
 */

// ─────────────────────────────────────────
// Dominio: Transacción como Record
// ─────────────────────────────────────────
record Transaccion(
    String id,
    String cuentaId,
    TipoTransaccion tipo,
    double monto,
    LocalDateTime fecha,
    String descripcion
) {
    Transaccion {
        Objects.requireNonNull(id, "id requerido");
        Objects.requireNonNull(cuentaId, "cuentaId requerido");
        if (monto <= 0) throw new IllegalArgumentException("monto debe ser positivo");
    }
}

// ─────────────────────────────────────────
// Sealed interface para tipos de transacción
// ─────────────────────────────────────────
sealed interface TipoTransaccion permits TipoTransaccion.Deposito, TipoTransaccion.Retiro, TipoTransaccion.Transferencia {
    record Deposito()                          implements TipoTransaccion {}
    record Retiro()                            implements TipoTransaccion {}
    record Transferencia(String cuentaDestino) implements TipoTransaccion {}
}

// ─────────────────────────────────────────
// Excepciones del dominio
// ─────────────────────────────────────────
class CuentaException extends RuntimeException {
    public CuentaException(String mensaje) { super(mensaje); }
}

// ─────────────────────────────────────────
// Cuenta bancaria con historial de transacciones
// ─────────────────────────────────────────
class Cuenta {

    private final String id;
    private final String titular;
    private double saldo;
    private final List<Transaccion> historial = new ArrayList<>();

    public Cuenta(String id, String titular, double saldoInicial) {
        this.id       = Objects.requireNonNull(id);
        this.titular  = Objects.requireNonNull(titular);
        this.saldo    = saldoInicial >= 0 ? saldoInicial
            : throw new CuentaException("Saldo inicial inválido");
    }

    public void depositar(double monto, String desc) {
        validarMonto(monto);
        saldo += monto;
        registrar(new TipoTransaccion.Deposito(), monto, desc);
    }

    public void retirar(double monto, String desc) {
        validarMonto(monto);
        if (monto > saldo) throw new CuentaException(
            "Saldo insuficiente. Disponible: " + saldo + ", Requerido: " + monto);
        saldo -= monto;
        registrar(new TipoTransaccion.Retiro(), monto, desc);
    }

    public void transferirA(Cuenta destino, double monto) {
        validarMonto(monto);
        if (monto > saldo) throw new CuentaException("Fondos insuficientes para transferir");

        saldo -= monto;
        destino.saldo += monto;

        String txId = UUID.randomUUID().toString().substring(0, 8);
        historial.add(new Transaccion(txId, id,
            new TipoTransaccion.Transferencia(destino.id), monto, LocalDateTime.now(),
            "Transferencia a " + destino.titular));
        destino.historial.add(new Transaccion(txId + "-r", destino.id,
            new TipoTransaccion.Transferencia(id), monto, LocalDateTime.now(),
            "Transferencia de " + titular));
    }

    private void registrar(TipoTransaccion tipo, double monto, String desc) {
        historial.add(new Transaccion(
            UUID.randomUUID().toString().substring(0, 8),
            id, tipo, monto, LocalDateTime.now(), desc
        ));
    }

    private void validarMonto(double monto) {
        if (monto <= 0) throw new IllegalArgumentException("Monto debe ser positivo");
    }

    // ── Consultas con Streams ──
    public double totalDepositado() {
        return historial.stream()
            .filter(t -> t.tipo() instanceof TipoTransaccion.Deposito)
            .mapToDouble(Transaccion::monto)
            .sum();
    }

    public double totalRetirado() {
        return historial.stream()
            .filter(t -> t.tipo() instanceof TipoTransaccion.Retiro)
            .mapToDouble(Transaccion::monto)
            .sum();
    }

    public List<Transaccion> transaccionesMayoresA(double umbral) {
        return historial.stream()
            .filter(t -> t.monto() > umbral)
            .sorted(Comparator.comparing(Transaccion::fecha).reversed())
            .collect(Collectors.toList());
    }

    // Getters
    public String getId()                      { return id; }
    public String getTitular()                 { return titular; }
    public double getSaldo()                   { return saldo; }
    public List<Transaccion> getHistorial()    { return Collections.unmodifiableList(historial); }
}

// ─────────────────────────────────────────
// Banco: repositorio central de cuentas
// ─────────────────────────────────────────
public class Banco {

    private final String nombre;
    private final Map<String, Cuenta> cuentas = new HashMap<>();

    public Banco(String nombre) {
        this.nombre = nombre;
    }

    public Cuenta abrirCuenta(String titular, double saldoInicial) {
        String id = "ACC-" + String.format("%04d", cuentas.size() + 1);
        Cuenta cuenta = new Cuenta(id, titular, saldoInicial);
        cuentas.put(id, cuenta);
        System.out.printf("✅ Cuenta %s creada para %s%n", id, titular);
        return cuenta;
    }

    public Optional<Cuenta> buscarCuenta(String id) {
        return Optional.ofNullable(cuentas.get(id));
    }

    public Cuenta obtenerCuentaOFallar(String id) {
        return buscarCuenta(id)
            .orElseThrow(() -> new CuentaException("Cuenta no encontrada: " + id));
    }

    // ── Reportes con Streams ──

    /** Total de saldos en el banco. */
    public double totalSaldos() {
        return cuentas.values().stream()
            .mapToDouble(Cuenta::getSaldo)
            .sum();
    }

    /** Cliente con mayor saldo. */
    public Optional<Cuenta> cuentaConMayorSaldo() {
        return cuentas.values().stream()
            .max(Comparator.comparingDouble(Cuenta::getSaldo));
    }

    /** Todas las cuentas con saldo superior a un umbral. */
    public List<Cuenta> cuentasConSaldoMayorA(double umbral) {
        return cuentas.values().stream()
            .filter(c -> c.getSaldo() > umbral)
            .sorted(Comparator.comparingDouble(Cuenta::getSaldo).reversed())
            .collect(Collectors.toList());
    }

    /** Resumen por titular (agrupa si tiene múltiples cuentas). */
    public Map<String, Double> saldoPorTitular() {
        return cuentas.values().stream()
            .collect(Collectors.groupingBy(
                Cuenta::getTitular,
                Collectors.summingDouble(Cuenta::getSaldo)
            ));
    }

    public String getNombre()     { return nombre; }
    public int    totalCuentas()  { return cuentas.size(); }
}
