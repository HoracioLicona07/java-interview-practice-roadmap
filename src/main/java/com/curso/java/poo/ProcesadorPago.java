package com.curso.java.poo;

import java.math.BigDecimal;

/**
 * Ejercicio 02 — Sistema de Pagos con Interfaces
 *
 * OBJETIVO: Entender interfaces, implementaciones múltiples y el principio de sustitución.
 * NIVEL: 🟢 Básico → 🟡 Intermedio
 *
 * DESCRIPCIÓN:
 *   Diseña un sistema de pagos donde:
 *   - ProcesadorPago: interfaz que define el contrato
 *   - PagoTarjeta, PagoPayPal, PagoTransferencia: implementaciones concretas
 *   - ServicioPago: clase que usa la interfaz (no implementaciones concretas)
 *
 * PREGUNTAS DE ENTREVISTA:
 *   - ¿Cuál es la diferencia entre interfaz y clase abstracta en Java 8+?
 *   - ¿Qué son los métodos default en interfaces y cuándo los usarías?
 *   - Explica el principio de Inversión de Dependencias (SOLID).
 *   - ¿Puede una clase implementar múltiples interfaces en Java? ¿Y extender múltiples clases?
 */
public interface ProcesadorPago {

    /**
     * Procesa un pago por el monto indicado.
     * @return true si el pago fue exitoso, false en caso contrario
     */
    boolean procesarPago(BigDecimal monto, String descripcion);

    /**
     * Devuelve el nombre del método de pago.
     */
    String getMetodo();

    // Método default — comportamiento común opcional
    default String formatearMonto(BigDecimal monto) {
        return String.format("$%.2f MXN", monto);
    }
}

// ─────────────────────────────────────────────
// Implementación 1: Tarjeta de crédito
// ─────────────────────────────────────────────
class PagoTarjeta implements ProcesadorPago {

    private final String ultimosDigitos;
    private final BigDecimal limite;

    public PagoTarjeta(String ultimosDigitos, BigDecimal limite) {
        this.ultimosDigitos = ultimosDigitos;
        this.limite = limite;
    }

    @Override
    public boolean procesarPago(BigDecimal monto, String descripcion) {
        if (monto.compareTo(BigDecimal.ZERO) <= 0) return false;
        if (monto.compareTo(limite) > 0) {
            System.out.println("Pago rechazado: excede límite de " + formatearMonto(limite));
            return false;
        }
        System.out.printf("✅ Tarjeta *%s: %s por %s%n", ultimosDigitos, descripcion, formatearMonto(monto));
        return true;
    }

    @Override
    public String getMetodo() { return "Tarjeta de crédito *" + ultimosDigitos; }
}

// ─────────────────────────────────────────────
// Implementación 2: PayPal
// ─────────────────────────────────────────────
class PagoPayPal implements ProcesadorPago {

    private final String email;

    public PagoPayPal(String email) {
        this.email = email;
    }

    @Override
    public boolean procesarPago(BigDecimal monto, String descripcion) {
        if (monto.compareTo(BigDecimal.ZERO) <= 0) return false;
        System.out.printf("✅ PayPal (%s): %s por %s%n", email, descripcion, formatearMonto(monto));
        return true;
    }

    @Override
    public String getMetodo() { return "PayPal (" + email + ")"; }
}

// ─────────────────────────────────────────────
// Clase de servicio que depende de la INTERFAZ, no de implementaciones concretas
// Esto es el principio de Inversión de Dependencias
// ─────────────────────────────────────────────
class ServicioPago {

    private final ProcesadorPago procesador;

    // Inyección de dependencia por constructor
    public ServicioPago(ProcesadorPago procesador) {
        this.procesador = procesador;
    }

    public boolean realizarCompra(BigDecimal monto, String producto) {
        System.out.println("Procesando con: " + procesador.getMetodo());
        return procesador.procesarPago(monto, "Compra: " + producto);
    }
}
