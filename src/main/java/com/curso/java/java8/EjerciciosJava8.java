package com.curso.java.java8;

import java.util.*;
import java.util.stream.*;
import java.util.function.*;

/**
 * ═══════════════════════════════════════════════════════
 * Módulo 05 — Java 8: Lambdas, Streams, Optional
 * ═══════════════════════════════════════════════════════
 *
 * Este archivo contiene ejercicios progresivos sobre las
 * características funcionales introducidas en Java 8.
 */
public class EjerciciosJava8 {

    // ════════════════════════════════════════════
    // Datos de prueba compartidos
    // ════════════════════════════════════════════
    record Persona(String nombre, int edad, String ciudad) {}

    // ════════════════════════════════════════════
    // EJERCICIO 01 — Interfaces Funcionales básicas
    //
    // OBJETIVO: Entender Function, Predicate, Consumer, Supplier.
    // NIVEL: 🟡 Intermedio
    //
    // PREGUNTA DE ENTREVISTA:
    //   - ¿Cuál es la diferencia entre Function<T,R> y UnaryOperator<T>?
    //   - ¿Qué hace Function.compose() vs Function.andThen()?
    //   - ¿Qué es una "referencia de método" (method reference)?
    // ════════════════════════════════════════════

    // Predicate<T>: toma un T, devuelve boolean
    public static Predicate<String> esMayorDe5Chars() {
        return s -> s != null && s.length() > 5;
    }

    // Function<T, R>: transforma T en R
    public static Function<String, Integer> longitudPalabra() {
        return String::length; // referencia de método equivalente a s -> s.length()
    }

    // Consumer<T>: consume T sin devolver nada
    public static Consumer<String> imprimirEnMayusculas() {
        return s -> System.out.println(s.toUpperCase());
    }

    // Supplier<T>: produce T sin recibir argumentos
    public static Supplier<List<String>> listaVacia() {
        return ArrayList::new; // referencia de constructor
    }

    // BiFunction<T, U, R>: toma dos argumentos y devuelve uno
    public static BiFunction<String, Integer, String> repetirTexto() {
        return (texto, veces) -> texto.repeat(veces);
    }

    // Composición de funciones con andThen
    public static Function<String, String> limpiarYMayusculas() {
        Function<String, String> limpiar   = String::trim;
        Function<String, String> mayusculas = String::toUpperCase;
        return limpiar.andThen(mayusculas);
    }

    // ════════════════════════════════════════════
    // EJERCICIO 02 — Streams: operaciones básicas
    //
    // OBJETIVO: Dominar filter, map, collect, reduce.
    // NIVEL: 🟡 Intermedio
    //
    // PREGUNTA DE ENTREVISTA:
    //   - ¿Cuál es la diferencia entre operaciones intermedias y terminales?
    //   - ¿Pueden los Streams reutilizarse? ¿Por qué?
    //   - ¿Qué es lazy evaluation en Streams?
    // ════════════════════════════════════════════

    /**
     * Filtra personas mayores de edad y devuelve sus nombres en mayúsculas,
     * ordenados alfabéticamente.
     */
    public List<String> nombresAdultos(List<Persona> personas) {
        return personas.stream()
            .filter(p -> p.edad() >= 18)             // intermedia: filtrar
            .map(p -> p.nombre().toUpperCase())        // intermedia: transformar
            .sorted()                                  // intermedia: ordenar
            .collect(Collectors.toList());             // terminal: recopilar
    }

    /**
     * Calcula el promedio de edades de un grupo de personas.
     */
    public OptionalDouble promedioEdades(List<Persona> personas) {
        return personas.stream()
            .mapToInt(Persona::edad)
            .average();
    }

    /**
     * Agrupa personas por ciudad usando Collectors.groupingBy.
     */
    public Map<String, List<Persona>> agruparPorCiudad(List<Persona> personas) {
        return personas.stream()
            .collect(Collectors.groupingBy(Persona::ciudad));
    }

    /**
     * Reduce: suma total de longitudes de nombres.
     */
    public int sumaLongitudNombres(List<String> nombres) {
        return nombres.stream()
            .mapToInt(String::length)
            .sum(); // equivalente a .reduce(0, Integer::sum)
    }

