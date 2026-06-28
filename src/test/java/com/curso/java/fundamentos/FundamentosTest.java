package com.curso.java.fundamentos;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para el Módulo 01 — Fundamentos de Java.
 * Ejecutar con: mvn test -Dtest="FundamentosTest"
 */
@DisplayName("Módulo 01 — Fundamentos de Java")
class FundamentosTest {

    // ===================================================================
    // Ejercicio 01 — FizzBuzz
    // ===================================================================
    @Nested
    @DisplayName("Ejercicio 01: FizzBuzz")
    class FizzBuzzTest {

        private final Ejercicio01_FizzBuzz solucion = new Ejercicio01_FizzBuzz();

        @Test
        @DisplayName("n=15 debe tener FizzBuzz en posición 15 y Fizz en posición 3")
        void testFizzBuzzN15() {
            String[] resultado = solucion.fizzBuzz(15);
            assertEquals(15, resultado.length);
            assertEquals("Fizz",     resultado[2]);   // índice 2 = número 3
            assertEquals("Buzz",     resultado[4]);   // índice 4 = número 5
            assertEquals("FizzBuzz", resultado[14]);  // índice 14 = número 15
        }

        @Test
        @DisplayName("Números que no son múltiplos deben aparecer como String")
        void testNumerosNormales() {
            String[] resultado = solucion.fizzBuzz(5);
            assertEquals("1", resultado[0]);
            assertEquals("2", resultado[1]);
            assertEquals("4", resultado[3]);
        }

        @Test
        @DisplayName("n=1 debe devolver solo ['1']")
        void testN1() {
            String[] resultado = solucion.fizzBuzz(1);
            assertEquals(1, resultado.length);
            assertEquals("1", resultado[0]);
        }
    }

    // ===================================================================
    // Ejercicio 02 — Palíndromo
    // ===================================================================
    @Nested
    @DisplayName("Ejercicio 02: Palíndromo")
    class PalindromoTest {

        private final Ejercicio02_Palindromo solucion = new Ejercicio02_Palindromo();

        @Test
        @DisplayName("'racecar' es palíndromo")
        void testRacecar() {
            assertTrue(solucion.esPalindromo("racecar"));
        }

        @Test
        @DisplayName("Ignora espacios y puntuación: 'A man a plan a canal Panama'")
        void testFraseConEspacios() {
            assertTrue(solucion.esPalindromo("A man a plan a canal Panama"));
        }

        @Test
        @DisplayName("'hello' NO es palíndromo")
        void testNoEsPalindromo() {
            assertFalse(solucion.esPalindromo("hello"));
        }

        @Test
        @DisplayName("Un solo carácter siempre es palíndromo")
        void testUnSoloCaracter() {
            assertTrue(solucion.esPalindromo("a"));
        }

        @Test
        @DisplayName("null devuelve false")
        void testNull() {
            assertFalse(solucion.esPalindromo(null));
        }
    }

    // ===================================================================
    // Ejercicio 03 — Fibonacci
    // ===================================================================
    @Nested
    @DisplayName("Ejercicio 03: Fibonacci")
    class FibonacciTest {

        private final Ejercicio03_Fibonacci solucion = new Ejercicio03_Fibonacci();

        @Test
        @DisplayName("fib(10) = 55 en todas las implementaciones")
        void testFib10() {
            assertEquals(55L, solucion.fibRecursivo(10));
            assertEquals(55L, solucion.fibIterativo(10));
            assertEquals(55L, solucion.fibMemo(10));
        }

        @Test
        @DisplayName("fib(0) = 0 y fib(1) = 1 (casos base)")
        void testCasosBase() {
            assertEquals(0L, solucion.fibIterativo(0));
            assertEquals(1L, solucion.fibIterativo(1));
        }

        @Test
        @DisplayName("fib(50) no debe desbordarse con la versión iterativa")
        void testFib50() {
            assertEquals(12586269025L, solucion.fibIterativo(50));
        }

        @Test
        @DisplayName("n negativo lanza excepción")
        void testNegativo() {
            assertThrows(IllegalArgumentException.class, () -> solucion.fibIterativo(-1));
        }
    }

    // ===================================================================
    // Ejercicio 04 — Anagramas
    // ===================================================================
    @Nested
    @DisplayName("Ejercicio 04: Anagramas")
    class AnagramasTest {

