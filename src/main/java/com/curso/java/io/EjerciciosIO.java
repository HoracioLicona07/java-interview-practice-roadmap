package com.curso.java.io;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.*;
import java.util.stream.*;

/**
 * ============================================================
 * MÓDULO 08 — ARCHIVOS E I/O
 * ============================================================
 * Temas: NIO.2 (java.nio.file), Files, Paths, try-with-resources,
 *        BufferedReader/Writer, serialización, FileWatcher.
 *
 * Preguntas de entrevista frecuentes:
 *  - ¿Diferencia entre File (legacy) y Path/Files (NIO.2)?
 *  - ¿Por qué usar try-with-resources con streams de I/O?
 *  - ¿Cuándo usar BufferedReader vs Files.readAllLines?
 *  - ¿Qué es serialización? ¿Cuándo es un riesgo de seguridad?
 *  - ¿Cómo leerías un archivo de 10 GB sin quedarte sin memoria?
 * ============================================================
 */
public class EjerciciosIO {

    // =====================================================================
    // Ejercicio 01 — Leer y escribir archivos de texto (NIO.2)
    // Nivel: Básico
    // Objetivo: Operaciones fundamentales con Files y Paths.
    // =====================================================================

    /**
     * Escribe líneas en un archivo de texto con UTF-8.
     * StandardOpenOption.CREATE_NEW → falla si ya existe.
     * StandardOpenOption.CREATE    → crea o sobreescribe.
     */
    public static void escribirArchivo(Path ruta, List<String> lineas) throws IOException {
        Files.write(ruta, lineas, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }

    /**
     * Lee todas las líneas de un archivo.
     * OK para archivos pequeños. Para archivos grandes → usar lines().
     */
    public static List<String> leerLineas(Path ruta) throws IOException {
        return Files.readAllLines(ruta, StandardCharsets.UTF_8);
    }

    /**
     * Lee un archivo de texto completo como String.
     */
    public static String leerContenido(Path ruta) throws IOException {
        return Files.readString(ruta, StandardCharsets.UTF_8);
    }

    /**
     * Agrega contenido al final de un archivo existente (append).
     */
    public static void agregarContenido(Path ruta, String texto) throws IOException {
        Files.writeString(ruta, texto, StandardCharsets.UTF_8,
                StandardOpenOption.APPEND, StandardOpenOption.CREATE);
    }

    // =====================================================================
    // Ejercicio 02 — Procesamiento de archivos grandes con Stream
    // Nivel: Intermedio
    // Objetivo: Procesar línea a línea sin cargar todo en memoria.
    // =====================================================================

    /**
     * Cuenta líneas que contienen la palabra dada.
     * Files.lines() → Stream<String> perezoso (lazy), no carga todo en RAM.
     * IMPORTANTE: cerrar el stream con try-with-resources.
     */
    public static long contarLineasConPalabra(Path ruta, String palabra) throws IOException {
        try (Stream<String> lineas = Files.lines(ruta, StandardCharsets.UTF_8)) {
            return lineas.filter(l -> l.contains(palabra)).count();
        }
    }

    /**
     * Encuentra las N líneas más largas de un archivo.
     */
    public static List<String> nLineasMasLargas(Path ruta, int n) throws IOException {
        try (Stream<String> lineas = Files.lines(ruta, StandardCharsets.UTF_8)) {
            return lineas
                    .sorted(Comparator.comparingInt(String::length).reversed())
                    .limit(n)
                    .collect(Collectors.toList());
        }
    }

    /**
     * Transforma un archivo: convierte cada línea a mayúsculas.
     * Procesa línea a línea para eficiencia en memoria.
     */
    public static void transformarAMayusculas(Path origen, Path destino) throws IOException {
        try (Stream<String> lineas = Files.lines(origen, StandardCharsets.UTF_8);
             BufferedWriter writer = Files.newBufferedWriter(destino, StandardCharsets.UTF_8)) {
            for (String linea : (Iterable<String>) lineas::iterator) {
                writer.write(linea.toUpperCase());
                writer.newLine();
            }
        }
    }

    // =====================================================================
    // Ejercicio 03 — Operaciones sobre directorios
    // Nivel: Intermedio
    // Objetivo: Navegar y manipular estructuras de directorios.
    // =====================================================================

    /**
     * Lista todos los archivos .java en un directorio (recursivo).
     * Files.walk() → Stream con toda la jerarquía.
     */
    public static List<Path> buscarArchivosJava(Path directorio) throws IOException {
        try (Stream<Path> walk = Files.walk(directorio)) {
            return walk
                    .filter(Files::isRegularFile)
                    .filter(p -> p.toString().endsWith(".java"))
                    .collect(Collectors.toList());
        }
    }

    /**
     * Calcula el tamaño total (bytes) de todos los archivos en un directorio.
     */
    public static long tamaňoTotalDirectorio(Path directorio) throws IOException {
        try (Stream<Path> walk = Files.walk(directorio)) {
            return walk
                    .filter(Files::isRegularFile)
                    .mapToLong(p -> {
                        try { return Files.size(p); }
                        catch (IOException e) { return 0L; }
                    })
                    .sum();
        }
    }

    /**
     * Copia un directorio completo de forma recursiva.
     */
    public static void copiarDirectorio(Path origen, Path destino) throws IOException {
        Files.walkFileTree(origen, new SimpleFileVisitor<>() {
            @Override
            public FileVisitResult preVisitDirectory(Path dir,
                    BasicFileAttributes attrs) throws IOException {
                Path target = destino.resolve(origen.relativize(dir));
                Files.createDirectories(target);
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult visitFile(Path archivo,
                    BasicFileAttributes attrs) throws IOException {
                Path target = destino.resolve(origen.relativize(archivo));
                Files.copy(archivo, target, StandardCopyOption.REPLACE_EXISTING);
                return FileVisitResult.CONTINUE;
            }
        });
    }

    /**
     * Elimina un directorio recursivamente (¡con cuidado!).
     */
    public static void eliminarDirectorio(Path directorio) throws IOException {
        if (!Files.exists(directorio)) return;
        Files.walkFileTree(directorio, new SimpleFileVisitor<>() {
            @Override
            public FileVisitResult visitFile(Path archivo,
                    BasicFileAttributes attrs) throws IOException {
                Files.delete(archivo);
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult postVisitDirectory(Path dir,
                    IOException exc) throws IOException {
                Files.delete(dir);
                return FileVisitResult.CONTINUE;
            }
        });
    }

    // =====================================================================
    // Ejercicio 04 — BufferedReader/Writer: I/O con buffer
    // Nivel: Intermedio
    // Objetivo: Leer/escribir con mayor rendimiento que byte a byte.
    // =====================================================================

    /**
     * Parsea un CSV simple y retorna una lista de mapas columna→valor.
     * Ejemplo CSV:
     *   nombre,edad,ciudad
     *   Ana,25,CDMX
     *   Luis,30,GDL
     */
    public static List<Map<String, String>> parsearCSV(Path ruta) throws IOException {
        List<Map<String, String>> resultado = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(ruta, StandardCharsets.UTF_8)) {
            String cabecera = reader.readLine();
            if (cabecera == null) return resultado;
            String[] columnas = cabecera.split(",");

            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] valores = linea.split(",");
                Map<String, String> fila = new LinkedHashMap<>();
                for (int i = 0; i < columnas.length; i++) {
                    fila.put(columnas[i].trim(),
                             i < valores.length ? valores[i].trim() : "");
                }
                resultado.add(fila);
            }
        }
        return resultado;
    }

