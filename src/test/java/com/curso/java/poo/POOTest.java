package com.curso.java.poo;

import org.junit.jupiter.api.*;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Módulo 02 — Programación Orientada a Objetos")
class POOTest {

    @Nested
    @DisplayName("Ejercicio 01: Jerarquía de Figuras")
    class FigurasTest {

        @Test
        @DisplayName("Área del círculo = π * r²")
        void testAreaCirculo() {
            Circulo c = new Circulo(5);
            assertEquals(Math.PI * 25, c.area(), 0.001);
        }

        @Test
        @DisplayName("Área del rectángulo = ancho * alto")
        void testAreaRectangulo() {
            Rectangulo r = new Rectangulo(4, 6);
            assertEquals(24.0, r.area(), 0.001);
        }

        @Test
        @DisplayName("Polimorfismo: describir() funciona para cualquier Figura")
        void testPolimorfismo() {
            Figura[] figuras = {new Circulo(3), new Rectangulo(4, 5), new Triangulo(3, 4, 5)};
            for (Figura f : figuras) {
                assertNotNull(f.describir());
                assertTrue(f.area() > 0);
                assertTrue(f.perimetro() > 0);
            }
        }

        @Test
        @DisplayName("Triángulo inválido lanza excepción")
        void testTrianguloInvalido() {
            assertThrows(IllegalArgumentException.class, () -> new Triangulo(1, 2, 10));
        }

        @Test
        @DisplayName("Círculo con radio negativo lanza excepción")
        void testCirculoRadioNegativo() {
            assertThrows(IllegalArgumentException.class, () -> new Circulo(-1));
        }
    }

    @Nested
    @DisplayName("Ejercicio 02: Sistema de Pagos")
    class PagoTest {

        @Test
        @DisplayName("PagoTarjeta procesa correctamente dentro del límite")
        void testPagoTarjetaExitoso() {
            ProcesadorPago pago = new PagoTarjeta("1234", new BigDecimal("1000"));
            assertTrue(pago.procesarPago(new BigDecimal("500"), "Laptop"));
        }

        @Test
        @DisplayName("PagoTarjeta rechaza si excede el límite")
        void testPagoTarjetaExcedeLimite() {
            ProcesadorPago pago = new PagoTarjeta("1234", new BigDecimal("100"));
            assertFalse(pago.procesarPago(new BigDecimal("500"), "Laptop"));
        }

        @Test
        @DisplayName("ServicioPago funciona con cualquier ProcesadorPago")
        void testServicioPagoPolimorfismo() {
            ServicioPago conTarjeta = new ServicioPago(
                new PagoTarjeta("9999", new BigDecimal("5000"))
            );
            ServicioPago conPayPal = new ServicioPago(
                new PagoPayPal("user@mail.com")
            );

            assertTrue(conTarjeta.realizarCompra(new BigDecimal("100"), "Libro"));
            assertTrue(conPayPal.realizarCompra(new BigDecimal("200"), "Curso"));
        }
    }

    @Nested
    @DisplayName("Ejercicio 03: Empleado Inmutable + Builder")
    class EmpleadoTest {

        @Test
        @DisplayName("Builder crea Empleado con todos los campos")
        void testBuilder() {
            Empleado e = new Empleado.Builder("E001", "Ana García")
                .puesto("Desarrolladora Senior")
                .salario(85000)
                .habilidades(List.of("Java", "Spring", "SQL"))
                .build();

            assertEquals("E001", e.getId());
            assertEquals("Ana García", e.getNombre());
            assertEquals("Desarrolladora Senior", e.getPuesto());
            assertEquals(85000.0, e.getSalario(), 0.01);
            assertEquals(3, e.getHabilidades().size());
        }

        @Test
        @DisplayName("La lista de habilidades es inmutable")
        void testInmutabilidadLista() {
            Empleado e = new Empleado.Builder("E002", "Carlos")
                .habilidades(List.of("Python"))
                .build();

            assertThrows(UnsupportedOperationException.class,
                () -> e.getHabilidades().add("Java"));
        }

