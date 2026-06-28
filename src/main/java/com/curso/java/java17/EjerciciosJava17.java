package com.curso.java.java17;

import java.util.List;

/**
 * ═══════════════════════════════════════════════════════
 * Módulo 06 — Java 17: Características Modernas
 * ═══════════════════════════════════════════════════════
 */

// ════════════════════════════════════════════
// EJERCICIO 01 — Records (JEP 395, Java 16+)
//
// OBJETIVO: Clases de datos inmutables concisas.
// NIVEL: 🟡 Intermedio
//
// PREGUNTA DE ENTREVISTA:
//   - ¿Qué genera automáticamente un record?
//   - ¿Puedes extender un record? ¿Puede un record extender otra clase?
//   - ¿Cuándo usarías record vs clase normal vs Lombok @Data?
//   - ¿Cómo añades validación en un record?
// ════════════════════════════════════════════

// Record básico — genera constructor, getters, equals, hashCode, toString automáticamente
record Coordenada(double latitud, double longitud) {

    // Constructor compacto: valida los datos sin repetir la asignación
    Coordenada {
        if (latitud < -90 || latitud > 90)
            throw new IllegalArgumentException("Latitud inválida: " + latitud);
        if (longitud < -180 || longitud > 180)
            throw new IllegalArgumentException("Longitud inválida: " + longitud);
    }

    // Método de instancia adicional (records SÍ pueden tenerlos)
    public double distanciaA(Coordenada otra) {
        double dLat = Math.toRadians(otra.latitud() - this.latitud);
        double dLon = Math.toRadians(otra.longitud() - this.longitud);
        return Math.sqrt(dLat * dLat + dLon * dLon) * 6371; // km aproximados
    }
}

// Record con campo calculado (debe ser método, no campo — records son inmutables)
record Rectangulo(double ancho, double alto) {
    public double area()      { return ancho * alto; }
    public double perimetro() { return 2 * (ancho + alto); }
}

// Record anidado
record Pedido(String id, List<String> productos, double total) {
    // Constructor compacto con copia defensiva
    Pedido {
        productos = List.copyOf(productos); // inmutabilidad
    }
}


// ════════════════════════════════════════════
// EJERCICIO 02 — Sealed Classes (JEP 409, Java 17)
//
// OBJETIVO: Jerarquías cerradas de tipos; perfect con pattern matching.
// NIVEL: 🟠 Avanzado
//
// PREGUNTA DE ENTREVISTA:
//   - ¿Qué diferencia hay entre sealed, final y non-sealed?
//   - ¿Por qué sealed classes son útiles con switch expressions?
//   - ¿Cómo se relacionan con el algebraic data types (ADT) de lenguajes funcionales?
// ════════════════════════════════════════════

// Clase sellada: solo estas subclases están permitidas
sealed interface ResultadoOperacion permits Exito, Error, Pendiente {}

record Exito(Object valor)         implements ResultadoOperacion {}
record Error(String mensaje, int codigo) implements ResultadoOperacion {}
record Pendiente(String id)        implements ResultadoOperacion {}


// ════════════════════════════════════════════
// EJERCICIO 03 — Switch Expressions + Pattern Matching
//
// OBJETIVO: switch como expresión (devuelve valor) y pattern matching.
// NIVEL: 🟡 Intermedio → 🟠 Avanzado
//
// PREGUNTA DE ENTREVISTA:
//   - ¿Cuál es la diferencia entre switch statement y switch expression?
//   - ¿Qué es el "exhaustiveness check" en switch con sealed classes?
//   - ¿Qué es pattern matching for instanceof (JEP 394)?
// ════════════════════════════════════════════

class ProcesadorResultados {

    // Switch expression (Java 14+): devuelve un valor con ->
    public String describir(ResultadoOperacion resultado) {
        return switch (resultado) {
            case Exito e    -> "✅ Éxito: " + e.valor();
            case Error er   -> "❌ Error " + er.codigo() + ": " + er.mensaje();
            case Pendiente p -> "⏳ Pendiente: " + p.id();
            // No necesita default porque sealed class garantiza exhaustividad
        };
    }

