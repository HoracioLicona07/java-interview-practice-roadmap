package com.curso.java.fundamentos;

/**
 * Ejercicio 09 — Convertir Número Romano a Entero
 *
 * OBJETIVO: Practicar parsing de Strings con reglas de negocio concretas.
 * NIVEL: 🟡 Intermedio
 *
 * DESCRIPCIÓN:
 *   Los números romanos usan los símbolos: I(1), V(5), X(10), L(50),
 *   C(100), D(500), M(1000).
 *   Regla especial: si un símbolo menor aparece ANTES de uno mayor, se resta.
 *   Ej: IV=4, IX=9, XL=40, XC=90, CD=400, CM=900.
 *
 * ENTRADA:  "III"    → 3
 *           "IV"     → 4
 *           "MCMXCIV"→ 1994
 *           "LVIII"  → 58
 *
 * RESTRICCIONES:
 *   - Solo entradas válidas según el sistema romano estándar
 *   - Rango: 1 a 3999
 *
 * PISTAS:
 *   - Recorre el String de derecha a izquierda
 *   - Si el valor actual es menor que el máximo visto hasta ahora → resta, si no → suma
 *
 * PREGUNTAS DE ENTREVISTA:
 *   - ¿Cómo harías la conversión inversa (entero → romano)?
 *   - ¿Qué estructura de datos es más apropiada para el mapa de símbolos?
 *   - ¿Cómo validarías que el input es un número romano válido?
 */
public class Ejercicio09_NumerosRomanos {

    public int romanoAEntero(String romano) {
        if (romano == null || romano.isBlank()) throw new IllegalArgumentException("Input inválido");

        java.util.Map<Character, Integer> valores = java.util.Map.of(
            'I', 1, 'V', 5, 'X', 10, 'L', 50,
            'C', 100, 'D', 500, 'M', 1000
        );

        int resultado = 0;
        int maxDerecha = 0;

        // Recorremos de derecha a izquierda
        for (int i = romano.length() - 1; i >= 0; i--) {
            int valor = valores.get(romano.charAt(i));

            if (valor < maxDerecha) {
                resultado -= valor; // caso de resta: IV, IX, etc.
            } else {
                resultado += valor;
                maxDerecha = valor;
            }
        }

        return resultado;
    }

    // Bonus: entero a romano
    public String enteroARomano(int num) {
        int[] valores   = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] simbolos = {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < valores.length; i++) {
            while (num >= valores[i]) {
                sb.append(simbolos[i]);
                num -= valores[i];
            }
        }
        return sb.toString();
    }
}
