# Módulo 10 — Mini Proyectos

## Objetivo

Integrar todos los módulos anteriores en proyectos pequeños pero realistas que demuestran capacidad de diseño end-to-end.

---

## Mini Proyecto 01: Sistema Bancario (`Banco.java`)

### Características
- Records: `Transaccion(tipo, monto, descripcion, timestamp)`
- Sealed classes: `TipoTransaccion` → `Deposito | Retiro | Transferencia`
- Excepciones custom: `CuentaException` (unchecked)
- Collections: historial de transacciones con `List.copyOf`
- Streams: reportes de saldo, transacciones por tipo, suma
- Optional: búsqueda de cuenta por número

### Conceptos de entrevista demostrados
- Diseño con tipos algebraicos (sealed + records)
- Inmutabilidad del historial
- Separación de dominio y validaciones

---

## Ideas de mini proyectos adicionales

| Proyecto | Módulos que integra |
|----------|-------------------|
| CLI de gestión de tareas (persistencia JSON) | I/O, Colecciones, Java 8 |
| Sistema de inventario con hilos | Concurrencia, Colecciones |
| Servidor HTTP minimalista | I/O (Sockets), Concurrencia |
| Intérprete de expresiones aritméticas | Algoritmos, POO (Strategy) |
| Motor de búsqueda de texto | I/O, Algoritmos, Colecciones |

---

## Criterios de evaluación en entrevista de diseño

1. ¿Separas responsabilidades? (Single Responsibility)
2. ¿Tu diseño es extensible sin modificar código existente? (Open/Closed)
3. ¿Usas las abstracciones correctas (interfaz vs clase abstracta)?
4. ¿Manejas casos borde y errores?
5. ¿Tus tests documentan el comportamiento esperado?