    // Pattern matching for instanceof (Java 16+)
    // Antes: if (obj instanceof String) { String s = (String) obj; ... }
    // Ahora: if (obj instanceof String s) { ... usa s directamente }
    public String procesarObjeto(Object obj) {
        if (obj instanceof String s && s.length() > 3) {
            return "String largo: " + s.toUpperCase();
        } else if (obj instanceof Integer i) {
            return "Número: " + (i * 2);
        } else if (obj instanceof List<?> lista) {
            return "Lista con " + lista.size() + " elementos";
        } else {
            return "Tipo desconocido: " + obj.getClass().getSimpleName();
        }
    }

    // Switch con pattern matching (Java 21, preview en 17)
    public double calcularArea(Object figura) {
        return switch (figura) {
            case Rectangulo r -> r.area();
            case Coordenada c -> 0.0; // no tiene área
            case null         -> throw new NullPointerException("figura no puede ser null");
            default           -> throw new UnsupportedOperationException("Figura no soportada");
        };
    }
}


// ════════════════════════════════════════════
// EJERCICIO 04 — Text Blocks (JEP 378, Java 15+)
//
// OBJETIVO: Strings multilínea legibles para JSON, SQL, HTML.
// NIVEL: 🟢 Básico
//
// PREGUNTA DE ENTREVISTA:
//   - ¿Qué hace \s al final de una línea en un text block?
//   - ¿Cómo se determina la indentación en text blocks?
//   - ¿Text blocks son más eficientes que String concatenation?
// ════════════════════════════════════════════

class TextBlocksDemo {

    // Antes de Java 15 (difícil de leer y mantener):
    @SuppressWarnings("unused")
    public static final String SQL_ANTIGUO =
        "SELECT u.nombre, u.email\n" +
        "FROM usuarios u\n" +
        "WHERE u.activo = true\n" +
        "ORDER BY u.nombre";

    // Con Text Block (Java 15+):
    public static final String SQL_MODERNO = """
            SELECT u.nombre, u.email
            FROM usuarios u
            WHERE u.activo = true
            ORDER BY u.nombre
            """;

    public static final String JSON_EJEMPLO = """
            {
                "usuario": "admin",
                "roles": ["READ", "WRITE"],
                "activo": true
            }
            """;

    public static final String HTML_TEMPLATE = """
            <html>
                <body>
                    <h1>%s</h1>
                    <p>%s</p>
                </body>
            </html>
            """;

    public String generarHtml(String titulo, String contenido) {
        return HTML_TEMPLATE.formatted(titulo, contenido);
    }
}


// ════════════════════════════════════════════
// EJERCICIO 05-10 — Combinando características Java 17
//
// OBJETIVO: Ver cómo las nuevas features interactúan entre sí.
// ════════════════════════════════════════════

// Sistema de formas con records + sealed classes + switch expression
sealed interface Forma permits Circulo, RectanguloForma, Triangulo {}

record Circulo(double radio)                     implements Forma {}
record RectanguloForma(double ancho, double alto) implements Forma {}
record Triangulo(double base, double altura)     implements Forma {}

class CalculadoraFormas {

    // Switch expression exhaustivo: el compilador verifica que cubrimos todos los casos
    public double calcularArea(Forma forma) {
        return switch (forma) {
            case Circulo c           -> Math.PI * c.radio() * c.radio();
            case RectanguloForma r   -> r.ancho() * r.alto();
            case Triangulo t         -> (t.base() * t.altura()) / 2;
        };
    }

    public String describir(Forma forma) {
        return switch (forma) {
            case Circulo c           -> "Círculo de radio " + c.radio();
            case RectanguloForma r   -> "Rectángulo " + r.ancho() + "x" + r.alto();
            case Triangulo t         -> "Triángulo base=" + t.base() + " altura=" + t.altura();
        };
    }

    public double calcularAreaTotal(List<Forma> formas) {
        return formas.stream()
            .mapToDouble(this::calcularArea)
            .sum();
    }
}
