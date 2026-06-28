package com.curso.java.java8;

import org.junit.jupiter.api.*;
import java.util.*;
import java.util.function.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Módulo 05 — Java 8: Lambdas, Streams, Optional")
class Java8Test {

    private final EjerciciosJava8 ej = new EjerciciosJava8();

    // Datos de prueba
    private final List<EjerciciosJava8.Persona> personas = List.of(
        new EjerciciosJava8.Persona("Ana",    30, "CDMX"),
        new EjerciciosJava8.Persona("Carlos", 17, "Guadalajara"),
        new EjerciciosJava8.Persona("María",  25, "CDMX"),
        new EjerciciosJava8.Persona("Pedro",  15, "Monterrey"),
        new EjerciciosJava8.Persona("Sofía",  28, "Guadalajara")
    );

    @Nested
    @DisplayName("Ejercicio 01: Interfaces Funcionales")
    class InterfacesFuncionalesTest {

        @Test
        @DisplayName("Predicate: filtra Strings por longitud")
        void testPredicate() {
            Predicate<String> pred = EjerciciosJava8.esMayorDe5Chars();
            assertTrue(pred.test("JavaIsAwesome"));
            assertFalse(pred.test("Java"));
            assertFalse(pred.test(null));
        }

        @Test
        @DisplayName("Function: transforma String a su longitud")
        void testFunction() {
            Function<String, Integer> fn = EjerciciosJava8.longitudPalabra();
            assertEquals(4, fn.apply("Java"));
            assertEquals(0, fn.apply(""));
        }

        @Test
        @DisplayName("BiFunction: repite texto n veces")
        void testBiFunction() {
            BiFunction<String, Integer, String> fn = EjerciciosJava8.repetirTexto();
            assertEquals("JavaJavaJava", fn.apply("Java", 3));
        }

        @Test
        @DisplayName("Composición: trim + toUpperCase")
        void testComposicion() {
            Function<String, String> fn = EjerciciosJava8.limpiarYMayusculas();
            assertEquals("HELLO", fn.apply("  hello  "));
        }
    }

    @Nested
    @DisplayName("Ejercicio 02: Streams Básicos")
    class StreamsBasicosTest {

        @Test
        @DisplayName("Nombres de adultos en mayúsculas ordenados")
        void testNombresAdultos() {
            List<String> resultado = ej.nombresAdultos(personas);
            assertEquals(List.of("ANA", "MARÍA", "SOFÍA"), resultado);
        }

        @Test
        @DisplayName("Promedio de edades")
        void testPromedioEdades() {
            OptionalDouble promedio = ej.promedioEdades(personas);
            assertTrue(promedio.isPresent());
            assertEquals(23.0, promedio.getAsDouble(), 0.001);
        }

        @Test
        @DisplayName("Agrupar por ciudad")
        void testAgruparPorCiudad() {
            Map<String, List<EjerciciosJava8.Persona>> grupos = ej.agruparPorCiudad(personas);
            assertEquals(3, grupos.size()); // CDMX, Guadalajara, Monterrey
            assertEquals(2, grupos.get("CDMX").size());
        }
    }

    @Nested
    @DisplayName("Ejercicio 03: Streams Avanzados")
    class StreamsAvanzadosTest {

        @Test
        @DisplayName("Aplanar lista de listas sin duplicados")
        void testAplanar() {
            List<List<Integer>> entrada = List.of(
                List.of(1, 2, 3),
                List.of(2, 3, 4),
                List.of(5)
            );
            List<Integer> resultado = ej.aplanarSinDuplicados(entrada);
            assertEquals(List.of(1, 2, 3, 4, 5), resultado);
        }

        @Test
        @DisplayName("Contar personas por ciudad")
        void testContarPorCiudad() {
            Map<String, Long> conteos = ej.contarPorCiudad(personas);
            assertEquals(2L, conteos.get("CDMX"));
            assertEquals(2L, conteos.get("Guadalajara"));
            assertEquals(1L, conteos.get("Monterrey"));
        }

        @Test
        @DisplayName("Persona más joven")
        void testPersonaMasJoven() {
            Optional<EjerciciosJava8.Persona> masJoven = ej.personaMasJoven(personas);
            assertTrue(masJoven.isPresent());
            assertEquals("Pedro", masJoven.get().nombre());
        }

        @Test
        @DisplayName("Particionar adultos y menores")
        void testParticion() {
            Map<Boolean, List<EjerciciosJava8.Persona>> particion = ej.particionarPorEdad(personas);
            assertEquals(3, particion.get(true).size());  // adultos
            assertEquals(2, particion.get(false).size()); // menores
        }
    }

    @Nested
    @DisplayName("Ejercicio 04: Optional")
    class OptionalTest {

        @Test
        @DisplayName("Buscar usuario existente devuelve Optional con valor")
        void testUsuarioExistente() {
            Map<Integer, String> db = Map.of(1, "admin@mail.com");
            Optional<String> resultado = ej.buscarUsuario(db, 1);
            assertTrue(resultado.isPresent());
            assertEquals("admin@mail.com", resultado.get());
        }

        @Test
        @DisplayName("Buscar usuario inexistente devuelve Optional vacío")
        void testUsuarioInexistente() {
            Optional<String> resultado = ej.buscarUsuario(Map.of(), 99);
            assertFalse(resultado.isPresent());
        }

        @Test
        @DisplayName("Extraer dominio de email")
        void testObtenerDominio() {
            Map<Integer, String> emails = Map.of(1, "user@gmail.com");
            assertEquals("gmail.com", ej.obtenerDominio(emails, 1));
            assertEquals("dominio-desconocido", ej.obtenerDominio(emails, 99));
        }
    }
}
