package com.curso.java.excepciones;

import java.util.Optional;

/**
 * ═══════════════════════════════════════════════════════
 * Módulo 04 — Manejo de Excepciones
 * ═══════════════════════════════════════════════════════
 */

// ════════════════════════════════════
// Ejercicio 01 — Excepciones personalizadas
//
// PREGUNTA: ¿Cuándo creas una excepción personalizada?
//           ¿Checked vs Unchecked? ¿Cuál es la regla de Bloch?
//           Bloch: "Use checked exceptions for recoverable conditions
//                   and runtime exceptions for programming errors."
// ════════════════════════════════════

// Excepción checked — el llamador DEBE manejarla o propagarla
class SaldoInsuficienteException extends Exception {
    private final double saldoActual;
    private final double montoRequerido;

    public SaldoInsuficienteException(double saldoActual, double montoRequerido) {
        super(String.format("Saldo insuficiente. Actual: %.2f, Requerido: %.2f",
            saldoActual, montoRequerido));
        this.saldoActual   = saldoActual;
        this.montoRequerido = montoRequerido;
    }

    public double getSaldoActual()    { return saldoActual; }
    public double getMontoRequerido() { return montoRequerido; }
}

// Excepción unchecked — error de programación, no es recuperable
class CuentaNoEncontradaException extends RuntimeException {
    private final String numeroCuenta;

    public CuentaNoEncontradaException(String numeroCuenta) {
        super("Cuenta no encontrada: " + numeroCuenta);
        this.numeroCuenta = numeroCuenta;
    }

    public String getNumeroCuenta() { return numeroCuenta; }
}

// ════════════════════════════════════
// Ejercicio 02 — Clase con manejo correcto de excepciones
//
// PREGUNTA: ¿Qué hace el bloque finally? ¿Se ejecuta siempre?
//           ¿Qué es try-with-resources y cómo funciona Autocloseable?
//           ¿Puedes tener catch múltiples? ¿Y multi-catch (|)?
// ════════════════════════════════════

public class CuentaBancaria {

    private final String numeroCuenta;
    private double saldo;

    public CuentaBancaria(String numeroCuenta, double saldoInicial) {
        if (numeroCuenta == null || numeroCuenta.isBlank())
            throw new IllegalArgumentException("Número de cuenta requerido");
        if (saldoInicial < 0)
            throw new IllegalArgumentException("Saldo inicial no puede ser negativo");

        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    public void depositar(double monto) {
        if (monto <= 0) throw new IllegalArgumentException("El monto de depósito debe ser positivo");
        saldo += monto;
    }

    public void retirar(double monto) throws SaldoInsuficienteException {
        if (monto <= 0) throw new IllegalArgumentException("El monto debe ser positivo");
        if (monto > saldo) throw new SaldoInsuficienteException(saldo, monto);
        saldo -= monto;
    }

    /**
     * Transferencia entre cuentas con manejo de múltiples excepciones.
     * Demuestra: catch múltiple, finally, y encadenamiento de excepciones.
     */
    public static void transferir(CuentaBancaria origen, CuentaBancaria destino, double monto) {
        try {
            origen.retirar(monto);
            destino.depositar(monto);
            System.out.printf("✅ Transferencia de %.2f: %s → %s%n",
                monto, origen.numeroCuenta, destino.numeroCuenta);
        } catch (SaldoInsuficienteException e) {
            // Encadenar excepción: preserva la causa original
            throw new RuntimeException("Transferencia fallida: " + e.getMessage(), e);
        } finally {
            // finally SIEMPRE se ejecuta, incluso si hay excepción
            System.out.println("Operación de transferencia completada (finally)");
        }
    }

    /**
     * Demuestra try-with-resources con un "recurso" simulado.
     */
    public String generarEstado() {
        // En uso real: try (Connection con = db.getConnection()) { ... }
        try (RecursoSimulado recurso = new RecursoSimulado("estado-" + numeroCuenta)) {
            return recurso.leerDatos() + " | Saldo: $" + saldo;
        }
    }

    public double getSaldo() { return saldo; }
    public String getNumeroCuenta() { return numeroCuenta; }

    // Recurso simulado que implementa AutoCloseable (requerido para try-with-resources)
    static class RecursoSimulado implements AutoCloseable {
        private final String nombre;
        private boolean cerrado = false;

        RecursoSimulado(String nombre) {
            this.nombre = nombre;
            System.out.println("🔓 Recurso abierto: " + nombre);
        }

        public String leerDatos() {
            if (cerrado) throw new IllegalStateException("Recurso ya cerrado");
            return "datos:" + nombre;
        }

        @Override
        public void close() {
            cerrado = true;
            System.out.println("🔒 Recurso cerrado: " + nombre);
        }

        public boolean isCerrado() { return cerrado; }
    }

    /**
     * Patrón de excepción como Optional — cuando no lanzar es correcto.
     * PREGUNTA: ¿Cuándo devuelves Optional en lugar de lanzar excepción?
     */
    public static Optional<CuentaBancaria> buscarCuenta(
            java.util.Map<String, CuentaBancaria> cuentas, String numero) {
        return Optional.ofNullable(cuentas.get(numero));
    }
}
