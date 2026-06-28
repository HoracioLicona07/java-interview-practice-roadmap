package com.curso.java.poo;

// ─────────────────────────────────────────────
// Círculo
// ─────────────────────────────────────────────
class Circulo extends Figura {

    private final double radio;

    public Circulo(double radio) {
        super("Círculo");
        if (radio <= 0) throw new IllegalArgumentException("El radio debe ser positivo");
        this.radio = radio;
    }

    @Override
    public double area() {
        return Math.PI * radio * radio;
    }

    @Override
    public double perimetro() {
        return 2 * Math.PI * radio;
    }

    public double getRadio() { return radio; }
}

// ─────────────────────────────────────────────
// Rectángulo
// ─────────────────────────────────────────────
class Rectangulo extends Figura {

    private final double ancho;
    private final double alto;

    public Rectangulo(double ancho, double alto) {
        super("Rectángulo");
        if (ancho <= 0 || alto <= 0) throw new IllegalArgumentException("Dimensiones deben ser positivas");
        this.ancho = ancho;
        this.alto = alto;
    }

    @Override
    public double area() {
        return ancho * alto;
    }

    @Override
    public double perimetro() {
        return 2 * (ancho + alto);
    }

    public double getAncho() { return ancho; }
    public double getAlto()  { return alto; }
}

// ─────────────────────────────────────────────
// Triángulo (tres lados, fórmula de Herón para el área)
// ─────────────────────────────────────────────
class Triangulo extends Figura {

    private final double a, b, c;

    public Triangulo(double a, double b, double c) {
        super("Triángulo");
        if (a <= 0 || b <= 0 || c <= 0) throw new IllegalArgumentException("Los lados deben ser positivos");
        if (a + b <= c || a + c <= b || b + c <= a)
            throw new IllegalArgumentException("Los lados no forman un triángulo válido");
        this.a = a; this.b = b; this.c = c;
    }

    @Override
    public double perimetro() {
        return a + b + c;
    }

    // Fórmula de Herón
    @Override
    public double area() {
        double s = perimetro() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
}