        private final Ejercicio04_Anagramas solucion = new Ejercicio04_Anagramas();

        @Test
        @DisplayName("'listen' y 'silent' son anagramas")
        void testAnagramas() {
            assertTrue(solucion.sonAnagramasOrdenando("listen", "silent"));
            assertTrue(solucion.sonAnagramasFrecuencias("listen", "silent"));
        }

        @Test
        @DisplayName("Ignora espacios y mayúsculas: 'Astronomer' y 'Moon starer'")
        void testConEspacios() {
            assertTrue(solucion.sonAnagramasFrecuencias("Astronomer", "Moon starer"));
        }

        @Test
        @DisplayName("'hello' y 'world' NO son anagramas")
        void testNoAnagramas() {
            assertFalse(solucion.sonAnagramasFrecuencias("hello", "world"));
        }

        @Test
        @DisplayName("Strings de diferente longitud no son anagramas")
        void testDiferenteLongitud() {
            assertFalse(solucion.sonAnagramasFrecuencias("abc", "ab"));
        }
    }

    // ===================================================================
    // Ejercicio 05 — Two Sum
    // ===================================================================
    @Nested
    @DisplayName("Ejercicio 05: Two Sum")
    class TwoSumTest {

        private final Ejercicio05_TwoSum solucion = new Ejercicio05_TwoSum();

        @Test
        @DisplayName("[2,7,11,15] target=9 → índices [0,1]")
        void testCasoBasico() {
            int[] resultado = solucion.twoSumOptimo(new int[]{2, 7, 11, 15}, 9);
            assertArrayEquals(new int[]{0, 1}, resultado);
        }

        @Test
        @DisplayName("[3,2,4] target=6 → índices [1,2]")
        void testCasoMedio() {
            int[] resultado = solucion.twoSumOptimo(new int[]{3, 2, 4}, 6);
            assertArrayEquals(new int[]{1, 2}, resultado);
        }

        @Test
        @DisplayName("[3,3] target=6 → índices [0,1] (duplicados)")
        void testDuplicados() {
            int[] resultado = solucion.twoSumOptimo(new int[]{3, 3}, 6);
            assertArrayEquals(new int[]{0, 1}, resultado);
        }

        @Test
        @DisplayName("Ambas soluciones producen el mismo resultado")
        void testAmbosMetodos() {
            int[] nums = {1, 5, 3, 8, 2};
            assertArrayEquals(
                solucion.twoSumBruta(nums, 10),
                solucion.twoSumOptimo(nums, 10)
            );
        }
    }

    // ===================================================================
    // Ejercicio 06 — Números Primos
    // ===================================================================
    @Nested
    @DisplayName("Ejercicio 06: Números Primos")
    class PrimosTest {

        private final Ejercicio06_Primos solucion = new Ejercicio06_Primos();

        @Test
        @DisplayName("Números primos conocidos")
        void testEsPrimo() {
            assertTrue(solucion.esPrimo(2));
            assertTrue(solucion.esPrimo(3));
            assertTrue(solucion.esPrimo(7));
            assertTrue(solucion.esPrimo(97));
        }

        @Test
        @DisplayName("Números NO primos")
        void testNoEsPrimo() {
            assertFalse(solucion.esPrimo(1));
            assertFalse(solucion.esPrimo(4));
            assertFalse(solucion.esPrimo(100));
        }

        @Test
        @DisplayName("Criba hasta 20 devuelve [2,3,5,7,11,13,17,19]")
        void testCriba() {
            assertArrayEquals(
                new int[]{2, 3, 5, 7, 11, 13, 17, 19},
                solucion.cribaEratostenes(20)
            );
        }
    }

    // ===================================================================
    // Ejercicio 07 — Revertir Palabras
    // ===================================================================
    @Nested
    @DisplayName("Ejercicio 07: Revertir Palabras")
    class RevertirPalabrasTest {

        private final Ejercicio07_RevertirPalabras solucion = new Ejercicio07_RevertirPalabras();

        @Test
        @DisplayName("'Hola mundo Java' → 'Java mundo Hola'")
        void testBasico() {
            assertEquals("Java mundo Hola", solucion.revertirPalabras("Hola mundo Java"));
        }

