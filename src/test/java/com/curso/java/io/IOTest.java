package com.curso.java.io;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import static org.assertj.core.api.Assertions.*;

/**
 * Tests del Módulo 08 — Archivos e I/O.
 *
 * @TempDir crea un directorio temporal único por test y lo elimina al terminar.
 * Es la forma idiomática en JUnit 5 para tests de I/O.
 */
@DisplayName("Módulo 08 — Archivos e I/O")
class IOTest {

    // -------------------------------------------------------------------------
    // Ejercicio 01 — Leer y escribir archivos básico
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("01a - escribirArchivo: crea archivo con contenido correcto")
    void escribirArchivo_contenidoCorrecto(@TempDir Path tempDir) throws IOException {
        Path archivo = tempDir.resolve("test.txt");
        List<String> lineas = List.of("Hola mundo", "Java es genial", "I/O con NIO.2");

        EjerciciosIO.escribirArchivo(archivo, lineas);

        assertThat(Files.exists(archivo)).isTrue();
        assertThat(Files.readAllLines(archivo, StandardCharsets.UTF_8))
                .containsExactly("Hola mundo", "Java es genial", "I/O con NIO.2");
    }

    @Test
    @DisplayName("01b - leerLineas: recupera todas las líneas")
    void leerLineas_todasLasLineas(@TempDir Path tempDir) throws IOException {
        Path archivo = tempDir.resolve("lectura.txt");
        Files.write(archivo, List.of("A", "B", "C"), StandardCharsets.UTF_8);

        List<String> resultado = EjerciciosIO.leerLineas(archivo);
        assertThat(resultado).containsExactly("A", "B", "C");
    }

    @Test
    @DisplayName("01c - agregarContenido: append a archivo existente")
    void agregarContenido_append(@TempDir Path tempDir) throws IOException {
        Path archivo = tempDir.resolve("append.txt");
        Files.writeString(archivo, "línea1\n", StandardCharsets.UTF_8);

        EjerciciosIO.agregarContenido(archivo, "línea2\n");
        String contenido = Files.readString(archivo, StandardCharsets.UTF_8);

        assertThat(contenido).isEqualTo("línea1\nlínea2\n");
    }

    // -------------------------------------------------------------------------
    // Ejercicio 02 — Procesamiento de archivos grandes con Stream
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("02a - contarLineasConPalabra: cuenta correctamente")
    void contarLineasConPalabra(@TempDir Path tempDir) throws IOException {
        Path archivo = tempDir.resolve("texto.txt");
        Files.write(archivo, List.of(
                "Java es el lenguaje",
                "Python también es popular",
                "Java tiene generics",
                "Kotlin corre en JVM"
        ), StandardCharsets.UTF_8);

        assertThat(EjerciciosIO.contarLineasConPalabra(archivo, "Java")).isEqualTo(2);
        assertThat(EjerciciosIO.contarLineasConPalabra(archivo, "es")).isEqualTo(2);
        assertThat(EjerciciosIO.contarLineasConPalabra(archivo, "Rust")).isEqualTo(0);
    }

    @Test
    @DisplayName("02b - nLineasMasLargas: devuelve N líneas por longitud")
    void nLineasMasLargas(@TempDir Path tempDir) throws IOException {
        Path archivo = tempDir.resolve("lineas.txt");
        Files.write(archivo, List.of(
                "corta",
                "mediana línea aquí",
                "esta es la línea más larga del archivo de prueba",
                "otra línea"
        ), StandardCharsets.UTF_8);

        List<String> top2 = EjerciciosIO.nLineasMasLargas(archivo, 2);
        assertThat(top2.get(0)).isEqualTo("esta es la línea más larga del archivo de prueba");
        assertThat(top2).hasSize(2);
    }

    @Test
    @DisplayName("02c - transformarAMayusculas: archivo destino en mayúsculas")
    void transformarAMayusculas(@TempDir Path tempDir) throws IOException {
        Path origen  = tempDir.resolve("origen.txt");
        Path destino = tempDir.resolve("destino.txt");
        Files.write(origen, List.of("hola", "mundo"), StandardCharsets.UTF_8);

        EjerciciosIO.transformarAMayusculas(origen, destino);

        List<String> resultado = Files.readAllLines(destino, StandardCharsets.UTF_8);
        assertThat(resultado).containsExactly("HOLA", "MUNDO");
    }

