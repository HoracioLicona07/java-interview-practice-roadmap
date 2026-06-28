package com.curso.java.excepciones;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Módulo 04 — Manejo de Excepciones")
class ExcepcionesTest {

    @Test
    @DisplayName("Depositar aumenta el saldo correctamente")
    void testDepositar() {
        CuentaBancaria cuenta = new CuentaBancaria("C001", 1000.0);
        cuenta.depositar(500.0);
        assertEquals(1500.0, cuenta.getSaldo(), 0.001);
    }

    @Test
    @DisplayName("Retirar disminuye el saldo correctamente")
    void testRetirar() throws SaldoInsuficienteException {
        CuentaBancaria cuenta = new CuentaBancaria("C001", 1000.0);
        cuenta.retirar(300.0);
        assertEquals(700.0, cuenta.getSaldo(), 0.001);
    }

    @Test
    @DisplayName("Retirar más de lo disponible lanza SaldoInsuficienteException")
    void testRetiroInsuficiente() {
        CuentaBancaria cuenta = new CuentaBancaria("C001", 100.0);
        SaldoInsuficienteException ex = assertThrows(
            SaldoInsuficienteException.class,
            () -> cuenta.retirar(500.0)
        );
        assertEquals(100.0, ex.getSaldoActual(), 0.001);
        assertEquals(500.0, ex.getMontoRequerido(), 0.001);
    }

    @Test
    @DisplayName("Cuenta con saldo inicial negativo lanza IllegalArgumentException")
    void testCuentaNegativa() {
        assertThrows(IllegalArgumentException.class,
            () -> new CuentaBancaria("C001", -100.0));
    }

    @Test
    @DisplayName("Transferencia exitosa mueve el dinero correctamente")
    void testTransferenciaExitosa() {
        CuentaBancaria origen  = new CuentaBancaria("C001", 1000.0);
        CuentaBancaria destino = new CuentaBancaria("C002", 500.0);

        CuentaBancaria.transferir(origen, destino, 300.0);

        assertEquals(700.0,  origen.getSaldo(),  0.001);
        assertEquals(800.0, destino.getSaldo(), 0.001);
    }

    @Test
    @DisplayName("Transferencia con saldo insuficiente lanza RuntimeException")
    void testTransferenciaFallida() {
        CuentaBancaria origen  = new CuentaBancaria("C001", 100.0);
        CuentaBancaria destino = new CuentaBancaria("C002", 500.0);

        RuntimeException ex = assertThrows(RuntimeException.class,
            () -> CuentaBancaria.transferir(origen, destino, 500.0));

        // Verifica que la causa original está encadenada
        assertInstanceOf(SaldoInsuficienteException.class, ex.getCause());
    }

    @Test
    @DisplayName("Try-with-resources cierra el recurso automáticamente")
    void testTryWithResources() {
        CuentaBancaria.RecursoSimulado recurso;

        try (CuentaBancaria.RecursoSimulado r = new CuentaBancaria.RecursoSimulado("test")) {
            recurso = r;
            assertFalse(r.isCerrado());
        }
        // Después del try, close() fue llamado automáticamente
        assertTrue(recurso.isCerrado());
    }

    @Test
    @DisplayName("Depósito con monto 0 o negativo lanza IllegalArgumentException")
    void testDepositoInvalido() {
        CuentaBancaria cuenta = new CuentaBancaria("C001", 1000.0);
        assertThrows(IllegalArgumentException.class, () -> cuenta.depositar(0));
        assertThrows(IllegalArgumentException.class, () -> cuenta.depositar(-50));
    }
}
