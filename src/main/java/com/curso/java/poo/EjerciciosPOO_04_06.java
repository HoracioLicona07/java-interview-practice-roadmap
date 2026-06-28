package com.curso.java.poo;

import java.util.Objects;
import java.util.EmptyStackException;

// ═══════════════════════════════════════════════════════
// Ejercicio 04 — Enum con Comportamiento
//
// OBJETIVO: Enum como más que constantes; con campos, métodos y comportamiento.
// NIVEL: 🟡 Intermedio
//
// DESCRIPCIÓN:
//   Crea un enum EstadoPedido que modele el ciclo de vida de un pedido,
//   donde cada estado sabe si puede transicionar al siguiente.
//
// PREGUNTAS DE ENTREVISTA:
//   - ¿Cuál es la diferencia entre enum y una clase con constantes static final?
//   - ¿Puede un enum implementar una interfaz? ¿Puede extender una clase?
//   - ¿Cómo se comparan enums? (== vs .equals())
// ═══════════════════════════════════════════════════════

enum EstadoPedido {
    CREADO("Pedido creado"),
    PAGADO("Pago confirmado"),
    EN_PREPARACION("En preparación"),
    ENVIADO("En camino"),
    ENTREGADO("Entregado"),
    CANCELADO("Cancelado");

    private final String descripcion;

    EstadoPedido(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() { return descripcion; }

    /**
     * Valida si una transición de estado es permitida según el flujo del negocio.
     */
    public boolean puedeTransicionarA(EstadoPedido siguiente) {
        return switch (this) {
            case CREADO          -> siguiente == PAGADO || siguiente == CANCELADO;
            case PAGADO          -> siguiente == EN_PREPARACION || siguiente == CANCELADO;
            case EN_PREPARACION  -> siguiente == ENVIADO;
            case ENVIADO         -> siguiente == ENTREGADO;
            case ENTREGADO, CANCELADO -> false; // estados finales
        };
    }
}


// ═══════════════════════════════════════════════════════
// Ejercicio 05 — Contratos: equals(), hashCode() y Comparable
//
// OBJETIVO: Entender el contrato entre equals y hashCode, y cómo ordenar objetos.
// NIVEL: 🟡 Intermedio
//
// PREGUNTAS DE ENTREVISTA:
//   - ¿Cuál es el contrato entre equals() y hashCode()?
//   - ¿Qué pasa si sobrescribes equals pero no hashCode? (¡trampa clásica!)
//   - ¿Cuál es la diferencia entre Comparable y Comparator?
// ═══════════════════════════════════════════════════════

class Producto implements Comparable<Producto> {

    private final String codigo;
    private final String nombre;
    private final double precio;

    public Producto(String codigo, String nombre, double precio) {
        this.codigo = Objects.requireNonNull(codigo, "código requerido");
        this.nombre = Objects.requireNonNull(nombre, "nombre requerido");
        this.precio = precio;
    }

    // Dos productos son iguales si tienen el mismo código (identidad de negocio)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Producto)) return false;
        Producto otro = (Producto) o;
        return Objects.equals(codigo, otro.codigo);
    }

    // SIEMPRE sobreescribe hashCode cuando sobreescribes equals
    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    // Comparable: orden natural por precio ascendente
    @Override
    public int compareTo(Producto otro) {
        return Double.compare(this.precio, otro.precio);
    }

    public String getCodigo()  { return codigo; }
    public String getNombre()  { return nombre; }
    public double getPrecio()  { return precio; }

    @Override
    public String toString() {
        return String.format("Producto{codigo='%s', nombre='%s', precio=%.2f}", codigo, nombre, precio);
    }
}


// ═══════════════════════════════════════════════════════
// Ejercicio 06 — Genéricos: Implementar una Pila (Stack)
//
// OBJETIVO: Entender generics, type safety y diseño de estructuras de datos.
// NIVEL: 🟡 Intermedio
//
// DESCRIPCIÓN:
//   Implementa una Pila genérica (LIFO) sin usar java.util.Stack.
//
// PREGUNTAS DE ENTREVISTA:
//   - ¿Qué es el type erasure en Java generics?
//   - ¿Cuál es la diferencia entre <T extends Number> y <?> (wildcard)?
//   - ¿Por qué java.util.Stack es considerado "legacy" en Java moderno?
// ═══════════════════════════════════════════════════════

class PilaGenerica<T> {

    private Object[] elementos;
    private int tope;
    private static final int CAPACIDAD_INICIAL = 10;

    public PilaGenerica() {
        elementos = new Object[CAPACIDAD_INICIAL];
        tope = 0;
    }

    public void push(T elemento) {
        if (elemento == null) throw new IllegalArgumentException("No se permiten nulos");
        ensureCapacity();
        elementos[tope++] = elemento;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) throw new EmptyStackException();
        T elemento = (T) elementos[--tope];
        elementos[tope] = null; // ayuda al GC (evitar "loitering")
        return elemento;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) throw new EmptyStackException();
        return (T) elementos[tope - 1];
    }

    public boolean isEmpty()  { return tope == 0; }
    public int     size()     { return tope; }

    // Duplica la capacidad cuando el arreglo interno está lleno
    private void ensureCapacity() {
        if (tope == elementos.length) {
            Object[] nuevo = new Object[elementos.length * 2];
            System.arraycopy(elementos, 0, nuevo, 0, elementos.length);
            elementos = nuevo;
        }
    }
}