    /**
     * Escribe una lista de mapas como CSV.
     */
    public static void escribirCSV(Path ruta, List<Map<String, String>> filas,
                                    List<String> columnas) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(ruta, StandardCharsets.UTF_8)) {
            writer.write(String.join(",", columnas));
            writer.newLine();
            for (Map<String, String> fila : filas) {
                String linea = columnas.stream()
                        .map(c -> fila.getOrDefault(c, ""))
                        .collect(Collectors.joining(","));
                writer.write(linea);
                writer.newLine();
            }
        }
    }

    // =====================================================================
    // Ejercicio 05 — Serialización de objetos
    // Nivel: Intermedio
    // Objetivo: Persistir objetos Java en formato binario.
    // =====================================================================

    /** DTO serializable para persistencia. */
    public static class Configuracion implements Serializable {
        // serialVersionUID: versión del contrato de serialización
        // Si cambias la clase sin actualizarlo → InvalidClassException al deserializar
        @Serial
        private static final long serialVersionUID = 1L;

        private final String host;
        private final int puerto;
        private final Map<String, String> propiedades;

        public Configuracion(String host, int puerto, Map<String, String> propiedades) {
            this.host = host;
            this.puerto = puerto;
            this.propiedades = Collections.unmodifiableMap(new HashMap<>(propiedades));
        }

        public String getHost()    { return host; }
        public int getPuerto()     { return puerto; }
        public Map<String, String> getPropiedades() { return propiedades; }

        @Override
        public String toString() {
            return "Configuracion{host='" + host + "', puerto=" + puerto + "}";
        }
    }

    /** Serializa un objeto en un archivo binario. */
    public static void serializar(Object obj, Path ruta) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(ruta)))) {
            oos.writeObject(obj);
        }
    }

    /** Deserializa un objeto desde un archivo binario. */
    @SuppressWarnings("unchecked")
    public static <T> T deserializar(Path ruta) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(Files.newInputStream(ruta)))) {
            return (T) ois.readObject();
        }
    }

    // =====================================================================
    // Ejercicio 06 — Archivos temporales y propiedades del sistema
    // Nivel: Básico-Intermedio
    // Objetivo: Uso de archivos temporales para procesamiento intermedio.
    // =====================================================================

    /**
     * Crea un archivo temporal, escribe datos, los lee y lo elimina.
     * Útil para pruebas y procesamiento intermedio.
     */
    public static String procesarConArchivoTemporal(String contenido) throws IOException {
        Path temporal = Files.createTempFile("ejercicio-io-", ".txt");
        try {
            Files.writeString(temporal, contenido, StandardCharsets.UTF_8);
            String leido = Files.readString(temporal, StandardCharsets.UTF_8);
            return leido.toUpperCase();
        } finally {
            Files.deleteIfExists(temporal); // siempre limpiar
        }
    }

    // =====================================================================
    // Ejercicio 07 — Contar palabras en un archivo (WordCount)
    // Nivel: Intermedio
    // Objetivo: Combinar I/O con Streams para análisis de texto.
    // =====================================================================

    /**
     * Cuenta la frecuencia de cada palabra en un archivo.
     * Caso de entrevista clásico: "implementa wc -w".
     */
    public static Map<String, Long> contarPalabras(Path ruta) throws IOException {
        try (Stream<String> lineas = Files.lines(ruta, StandardCharsets.UTF_8)) {
            return lineas
                    .flatMap(linea -> Arrays.stream(linea.split("\\W+")))
                    .map(String::toLowerCase)
                    .filter(p -> !p.isEmpty())
                    .collect(Collectors.groupingBy(p -> p, Collectors.counting()));
        }
    }

    /**
     * Retorna las N palabras más frecuentes.
     */
    public static List<Map.Entry<String, Long>> topPalabras(Path ruta, int n)
            throws IOException {
        Map<String, Long> frecuencias = contarPalabras(ruta);
        return frecuencias.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    // =====================================================================
    // Ejercicio 08 — Copiar archivo con progreso
    // Nivel: Intermedio
    // Objetivo: Mostrar avance de operaciones largas de I/O.
    // =====================================================================

    @FunctionalInterface
    public interface ProgresoCallback {
        void actualizar(long bytesCopiados, long totalBytes);
    }

    /**
     * Copia un archivo reportando progreso.
     * Muestra cómo leer bloques y reportar avance.
     */
    public static void copiarConProgreso(Path origen, Path destino,
                                          ProgresoCallback callback) throws IOException {
        long totalBytes = Files.size(origen);
        long copiados   = 0L;
        byte[] buffer   = new byte[8192]; // 8 KB buffer

        try (InputStream in  = new BufferedInputStream(Files.newInputStream(origen));
             OutputStream out = new BufferedOutputStream(Files.newOutputStream(destino))) {
            int leidos;
            while ((leidos = in.read(buffer)) != -1) {
                out.write(buffer, 0, leidos);
                copiados += leidos;
                callback.actualizar(copiados, totalBytes);
            }
        }
    }

    // =====================================================================
    // Ejercicio 09 — Metadata de archivos con BasicFileAttributes
    // Nivel: Básico
    // Objetivo: Leer atributos de archivos (tamaño, fechas, tipo).
    // =====================================================================

    public record InfoArchivo(
            Path ruta,
            long tamañoBytes,
            boolean esDirectorio,
            boolean esRegular,
            String ultimaModificacion
    ) {}

    public static InfoArchivo obtenerInfo(Path ruta) throws IOException {
        BasicFileAttributes attrs = Files.readAttributes(ruta, BasicFileAttributes.class);
        return new InfoArchivo(
                ruta,
                attrs.size(),
                attrs.isDirectory(),
                attrs.isRegularFile(),
                attrs.lastModifiedTime().toString()
        );
    }

    // =====================================================================
    // Ejercicio 10 — Renombrar archivos en lote
    // Nivel: Intermedio
    // Objetivo: Operaciones masivas sobre archivos.
    // =====================================================================

    /**
     * Renombra todos los archivos con extensión 'ext' en un directorio,
     * añadiendo un prefijo al nombre.
     * Retorna la lista de paths renombrados.
     */
    public static List<Path> renombrarEnLote(Path directorio,
                                              String extension,
                                              String prefijo) throws IOException {
        List<Path> renombrados = new ArrayList<>();
        try (DirectoryStream<Path> stream =
                     Files.newDirectoryStream(directorio, "*." + extension)) {
            for (Path archivo : stream) {
                String nuevoNombre = prefijo + archivo.getFileName().toString();
                Path destino = archivo.getParent().resolve(nuevoNombre);
                Files.move(archivo, destino, StandardCopyOption.REPLACE_EXISTING);
                renombrados.add(destino);
            }
        }
        return renombrados;
    }
}