    // -------------------------------------------------------------------------
    // Ejercicio 03 — Operaciones sobre directorios
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("03a - buscarArchivosJava: encuentra solo .java")
    void buscarArchivosJava(@TempDir Path tempDir) throws IOException {
        Files.createFile(tempDir.resolve("Main.java"));
        Files.createFile(tempDir.resolve("Utils.java"));
        Files.createFile(tempDir.resolve("README.md"));
        Files.createFile(tempDir.resolve("build.xml"));

        List<Path> javaFiles = EjerciciosIO.buscarArchivosJava(tempDir);
        assertThat(javaFiles).hasSize(2);
        assertThat(javaFiles).allMatch(p -> p.toString().endsWith(".java"));
    }

    @Test
    @DisplayName("03b - tamaňoTotalDirectorio: suma bytes de todos los archivos")
    void tamañoTotalDirectorio(@TempDir Path tempDir) throws IOException {
        Files.writeString(tempDir.resolve("a.txt"), "12345", StandardCharsets.UTF_8);       // 5 bytes
        Files.writeString(tempDir.resolve("b.txt"), "1234567890", StandardCharsets.UTF_8); // 10 bytes

        long total = EjerciciosIO.tamaňoTotalDirectorio(tempDir);
        assertThat(total).isEqualTo(15L);
    }

    @Test
    @DisplayName("03c - copiarDirectorio: replica estructura y contenido")
    void copiarDirectorio(@TempDir Path tempDir) throws IOException {
        Path origen  = tempDir.resolve("origen");
        Path destino = tempDir.resolve("destino");
        Files.createDirectories(origen);
        Files.writeString(origen.resolve("archivo.txt"), "contenido", StandardCharsets.UTF_8);

        EjerciciosIO.copiarDirectorio(origen, destino);

        assertThat(Files.exists(destino.resolve("archivo.txt"))).isTrue();
        assertThat(Files.readString(destino.resolve("archivo.txt"), StandardCharsets.UTF_8))
                .isEqualTo("contenido");
    }

    @Test
    @DisplayName("03d - eliminarDirectorio: borra todo recursivamente")
    void eliminarDirectorio(@TempDir Path tempDir) throws IOException {
        Path dir = tempDir.resolve("borrar");
        Files.createDirectories(dir);
        Files.createFile(dir.resolve("archivo.txt"));

        EjerciciosIO.eliminarDirectorio(dir);
        assertThat(Files.exists(dir)).isFalse();
    }

    // -------------------------------------------------------------------------
    // Ejercicio 04 — CSV con BufferedReader/Writer
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("04a - parsearCSV: lista de mapas con columnas correctas")
    void parsearCSV(@TempDir Path tempDir) throws IOException {
        Path csv = tempDir.resolve("datos.csv");
        Files.writeString(csv,
                "nombre,edad,ciudad\nAna,25,CDMX\nLuis,30,GDL\n",
                StandardCharsets.UTF_8);

        List<Map<String, String>> filas = EjerciciosIO.parsearCSV(csv);

        assertThat(filas).hasSize(2);
        assertThat(filas.get(0).get("nombre")).isEqualTo("Ana");
        assertThat(filas.get(0).get("ciudad")).isEqualTo("CDMX");
        assertThat(filas.get(1).get("edad")).isEqualTo("30");
    }

    @Test
    @DisplayName("04b - escribirCSV: genera archivo legible")
    void escribirCSV(@TempDir Path tempDir) throws IOException {
        Path csv = tempDir.resolve("salida.csv");
        List<Map<String, String>> filas = List.of(
                Map.of("nombre", "Pedro", "edad", "22"),
                Map.of("nombre", "María", "edad", "28")
        );
        List<String> columnas = List.of("nombre", "edad");

        EjerciciosIO.escribirCSV(csv, filas, columnas);

        List<String> lineas = Files.readAllLines(csv, StandardCharsets.UTF_8);
        assertThat(lineas.get(0)).isEqualTo("nombre,edad");
        assertThat(lineas.get(1)).isEqualTo("Pedro,22");
        assertThat(lineas.get(2)).isEqualTo("María,28");
    }

    // -------------------------------------------------------------------------
    // Ejercicio 05 — Serialización
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("05 - Serializar y deserializar Configuracion")
    void serializacion_roundtrip(@TempDir Path tempDir) throws Exception {
        Path archivo = tempDir.resolve("config.bin");
        var config = new EjerciciosIO.Configuracion("localhost", 8080,
                Map.of("timeout", "30", "retry", "3"));

        EjerciciosIO.serializar(config, archivo);
        var recuperado = (EjerciciosIO.Configuracion) EjerciciosIO.deserializar(archivo);

        assertThat(recuperado.getHost()).isEqualTo("localhost");
        assertThat(recuperado.getPuerto()).isEqualTo(8080);
        assertThat(recuperado.getPropiedades().get("timeout")).isEqualTo("30");
    }

