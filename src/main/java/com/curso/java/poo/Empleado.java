package com.curso.java.poo;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

/**
 * Ejercicio 03 — Clase Inmutable y Patrón Builder
 *
 * OBJETIVO: Entender inmutabilidad, encapsulación y el patrón Builder.
 * NIVEL: 🟡 Intermedio
 *
 * DESCRIPCIÓN:
 *   Diseña una clase Empleado inmutable. Una vez creado, sus datos no cambian.
 *   Usa el patrón Builder para construirlo con múltiples campos opcionales.
 *
 * PREGUNTAS DE ENTREVISTA:
 *   - ¿Qué hace a una clase inmutable en Java? (al menos 5 reglas)
 *   - ¿Por qué String es inmutable en Java?
 *   - ¿Qué ventajas tienen las clases inmutables en concurrencia?
 *   - ¿Cuál es la diferencia entre Empleado e.lista vs List.copyOf(e.getLista())?
 *   - ¿Cuándo usarías Builder vs constructor telescópico?
 */
public final class Empleado {  // final: no se puede extender

    // Todos los campos son private final
    private final String id;
    private final String nombre;
    private final String puesto;
    private final double salario;
    private final List<String> habilidades; // lista defensivamente copiada

    // Constructor privado — solo accesible desde el Builder
    private Empleado(Builder builder) {
        this.id          = builder.id;
        this.nombre      = builder.nombre;
        this.puesto      = builder.puesto;
        this.salario     = builder.salario;
        // Copia defensiva: evita que el llamador modifique la lista interna
        this.habilidades = Collections.unmodifiableList(new ArrayList<>(builder.habilidades));
    }

    // Getters sin setters (inmutabilidad)
    public String getId()           { return id; }
    public String getNombre()       { return nombre; }
    public String getPuesto()       { return puesto; }
    public double getSalario()      { return salario; }
    public List<String> getHabilidades() { return habilidades; }

    @Override
    public String toString() {
        return String.format("Empleado{id='%s', nombre='%s', puesto='%s', salario=%.2f}",
            id, nombre, puesto, salario);
    }

    // ─────────────────────────────────────────────
    // Clase Builder — construye Empleado paso a paso
    // ─────────────────────────────────────────────
    public static class Builder {
        // Campos obligatorios
        private final String id;
        private final String nombre;

        // Campos opcionales con valores por defecto
        private String puesto = "Sin asignar";
        private double salario = 0.0;
        private List<String> habilidades = new ArrayList<>();

        public Builder(String id, String nombre) {
            if (id == null || id.isBlank())     throw new IllegalArgumentException("ID requerido");
            if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre requerido");
            this.id = id;
            this.nombre = nombre;
        }

        public Builder puesto(String puesto) {
            this.puesto = puesto;
            return this; // retorna this para encadenar llamadas (fluent API)
        }

        public Builder salario(double salario) {
            if (salario < 0) throw new IllegalArgumentException("Salario no puede ser negativo");
            this.salario = salario;
            return this;
        }

        public Builder habilidades(List<String> habilidades) {
            this.habilidades = new ArrayList<>(habilidades);
            return this;
        }

        public Empleado build() {
            return new Empleado(this);
        }
    }
}
