package com.curso.java.poo;

import java.util.ArrayList;
import java.util.List;

// ═══════════════════════════════════════════════════════
// Ejercicio 07 — Patrón Singleton (Thread-safe)
//
// OBJETIVO: Implementar el patrón más preguntado en entrevistas de Java.
// NIVEL: 🟡 Intermedio → 🟠 Avanzado
//
// PREGUNTAS DE ENTREVISTA:
//   - ¿Cuántas formas hay de implementar Singleton en Java?
//   - ¿Por qué el double-checked locking necesita volatile?
//   - ¿Cómo puede romperse un Singleton (reflexión, serialización, clonación)?
//   - ¿El Enum Singleton resuelve todos estos problemas?
// ═══════════════════════════════════════════════════════

// Forma 1: Inicialización estática (simple, thread-safe, pero carga siempre)
class ConfiguracionApp {

    private static final ConfiguracionApp INSTANCIA = new ConfiguracionApp();
    private String ambiente;
    private int timeoutMs;

    private ConfiguracionApp() {
        this.ambiente = "desarrollo";
        this.timeoutMs = 5000;
    }

    public static ConfiguracionApp getInstance() { return INSTANCIA; }

    public String getAmbiente()    { return ambiente; }
    public int    getTimeoutMs()   { return timeoutMs; }
    public void   setAmbiente(String a) { this.ambiente = a; }
}

// Forma 2: Enum Singleton — la forma más robusta según Effective Java
enum BaseDatos {
    INSTANCIA;

    private String url = "jdbc:localhost:5432/midb";

    public String getUrl()        { return url; }
    public void   setUrl(String u){ this.url = u; }
    public void   ejecutarQuery(String sql) {
        System.out.println("Ejecutando en " + url + ": " + sql);
    }
}


// ═══════════════════════════════════════════════════════
// Ejercicio 08 — Patrón Strategy (Estrategias de descuento)
//
// OBJETIVO: Ver cómo las interfaces permiten intercambiar algoritmos en runtime.
// NIVEL: 🟡 Intermedio
//
// PREGUNTAS DE ENTREVISTA:
//   - ¿Cómo simplificarías este patrón con lambdas en Java 8+?
//   - ¿Cuál es la diferencia entre Strategy y Template Method?
// ═══════════════════════════════════════════════════════

interface EstrategiaDescuento {
    double calcularDescuento(double precioOriginal);
    String getNombre();
}

class DescuentoPorcentaje implements EstrategiaDescuento {
    private final double porcentaje;
    public DescuentoPorcentaje(double porcentaje) { this.porcentaje = porcentaje; }

    @Override public double calcularDescuento(double p) { return p * (porcentaje / 100); }
    @Override public String getNombre() { return porcentaje + "% descuento"; }
}

class DescuentoFijo implements EstrategiaDescuento {
    private final double monto;
    public DescuentoFijo(double monto) { this.monto = monto; }

    @Override public double calcularDescuento(double p) { return Math.min(monto, p); }
    @Override public String getNombre() { return "$" + monto + " descuento fijo"; }
}

class CarritoCompras {
    private double total;
    private EstrategiaDescuento estrategia;

    public CarritoCompras(double total) { this.total = total; }

    public void setEstrategia(EstrategiaDescuento e) { this.estrategia = e; }

    public double calcularPrecioFinal() {
        if (estrategia == null) return total;
        return total - estrategia.calcularDescuento(total);
    }
}


// ═══════════════════════════════════════════════════════
// Ejercicio 09 — Lista Enlazada Simple (implementación manual)
//
// OBJETIVO: Entender punteros/referencias y estructuras de datos desde cero.
// NIVEL: 🟠 Avanzado
//
// PREGUNTAS DE ENTREVISTA:
//   - ¿Cuándo usarías LinkedList vs ArrayList?
//   - ¿Cómo detectas si una lista enlazada tiene un ciclo? (algoritmo de Floyd)
//   - ¿Cómo invertirías una lista enlazada in-place?
// ═══════════════════════════════════════════════════════

class ListaEnlazada<T> {

    // Nodo interno — clase estática para eficiencia
    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;
        Nodo(T dato) { this.dato = dato; }
    }

    private Nodo<T> cabeza;
    private int tamanio;

    public void agregarAlFrente(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        tamanio++;
    }

    public void agregarAlFinal(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cabeza == null) { cabeza = nuevo; }
        else {
            Nodo<T> actual = cabeza;
            while (actual.siguiente != null) actual = actual.siguiente;
            actual.siguiente = nuevo;
        }
        tamanio++;
    }

    public T eliminarFrente() {
        if (cabeza == null) throw new java.util.NoSuchElementException("Lista vacía");
        T dato = cabeza.dato;
        cabeza = cabeza.siguiente;
        tamanio--;
        return dato;
    }

    // Invertir in-place — O(n) tiempo, O(1) espacio
    public void invertir() {
        Nodo<T> anterior = null;
        Nodo<T> actual = cabeza;
        while (actual != null) {
            Nodo<T> siguiente = actual.siguiente;
            actual.siguiente = anterior;
            anterior = actual;
            actual = siguiente;
        }
        cabeza = anterior;
    }

    public int size()     { return tamanio; }
    public boolean isEmpty() { return tamanio == 0; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Nodo<T> actual = cabeza;
        while (actual != null) {
            sb.append(actual.dato);
            if (actual.siguiente != null) sb.append(" → ");
            actual = actual.siguiente;
        }
        return sb.append("]").toString();
    }
}


// ═══════════════════════════════════════════════════════
// Ejercicio 10 — Patrón Observer (Sistema de Notificaciones)
//
// OBJETIVO: Practicar el patrón más usado en event-driven programming.
// NIVEL: 🟠 Avanzado
//
// PREGUNTAS DE ENTREVISTA:
//   - ¿Cómo se relaciona Observer con el patrón Pub/Sub?
//   - ¿Qué problemas puede causar si los observadores no se eliminan? (memory leaks)
//   - ¿Cómo implementarías esto con java.util.EventListener?
// ═══════════════════════════════════════════════════════

interface Observador {
    void actualizar(String evento, Object datos);
}

class SistemaEventos {
    private final List<Observador> observadores = new ArrayList<>();

    public void suscribir(Observador o)   { observadores.add(o); }
    public void desuscribir(Observador o) { observadores.remove(o); }

    public void publicar(String evento, Object datos) {
        observadores.forEach(o -> o.actualizar(evento, datos));
    }
}