        @Test
        @DisplayName("Espacios extra se eliminan")
        void testEspaciosExtra() {
            assertEquals("extra espacios", solucion.revertirPalabras("  espacios   extra  "));
        }

        @Test
        @DisplayName("Una sola palabra permanece igual")
        void testUnaPalabra() {
            assertEquals("hola", solucion.revertirPalabras("hola"));
        }
    }

    // ===================================================================
    // Ejercicio 08 — Max Subarreglo (Kadane)
    // ===================================================================
    @Nested
    @DisplayName("Ejercicio 08: Subarreglo con Suma Máxima")
    class MaxSubarregloTest {

        private final Ejercicio08_MaxSubarreglo solucion = new Ejercicio08_MaxSubarreglo();

        @Test
        @DisplayName("Caso clásico de Kadane: suma máxima = 6")
        void testCasoClasico() {
            assertEquals(6, solucion.maxSubarreglo(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        }

        @Test
        @DisplayName("Un solo elemento")
        void testUnElemento() {
            assertEquals(5, solucion.maxSubarreglo(new int[]{5}));
        }

        @Test
        @DisplayName("Todos negativos: devuelve el mayor (menos negativo)")
        void testTodosNegativos() {
            assertEquals(-1, solucion.maxSubarreglo(new int[]{-3, -1, -4, -2}));
        }
    }

    // ===================================================================
    // Ejercicio 09 — Números Romanos
    // ===================================================================
    @Nested
    @DisplayName("Ejercicio 09: Números Romanos")
    class NumerosRomanosTest {

        private final Ejercicio09_NumerosRomanos solucion = new Ejercicio09_NumerosRomanos();

        @Test
        @DisplayName("Conversiones estándar romano → entero")
        void testRomanoAEntero() {
            assertEquals(3,    solucion.romanoAEntero("III"));
            assertEquals(4,    solucion.romanoAEntero("IV"));
            assertEquals(9,    solucion.romanoAEntero("IX"));
            assertEquals(1994, solucion.romanoAEntero("MCMXCIV"));
            assertEquals(58,   solucion.romanoAEntero("LVIII"));
        }

        @Test
        @DisplayName("Conversión inversa entero → romano")
        void testEnteroARomano() {
            assertEquals("XIV",     solucion.enteroARomano(14));
            assertEquals("MCMXCIV", solucion.enteroARomano(1994));
        }

        @Test
        @DisplayName("La conversión es bidireccional (ida y vuelta)")
        void testBidireccional() {
            for (int i = 1; i <= 100; i++) {
                assertEquals(i, solucion.romanoAEntero(solucion.enteroARomano(i)));
            }
        }
    }

    // ===================================================================
    // Ejercicio 10 — Búsqueda Binaria
    // ===================================================================
    @Nested
    @DisplayName("Ejercicio 10: Búsqueda Binaria")
    class BusquedaBinariaTest {

        private final Ejercicio10_BusquedaBinaria solucion = new Ejercicio10_BusquedaBinaria();
        private final int[] nums = {-1, 0, 3, 5, 9, 12};

        @Test
        @DisplayName("Encuentra el elemento en posición media")
        void testEncontrado() {
            assertEquals(4, solucion.busquedaBinariaIterativa(nums, 9));
            assertEquals(4, solucion.busquedaBinariaRecursiva(nums, 9));
        }

        @Test
        @DisplayName("Elemento no existente devuelve -1")
        void testNoEncontrado() {
            assertEquals(-1, solucion.busquedaBinariaIterativa(nums, 2));
            assertEquals(-1, solucion.busquedaBinariaRecursiva(nums, 2));
        }

        @Test
        @DisplayName("Buscar el primer y último elemento")
        void testExtemos() {
            assertEquals(0, solucion.busquedaBinariaIterativa(nums, -1));
            assertEquals(5, solucion.busquedaBinariaIterativa(nums, 12));
        }

        @Test
        @DisplayName("Ambas implementaciones producen el mismo resultado")
        void testAmbosMetodos() {
            for (int target : new int[]{-1, 0, 3, 5, 9, 12, 100}) {
                assertEquals(
                    solucion.busquedaBinariaIterativa(nums, target),
                    solucion.busquedaBinariaRecursiva(nums, target)
                );
            }
        }
    }
}