    // ════════════════════════════════════════════
    // EJERCICIO 03 — Streams avanzados
    //
    // OBJETIVO: flatMap, distinct, limit, takeWhile (Java 9+), Collectors avanzados.
    // NIVEL: 🟠 Avanzado
    // ════════════════════════════════════════════

    /**
     * Dado una lista de listas, aplana a una sola lista sin duplicados.
     * Ejemplo: [[1,2,3],[2,3,4]] → [1,2,3,4]
     */
    public List<Integer> aplanarSinDuplicados(List<List<Integer>> listas) {
        return listas.stream()
            .flatMap(Collection::stream)   // aplana List<List<T>> a Stream<T>
            .distinct()                    // elimina duplicados
            .sorted()
            .collect(Collectors.toList());
    }

    /**
     * Cuenta cuántas personas hay por ciudad.
     * Devuelve Map<ciudad, conteo>.
     */
    public Map<String, Long> contarPorCiudad(List<Persona> personas) {
        return personas.stream()
            .collect(Collectors.groupingBy(Persona::ciudad, Collectors.counting()));
    }

    /**
     * Encuentra la persona más joven.
     */
    public Optional<Persona> personaMasJoven(List<Persona> personas) {
        return personas.stream()
            .min(Comparator.comparingInt(Persona::edad));
    }

    /**
     * Partición: separa mayores y menores de edad.
     * Devuelve Map<Boolean, List<Persona>> donde true = adultos, false = menores.
     */
    public Map<Boolean, List<Persona>> particionarPorEdad(List<Persona> personas) {
        return personas.stream()
            .collect(Collectors.partitioningBy(p -> p.edad() >= 18));
    }

    // ════════════════════════════════════════════
    // EJERCICIO 04 — Optional
    //
    // OBJETIVO: Usar Optional para evitar NullPointerException.
    // NIVEL: 🟡 Intermedio
    //
    // PREGUNTA DE ENTREVISTA:
    //   - ¿Optional.get() es siempre seguro? ¿Cuándo usas orElse vs orElseGet?
    //   - ¿Cuál es la diferencia entre orElse() y orElseGet()?
    //   - ¿Deberías usar Optional como parámetro de método? ¿Por qué no?
    // ════════════════════════════════════════════

    /**
     * Simula buscar un usuario por ID.
     * Devuelve Optional vacío si no existe.
     */
    public Optional<String> buscarUsuario(Map<Integer, String> db, int id) {
        return Optional.ofNullable(db.get(id));
    }

    /**
     * Cadena de Optional: busca usuario → obtiene email → extrae dominio.
     */
    public String obtenerDominio(Map<Integer, String> emailDb, int userId) {
        return Optional.ofNullable(emailDb.get(userId))
            .filter(email -> email.contains("@"))
            .map(email -> email.split("@")[1])
            .orElse("dominio-desconocido");
    }

    /**
     * orElse vs orElseGet:
     * - orElse(valor): SIEMPRE evalúa el valor (aunque Optional no esté vacío)
     * - orElseGet(supplier): evalúa el supplier SOLO si Optional está vacío (lazy)
     *
     * Esto importa cuando la creación del valor es costosa (DB, red, etc.)
     */
    public String demoOrElseVsOrElseGet(Optional<String> opt) {
        // orElseGet es más eficiente cuando la alternativa es costosa
        return opt.orElseGet(() -> "valor-calculado-solo-si-necesario");
    }

    // ════════════════════════════════════════════
    // EJERCICIO 05 — Comparators con lambdas
    //
    // OBJETIVO: Ordenamiento flexible y encadenable con Comparator.
    // NIVEL: 🟡 Intermedio
    // ════════════════════════════════════════════

    /**
     * Ordena personas por ciudad, luego por edad descendente, luego por nombre.
     */
    public List<Persona> ordenarComplejo(List<Persona> personas) {
        return personas.stream()
            .sorted(Comparator.comparing(Persona::ciudad)
                .thenComparing(Comparator.comparingInt(Persona::edad).reversed())
                .thenComparing(Persona::nombre))
            .collect(Collectors.toList());
    }
}
