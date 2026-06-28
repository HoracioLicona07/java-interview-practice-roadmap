package com.curso.java.miniproyectos;

import org.junit.jupiter.api.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Mini Proyecto 01 — Sistema Bancario")
class BancoTest {

    private Banco banco;

    @BeforeEach
    void setUp() {
        banco = new Banco("Banco Curso Java");
    }

    @Test
    @DisplayName("Abrir cuenta crea cuenta con saldo inicial")
    void testAbrirCuenta() {
        Cuenta cuenta = banco.abrirCuenta("Ana García", 5000.0);
        assertNotNull(cuenta.getId());
        assertEquals("Ana García", cuenta.getTitular());
        assertEquals(5000.0, cuenta.getSaldo(), 0.001);
    }

    @Test
    @DisplayName("Depositar aumenta el saldo y registra transacción")
    void testDepositar() {
        Cuenta cuenta = banco.abrirCuenta("Carlos", 1000.0);
        cuenta.depositar(500.0, "Nómina");

        assertEquals(1500.0, cuenta.getSaldo(), 0.001);
        assertEquals(1, cuenta.getHistorial().size());
        assertInstanceOf(TipoTransaccion.Deposito.class, cuenta.getHistorial().get(0).tipo());
    }

    @Test
    @DisplayName("Retirar reduce el saldo correctamente")
    void testRetirar() {
        Cuenta cuenta = banco.abrirCuenta("María", 2000.0);
        cuenta.retirar(800.0, "Pago renta");

        assertEquals(1200.0, cuenta.getSaldo(), 0.001);
    }

    @Test
    @DisplayName("Retirar más del saldo lanza CuentaException")
    void testRetiroInsuficiente() {
        Cuenta cuenta = banco.abrirCuenta("Pedro", 100.0);
        assertThrows(CuentaException.class, () -> cuenta.retirar(500.0, "Imposible"));
    }

    @Test
    @DisplayName("Transferencia mueve saldo entre cuentas")
    void testTransferencia() {
        Cuenta origen  = banco.abrirCuenta("Sofía", 3000.0);
        Cuenta destino = banco.abrirCuenta("Luis", 1000.0);

        origen.transferirA(destino, 1000.0);

        assertEquals(2000.0, origen.getSaldo(),  0.001);
        assertEquals(2000.0, destino.getSaldo(), 0.001);

        // Ambas cuentas deben tener la transacción en su historial
        assertEquals(1, origen.getHistorial().size());
        assertEquals(1, destino.getHistorial().size());
    }

    @Test
    @DisplayName("buscarCuenta devuelve Optional vacío si no existe")
    void testBuscarCuentaInexistente() {
        assertFalse(banco.buscarCuenta("XXX-9999").isPresent());
    }

    @Test
    @DisplayName("totalSaldos suma todos los saldos del banco")
    void testTotalSaldos() {
        banco.abrirCuenta("A", 1000.0);
        banco.abrirCuenta("B", 2000.0);
        banco.abrirCuenta("C", 3000.0);

        assertEquals(6000.0, banco.totalSaldos(), 0.001);
    }

    @Test
    @DisplayName("cuentaConMayorSaldo encuentra al cliente más rico")
    void testCuentaMayorSaldo() {
        banco.abrirCuenta("Pobre",  100.0);
        banco.abrirCuenta("Rico",  9999.0);
        banco.abrirCuenta("Medio", 5000.0);

        Optional<Cuenta> mayor = banco.cuentaConMayorSaldo();
        assertTrue(mayor.isPresent());
        assertEquals("Rico", mayor.get().getTitular());
    }

    @Test
    @DisplayName("totalDepositado y totalRetirado calculan correctamente")
    void testTotales() {
        Cuenta cuenta = banco.abrirCuenta("Test", 1000.0);
        cuenta.depositar(500.0, "D1");
        cuenta.depositar(300.0, "D2");
        cuenta.retirar(200.0,  "R1");

        assertEquals(800.0, cuenta.totalDepositado(), 0.001);
        assertEquals(200.0, cuenta.totalRetirado(),   0.001);
    }

    @Test
    @DisplayName("Historial es inmutable desde afuera")
    void testHistorialInmutable() {
        Cuenta cuenta = banco.abrirCuenta("Test", 500.0);
        assertThrows(UnsupportedOperationException.class,
            () -> cuenta.getHistorial().clear());
    }

    @Test
    @DisplayName("saldoPorTitular agrupa correctamente")
    void testSaldoPorTitular() {
        banco.abrirCuenta("Ana",   1000.0);
        banco.abrirCuenta("Bob",   2000.0);

        Map<String, Double> mapa = banco.saldoPorTitular();
        assertEquals(1000.0, mapa.get("Ana"), 0.001);
        assertEquals(2000.0, mapa.get("Bob"), 0.001);
    }
}
