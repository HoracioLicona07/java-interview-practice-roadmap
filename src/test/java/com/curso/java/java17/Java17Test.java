package com.curso.java.java17;

import org.junit.jupiter.api.*;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Módulo 06 — Java 17: Características Modernas")
class Java17Test {

    @Nested
    @DisplayName("Ejercicio 01: Records")
    class RecordsTest {

        @Test
        @DisplayName("Record genera constructor, getters, equals y toString")
        void testRecordBasico() {
            Coordenada c1 = new Coordenada(19.4326, -99.1332);
            Coordenada c2 = new Coordenada(19.4326, -99.1332);

            // equals generado automáticamente por record
            assertEquals(c1, c2);
            // hashCode consistente con equals
            assertEquals(c1.hashCode(), c2.hashCode());
            // getters generados con el nombre del campo
            assertEquals(19.4326, c1.latitud(), 0.0001);
        }

        @Test
        @DisplayName("Record con validación en constructor compacto")
        void testValidacionRecord() {
            assertThrows(IllegalArgumentException.class,
                () -> new Coordenada(91.0, 0.0));  // latitud inválida
            assertThrows(IllegalArgumentException.class,
                () -> new Coordenada(0.0, -181.0)); // longitud inválida
        }

        @Test
        @DisplayName("Rectángulo record con métodos calculados")
        void testRectanguloRecord() {
            Rectangulo r = new Rectangulo(5, 3);
            assertEquals(15.0, r.area(), 0.001);
            assertEquals(16.0, r.perimetro(), 0.001);
        }

        @Test
        @DisplayName("Pedido con lista inmutable")
        void testPedidoInmutable() {
            Pedido p = new Pedido("PED-001", List.of("Laptop", "Mouse"), 16000.0);
            assertThrows(UnsupportedOperationException.class,
                () -> p.productos().add("Teclado"));
        }
    }

    @Nested
    @DisplayName("Ejercicio 02-03: Sealed Classes + Switch Expression")
    class SealedYSwitchTest {

        private final ProcesadorResultados procesador = new ProcesadorResultados();

        @Test
        @DisplayName("Switch expression describe Exito correctamente")
        void testExito() {
            ResultadoOperacion res = new Exito("usuario creado");
            assertTrue(procesador.describir(res).contains("Éxito"));
        }

        @Test
        @DisplayName("Switch expression describe Error correctamente")
        void testError() {
            ResultadoOperacion res = new Error("No autorizado", 403);
            String desc = procesador.describir(res);
            assertTrue(desc.contains("Error"));
            assertTrue(desc.contains("403"));
        }

        @Test
        @DisplayName("Switch expression describe Pendiente correctamente")
        void testPendiente() {
            ResultadoOperacion res = new Pendiente("TXN-123");
            assertTrue(procesador.describir(res).contains("TXN-123"));
        }

        @Test
        @DisplayName("Pattern matching for instanceof")
        void testPatternMatching() {
            assertEquals("String largo: HELLO", procesador.procesarObjeto("hello"));
            assertEquals("Número: 42", procesador.procesarObjeto(21));
            assertEquals("Lista con 3 elementos", procesador.procesarObjeto(List.of(1,2,3)));
        }
    }

    @Nested
    @DisplayName("Ejercicio 04: Text Blocks")
    class TextBlocksTest {

        private final TextBlocksDemo demo = new TextBlocksDemo();

        @Test
        @DisplayName("SQL text block contiene la query correcta")
        void testSqlTextBlock() {
            assertTrue(TextBlocksDemo.SQL_MODERNO.contains("SELECT"));
            assertTrue(TextBlocksDemo.SQL_MODERNO.contains("WHERE u.activo = true"));
        }

        @Test
        @DisplayName("HTML template genera contenido formateado")
        void testHtmlTemplate() {
            String html = demo.generarHtml("Título", "Contenido de prueba");
            assertTrue(html.contains("<h1>Título</h1>"));
            assertTrue(html.contains("Contenido de prueba"));
        }
    }

    @Nested
    @DisplayName("Ejercicio 05: Formas con Records + Sealed Classes")
    class CalculadoraFormasTest {

        private final CalculadoraFormas calc = new CalculadoraFormas();

        @Test
        @DisplayName("Área del círculo con record")
        void testAreaCirculo() {
            assertEquals(Math.PI * 4, calc.calcularArea(new Circulo(2)), 0.001);
        }

        @Test
        @DisplayName("Área del rectángulo con record")
        void testAreaRectangulo() {
            assertEquals(15.0, calc.calcularArea(new RectanguloForma(3, 5)), 0.001);
        }

        @Test
        @DisplayName("Área total de múltiples formas")
        void testAreaTotal() {
            List<Forma> formas = List.of(
                new RectanguloForma(4, 5),  // 20
                new Triangulo(3, 4)         // 6
            );
            assertEquals(26.0, calc.calcularAreaTotal(formas), 0.001);
        }

        @Test
        @DisplayName("Describir cualquier forma")
        void testDescribir() {
            assertEquals("Círculo de radio 3.0", calc.describir(new Circulo(3)));
            assertEquals("Rectángulo 4.0x5.0",   calc.describir(new RectanguloForma(4, 5)));
        }
    }
}
