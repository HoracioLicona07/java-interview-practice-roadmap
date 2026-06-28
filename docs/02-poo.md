# Módulo 02 — Programación Orientada a Objetos (POO)

## Objetivo

Dominar los 4 pilares de POO, patrones de diseño fundamentales y las preguntas de entrevista más comunes sobre diseño orientado a objetos.

---

## Los 4 pilares de POO

| Pilar | Descripción | Ejemplo en el módulo |
|-------|-------------|----------------------|
| **Encapsulamiento** | Ocultar estado interno, exponer comportamiento | `Empleado` con builder + campos privados |
| **Herencia** | Reutilizar comportamiento de clases padre | `Figura` → `Circulo`, `Rectangulo` |
| **Polimorfismo** | Mismo mensaje, distintas implementaciones | `figura.calcularArea()` con distintas formas |
| **Abstracción** | Modelar solo lo relevante del dominio | `ProcesadorPago` como interfaz |

---

## Ejercicios

| # | Nombre | Nivel | Patrón / Concepto |
|---|--------|-------|-------------------|
| 01-03 | Figuras geométricas | Básico | Clase abstracta, herencia, polimorfismo |
| 04 | Procesador de Pagos | Intermedio | Interfaz, inyección de dependencias |
| 05 | Empleado inmutable | Intermedio | Inmutabilidad, Builder pattern |
| 06 | Estado de Pedido | Intermedio | Enum con comportamiento, State pattern |
| 07 | Producto comparable | Básico | equals, hashCode, Comparable |
| 08 | Pila genérica | Intermedio | Generics, encapsulamiento |
| 09 | Singleton | Intermedio | Singleton pattern (clase + enum) |
| 10 | Sistema de Descuentos | Avanzado | Strategy pattern |
| 11 | Lista enlazada | Avanzado | Punteros, reversión in-place |
| 12 | Sistema de Eventos | Avanzado | Observer pattern |

---

## Preguntas de entrevista frecuentes

**Conceptos:**
1. ¿Diferencia entre clase abstracta e interfaz? ¿Cuándo usar cada una?
2. ¿Qué es el Principio de Sustitución de Liskov?
3. ¿Cómo implementarías un objeto inmutable?
4. ¿Por qué es importante sobreescribir `equals` y `hashCode` juntos?

**Patrones:**
5. ¿Cómo implementarías un Singleton thread-safe?
6. ¿Qué es el patrón Strategy? Da un ejemplo real.
7. ¿Qué es el patrón Observer? ¿Dónde lo has usado?
8. ¿Qué es el patrón Builder y cuándo es útil?

**Diseño:**
9. Principios SOLID — explica cada uno brevemente.
10. ¿Diferencia entre composición y herencia? ¿Cuál prefieres?

---

## Regla de oro: favorecer composición sobre herencia

```java
// Herencia — acoplamiento fuerte
class AveQueCanta extends Ave { }

// Composición — más flexible
class Ave {
    private final Comportamiento canto; // inyectado
    public Ave(Comportamiento canto) { this.canto = canto; }
}
```
