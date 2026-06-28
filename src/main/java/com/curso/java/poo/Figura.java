package com.curso.java.poo;

/**
 * Ejercicio 01 — Jerarquía de Figuras Geométricas
 *
 * OBJETIVO: Practicar clases abstractas, herencia y polimorfismo.
 * NIVEL: 🟢 Básico
 *
 * DESCRIPCIÓN:
 *   Diseña una jerarquía de figuras geométricas con:
 *   - Figura (abstracta): tiene nombre y métodos abstractos area() y perimetro()
 *   - Circulo: hereda de Figura
 *   - Rectangulo: hereda de Figura
 *   - Triangulo: hereda de Figura
 *
 * PREGUNTAS DE ENTREVISTA:
 *   - ¿Cuándo usas clase abstracta vs interfaz?
 *   - ¿Qué es el polimorfismo y cómo se demuestra aquí?
 *   - ¿Puede una clase abstracta tener constructor? ¿Para qué sirve?
 *   - Explica el principio Open/Closed de SOLID.
 */

// Clase abstracta base — define el contrato
public abstract class Figura {

    private final String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    // Métodos abstractos — cada figura calcula a su manera
    public abstract double area();
    public abstract double perimetro();

    // Método concreto que usa los abstractos (polimorfismo)
    public String describir() {
        return String.format("%s | Área: %.2f | Perímetro: %.2f", nombre, area(), perimetro());
    }
}
