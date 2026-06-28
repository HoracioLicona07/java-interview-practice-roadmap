# Módulo 04 — Manejo de Excepciones

## Objetivo

Diseñar jerarquías de excepciones correctas, usar try-with-resources y entender cuándo lanzar checked vs unchecked.

---

## Jerarquía

```
Throwable
├── Error          — no manejar (OutOfMemoryError, StackOverflowError)
└── Exception
    ├── RuntimeException  — UNCHECKED (no obliga try/catch)
    │   ├── NullPointerException
    │   ├── IllegalArgumentException
    │   └── IllegalStateException
    └── [Checked Exceptions]  — OBLIGA try/catch o throws
        ├── IOException
        └── SaldoInsuficienteException (custom)
```

---

## Reglas de diseño

| Situación | Tipo recomendado |
|-----------|-----------------|
| Error de programación (null, índice) | Unchecked (RuntimeException) |
| Recurso externo (archivo, BD, red) | Checked (IOException, etc.) |
| Regla de negocio que el caller DEBE manejar | Checked |
| Regla de negocio opcional | Unchecked |

---

## Preguntas de entrevista frecuentes

1. ¿Diferencia entre checked y unchecked? ¿Cuándo usar cada una?
2. ¿Qué hace try-with-resources? ¿Qué interfaz debe implementar el recurso?
3. ¿Qué pasa en finally si return está en try?
4. ¿Cuándo es correcto capturar `Exception` genérica?
5. ¿Qué es exception chaining (`initCause`, constructor con `Throwable`)?