        @Test
        @DisplayName("ID o nombre nulo lanza excepción en Builder")
        void testValidacionBuilder() {
            assertThrows(IllegalArgumentException.class,
                () -> new Empleado.Builder(null, "Juan"));
            assertThrows(IllegalArgumentException.class,
                () -> new Empleado.Builder("E001", ""));
        }
    }

    @Nested
    @DisplayName("Ejercicio 04: Enum EstadoPedido")
    class EstadoPedidoTest {

        @Test
        @DisplayName("Transiciones válidas del flujo de pedido")
        void testTransicionesValidas() {
            assertTrue(EstadoPedido.CREADO.puedeTransicionarA(EstadoPedido.PAGADO));
            assertTrue(EstadoPedido.PAGADO.puedeTransicionarA(EstadoPedido.EN_PREPARACION));
            assertTrue(EstadoPedido.EN_PREPARACION.puedeTransicionarA(EstadoPedido.ENVIADO));
            assertTrue(EstadoPedido.ENVIADO.puedeTransicionarA(EstadoPedido.ENTREGADO));
        }

        @Test
        @DisplayName("No se puede saltar estados")
        void testTransicionesInvalidas() {
            assertFalse(EstadoPedido.CREADO.puedeTransicionarA(EstadoPedido.ENVIADO));
            assertFalse(EstadoPedido.ENTREGADO.puedeTransicionarA(EstadoPedido.CREADO));
        }

        @Test
        @DisplayName("ENTREGADO y CANCELADO son estados finales")
        void testEstadosFinales() {
            for (EstadoPedido estado : EstadoPedido.values()) {
                assertFalse(EstadoPedido.ENTREGADO.puedeTransicionarA(estado));
                assertFalse(EstadoPedido.CANCELADO.puedeTransicionarA(estado));
            }
        }
    }

    @Nested
    @DisplayName("Ejercicio 05: equals(), hashCode() y Comparable")
    class ProductoTest {

        @Test
        @DisplayName("Dos productos con mismo código son iguales")
        void testEquals() {
            Producto p1 = new Producto("SKU-001", "Laptop", 15000);
            Producto p2 = new Producto("SKU-001", "Laptop Pro", 20000); // mismo código
            assertEquals(p1, p2);
        }

        @Test
        @DisplayName("Productos iguales tienen mismo hashCode")
        void testHashCode() {
            Producto p1 = new Producto("SKU-001", "A", 100);
            Producto p2 = new Producto("SKU-001", "B", 200);
            assertEquals(p1.hashCode(), p2.hashCode());
        }

        @Test
        @DisplayName("Comparable: ordena por precio ascendente")
        void testComparable() {
            Producto barato  = new Producto("A", "Mouse",  200);
            Producto caro    = new Producto("B", "Laptop", 15000);
            assertTrue(barato.compareTo(caro) < 0);
        }
    }

    @Nested
    @DisplayName("Ejercicio 06: Pila Genérica")
    class PilaGenericaTest {

        @Test
        @DisplayName("push y pop funcionan en orden LIFO")
        void testLIFO() {
            PilaGenerica<Integer> pila = new PilaGenerica<>();
            pila.push(1);
            pila.push(2);
            pila.push(3);

            assertEquals(3, pila.pop());
            assertEquals(2, pila.pop());
            assertEquals(1, pila.pop());
            assertTrue(pila.isEmpty());
        }

        @Test
        @DisplayName("peek no elimina el elemento")
        void testPeek() {
            PilaGenerica<String> pila = new PilaGenerica<>();
            pila.push("hola");
            assertEquals("hola", pila.peek());
            assertEquals(1, pila.size()); // sigue ahí
        }

        @Test
        @DisplayName("pop en pila vacía lanza EmptyStackException")
        void testPopVacia() {
            assertThrows(java.util.EmptyStackException.class,
                () -> new PilaGenerica<>().pop());
        }

        @Test
        @DisplayName("Funciona con tipos genéricos diferentes")
        void testGenericos() {
            PilaGenerica<String>  pilaStr = new PilaGenerica<>();
            PilaGenerica<Double>  pilaDbl = new PilaGenerica<>();

            pilaStr.push("Java");
            pilaDbl.push(3.14);

            assertEquals("Java", pilaStr.pop());
            assertEquals(3.14, pilaDbl.pop(), 0.001);
        }
    }

