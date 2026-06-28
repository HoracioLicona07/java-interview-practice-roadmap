# ☕ Java Interview Practice Roadmap

> Repositorio educativo para aprender Java de forma progresiva, con ejercicios prácticos orientados a entrevistas técnicas de software engineering.

---

## 🎯 ¿Para quién es este repositorio?

- Estudiantes que están aprendiendo Java desde cero o con conocimientos básicos.
- Desarrolladores que quieren prepararse para entrevistas técnicas.
- Profesionales que desean reforzar fundamentos y conocer características modernas de Java.

---

## 🗺️ Mapa de módulos

| # | Módulo | Nivel | Temas |
|---|--------|-------|-------|
| 01 | [Fundamentos](docs/01-fundamentos.md) | 🟢 Básico | Tipos, control de flujo, métodos, arreglos |
| 02 | [POO](docs/02-poo.md) | 🟢 Básico | Clases, herencia, interfaces, polimorfismo |
| 03 | [Collections](docs/03-collections.md) | 🟡 Intermedio | List, Set, Map, Queue, comparadores |
| 04 | [Excepciones](docs/04-excepciones.md) | 🟡 Intermedio | Checked, unchecked, custom exceptions |
| 05 | [Java 8](docs/05-java8.md) | 🟡 Intermedio | Lambdas, Streams, Optional, funciones |
| 06 | [Java 17](docs/06-java17.md) | 🟠 Avanzado | Records, switch, text blocks, sealed classes |
| 07 | [Concurrencia](docs/07-concurrencia.md) | 🔴 Avanzado | Threads, locks, ExecutorService, CompletableFuture |
| 08 | [I/O y Archivos](docs/08-io.md) | 🟡 Intermedio | NIO.2, Files, Paths, serialización |
| 09 | [Algoritmos](docs/09-algoritmos.md) | 🟠 Avanzado | Búsqueda, ordenamiento, estructuras de datos |
| 10 | [Mini Proyectos](docs/10-miniproyectos.md) | 🔴 Avanzado | Aplicaciones completas integradoras |

---

## 🚀 Inicio rápido

### Requisitos previos
- **Java 17** o superior → [Descargar JDK](https://adoptium.net/)
- **Maven 3.8+** → [Descargar Maven](https://maven.apache.org/download.cgi)
- **Git** → [Descargar Git](https://git-scm.com/)

### Clonar y ejecutar

```bash
git clone https://github.com/tu-usuario/java-interview-practice-roadmap.git
cd java-interview-practice-roadmap

# Compilar el proyecto
mvn compile

# Ejecutar todas las pruebas
mvn test

# Ejecutar pruebas de un módulo específico
mvn test -Dtest="FundamentosTest"
```

### Verificar instalación
```bash
java -version   # debe mostrar 17 o superior
mvn -version    # debe mostrar 3.8 o superior
```

---

## 📁 Estructura del proyecto

```
java-interview-practice-roadmap/
├── README.md                          # Este archivo
├── pom.xml                            # Configuración Maven + JUnit 5
├── .gitignore
│
├── docs/                              # Documentación por módulo
│   ├── 01-fundamentos.md
│   ├── 02-poo.md
│   └── ...
│
├── exercises/                         # Enunciados de ejercicios (sin código)
│   ├── 01-fundamentos-exercises.md
│   └── ...
│
└── src/
    ├── main/java/com/curso/java/
    │   ├── fundamentos/               # Módulo 01
    │   ├── poo/                       # Módulo 02
    │   ├── collections/               # Módulo 03
    │   ├── excepciones/               # Módulo 04
    │   ├── java8/                     # Módulo 05
    │   ├── java17/                    # Módulo 06
    │   ├── concurrencia/              # Módulo 07
    │   ├── io/                        # Módulo 08
    │   ├── algoritmos/                # Módulo 09
    │   └── miniproyectos/             # Módulo 10
    │
    └── test/java/com/curso/java/
        └── (misma estructura)
```

---

## 📋 Convención de ejercicios

Cada ejercicio sigue esta estructura:

```
EjercicioXX_NombreDescriptivo.java     # Implementación
EjercicioXXTest.java                   # Pruebas unitarias
```

Los archivos de ejercicio contienen:
- **Objetivo** — qué vas a aprender
- **Nivel** — Básico / Intermedio / Avanzado
- **Descripción** — el problema a resolver
- **Entrada/Salida esperada** — ejemplos concretos
- **Restricciones** — reglas del ejercicio
- **Pistas** — sugerencias sin spoilear la solución
- **Preguntas de entrevista** — preguntas relacionadas que podrían hacerte

---

## 🏷️ Niveles de dificultad

| Icono | Nivel | Descripción |
|-------|-------|-------------|
| 🟢 | Básico | Conceptos iniciales, ideal para comenzar |
| 🟡 | Intermedio | Requiere entender los fundamentos |
| 🟠 | Avanzado | Combinación de conceptos, lógica más compleja |
| 🔴 | Experto | Diseño de sistemas, optimización, patrones |

---

## 🤝 Cómo contribuir

1. Haz un fork del repositorio
2. Crea una rama: `git checkout -b feature/nuevo-ejercicio`
3. Agrega tu ejercicio con su prueba unitaria
4. Asegúrate de que `mvn test` pase sin errores
5. Abre un Pull Request

---

## 📚 Recursos complementarios

- [Documentación oficial Java 17](https://docs.oracle.com/en/java/javase/17/)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [Effective Java — Joshua Bloch](https://www.oreilly.com/library/view/effective-java/9780134686097/)
- [Baeldung Java Tutorials](https://www.baeldung.com/)

---

*Construido con ☕ y mucha práctica. ¡El mejor momento para aprender Java fue ayer, el segundo mejor momento es ahora!*