    // -------------------------------------------------------------------------
    // Ejercicio 06 — Archivo temporal
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("06 - procesarConArchivoTemporal: retorna contenido en mayúsculas")
    void archivoTemporal() throws IOException {
        String resultado = EjerciciosIO.procesarConArchivoTemporal("hola java");
        assertThat(resultado).isEqualTo("HOLA JAVA");
    }

    // -------------------------------------------------------------------------
    // Ejercicio 07 — WordCount
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("07a - contarPalabras: frecuencia correcta")
    void contarPalabras(@TempDir Path tempDir) throws IOException {
        Path archivo = tempDir.resolve("texto.txt");
        Files.writeString(archivo, "java es java\npython es python\njava", StandardCharsets.UTF_8);

        Map<String, Long> frecuencias = EjerciciosIO.contarPalabras(archivo);

        assertThat(frecuencias.get("java")).isEqualTo(3L);
        assertThat(frecuencias.get("python")).isEqualTo(2L);
        assertThat(frecuencias.get("es")).isEqualTo(2L);
    }

    @Test
    @DisplayName("07b - topPalabras: orden descendente")
    void topPalabras(@TempDir Path tempDir) throws IOException {
        Path archivo = tempDir.resolve("texto.txt");
        Files.writeString(archivo,
                "a a a b b c", StandardCharsets.UTF_8);

        var top = EjerciciosIO.topPalabras(archivo, 2);
        assertThat(top.get(0).getKey()).isEqualTo("a");
        assertThat(top.get(0).getValue()).isEqualTo(3L);
        assertThat(top.get(1).getKey()).isEqualTo("b");
    }

    // -------------------------------------------------------------------------
    // Ejercicio 08 — Copiar con progreso
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("08 - copiarConProgreso: archivo idéntico + callback invocado")
    void copiarConProgreso(@TempDir Path tempDir) throws IOException {
        Path origen  = tempDir.resolve("origen.bin");
        Path destino = tempDir.resolve("destino.bin");
        byte[] datos = new byte[20_000]; // 20 KB
        new java.util.Random().nextBytes(datos);
        Files.write(origen, datos);

        List<Long> progresos = new ArrayList<>();
        EjerciciosIO.copiarConProgreso(origen, destino,
                (copiados, total) -> progresos.add(copiados));

        assertThat(Files.readAllBytes(destino)).isEqualTo(datos);
        assertThat(progresos).isNotEmpty();
        assertThat(progresos.get(progresos.size() - 1)).isEqualTo(20_000L);
    }

    // -------------------------------------------------------------------------
    // Ejercicio 09 — Metadata
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("09 - obtenerInfo: atributos correctos")
    void obtenerInfo(@TempDir Path tempDir) throws IOException {
        Path archivo = tempDir.resolve("meta.txt");
        Files.writeString(archivo, "12345", StandardCharsets.UTF_8);

        EjerciciosIO.InfoArchivo info = EjerciciosIO.obtenerInfo(archivo);

        assertThat(info.esRegular()).isTrue();
        assertThat(info.esDirectorio()).isFalse();
        assertThat(info.tamañoBytes()).isEqualTo(5L);
        assertThat(info.ultimaModificacion()).isNotBlank();
    }

    // -------------------------------------------------------------------------
    // Ejercicio 10 — Renombrar en lote
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("10 - renombrarEnLote: añade prefijo a archivos con extensión dada")
    void renombrarEnLote(@TempDir Path tempDir) throws IOException {
        Files.createFile(tempDir.resolve("reporte.csv"));
        Files.createFile(tempDir.resolve("datos.csv"));
        Files.createFile(tempDir.resolve("notas.txt")); // no debe renombrarse

        List<Path> renombrados = EjerciciosIO.renombrarEnLote(tempDir, "csv", "2024_");

        assertThat(renombrados).hasSize(2);
        assertThat(renombrados).allMatch(p -> p.getFileName().toString().startsWith("2024_"));
        assertThat(Files.exists(tempDir.resolve("2024_reporte.csv"))).isTrue();
        assertThat(Files.exists(tempDir.resolve("2024_datos.csv"))).isTrue();
        assertThat(Files.exists(tempDir.resolve("notas.txt"))).isTrue(); // sin cambios
    }
}