    @Nested
    @DisplayName("Ejercicio 07: Singleton")
    class SingletonTest {

        @Test
        @DisplayName("Siempre devuelve la misma instancia")
        void testMismaInstancia() {
            ConfiguracionApp inst1 = ConfiguracionApp.getInstance();
            ConfiguracionApp inst2 = ConfiguracionApp.getInstance();
            assertSame(inst1, inst2);
        }

        @Test
        @DisplayName("Enum Singleton también es la misma instancia")
        void testEnumSingleton() {
            BaseDatos bd1 = BaseDatos.INSTANCIA;
            BaseDatos bd2 = BaseDatos.INSTANCIA;
            assertSame(bd1, bd2);
        }
    }

    @Nested
    @DisplayName("Ejercicio 08: Patrón Strategy")
    class StrategyTest {

        @Test
        @DisplayName("Descuento porcentual: 10% de $1000 = $900 final")
        void testDescuentoPorcentaje() {
            CarritoCompras carrito = new CarritoCompras(1000);
            carrito.setEstrategia(new DescuentoPorcentaje(10));
            assertEquals(900.0, carrito.calcularPrecioFinal(), 0.001);
        }

        @Test
        @DisplayName("Descuento fijo: $50 de $200 = $150 final")
        void testDescuentoFijo() {
            CarritoCompras carrito = new CarritoCompras(200);
            carrito.setEstrategia(new DescuentoFijo(50));
            assertEquals(150.0, carrito.calcularPrecioFinal(), 0.001);
        }

        @Test
        @DisplayName("Descuento fijo no puede superar el precio total")
        void testDescuentoFijoMaximo() {
            CarritoCompras carrito = new CarritoCompras(30);
            carrito.setEstrategia(new DescuentoFijo(100));
            assertEquals(0.0, carrito.calcularPrecioFinal(), 0.001);
        }
    }

    @Nested
    @DisplayName("Ejercicio 09: Lista Enlazada")
    class ListaEnlazadaTest {

        @Test
        @DisplayName("Agregar y eliminar elementos")
        void testAgregarEliminar() {
            ListaEnlazada<Integer> lista = new ListaEnlazada<>();
            lista.agregarAlFinal(1);
            lista.agregarAlFinal(2);
            lista.agregarAlFrente(0);

            assertEquals(3, lista.size());
            assertEquals(0, lista.eliminarFrente());
            assertEquals(2, lista.size());
        }

        @Test
        @DisplayName("Invertir la lista: [1→2→3] → [3→2→1]")
        void testInvertir() {
            ListaEnlazada<Integer> lista = new ListaEnlazada<>();
            lista.agregarAlFinal(1);
            lista.agregarAlFinal(2);
            lista.agregarAlFinal(3);

            lista.invertir();

            assertEquals(3, lista.eliminarFrente());
            assertEquals(2, lista.eliminarFrente());
            assertEquals(1, lista.eliminarFrente());
        }
    }

    @Nested
    @DisplayName("Ejercicio 10: Patrón Observer")
    class ObserverTest {

        @Test
        @DisplayName("Los observadores reciben los eventos publicados")
        void testObserver() {
            SistemaEventos sistema = new SistemaEventos();
            List<String> eventosRecibidos = new java.util.ArrayList<>();

            Observador obs = (evento, datos) -> eventosRecibidos.add(evento + ":" + datos);

            sistema.suscribir(obs);
            sistema.publicar("COMPRA", "Laptop");
            sistema.publicar("PAGO", "Tarjeta");

            assertEquals(2, eventosRecibidos.size());
            assertEquals("COMPRA:Laptop", eventosRecibidos.get(0));
        }

        @Test
        @DisplayName("Desuscribirse evita recibir nuevos eventos")
        void testDesuscribir() {
            SistemaEventos sistema = new SistemaEventos();
            List<String> eventos = new java.util.ArrayList<>();

            Observador obs = (e, d) -> eventos.add(e);
            sistema.suscribir(obs);
            sistema.publicar("E1", null);

            sistema.desuscribir(obs);
            sistema.publicar("E2", null); // este NO debe llegar

            assertEquals(1, eventos.size());
        }
    }
}
