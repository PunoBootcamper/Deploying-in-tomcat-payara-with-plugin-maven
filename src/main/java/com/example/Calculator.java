package com.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Clase Calculator que proporciona operaciones matemáticas básicas.
 */
public class Calculator {
    
    private static final Logger logger = LogManager.getLogger(Calculator.class);
    
    /**
     * Suma dos números enteros.
     * @param a primer número
     * @param b segundo número
     * @return la suma de a y b
     */
    public int add(int a, int b) {
        logger.debug("Realizando suma: {} + {}", a, b);
        int result = a + b;
        logger.info("Resultado de suma: {} + {} = {}", a, b, result);
        return result;
    }
    
    /**
     * Resta dos números enteros.
     * @param a primer número
     * @param b segundo número
     * @return la resta de a menos b
     */
    public int subtract(int a, int b) {
        return a - b;
    }
    
    /**
     * Multiplica dos números enteros.
     * @param a primer número
     * @param b segundo número
     * @return el producto de a y b
     */
    public int multiply(int a, int b) {
        return a * b;
    }
    
    /**
     * Divide dos números enteros.
     * @param a dividendo
     * @param b divisor
     * @return el cociente de a dividido por b
     * @throws IllegalArgumentException si b es cero
     */
    public double divide(int a, int b) {
        logger.debug("Intentando división: {} / {}", a, b);
        if (b == 0) {
            logger.error("Error: Intento de división por cero. Dividendo: {}, Divisor: {}", a, b);
            throw new IllegalArgumentException("No se puede dividir por cero");
        }
        double result = (double) a / b;
        logger.info("División exitosa: {} / {} = {}", a, b, result);
        return result;
    }
    
    /**
     * Calcula la potencia de un número.
     * @param base la base
     * @param exponent el exponente
     * @return base elevado a la potencia de exponent
     */
    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }
    
    /**
     * Calcula la raíz cuadrada de un número.
     * @param number el número
     * @return la raíz cuadrada del número
     * @throws IllegalArgumentException si el número es negativo
     */
    public double sqrt(double number) {
        logger.debug("Calculando raíz cuadrada de: {}", number);
        if (number < 0) {
            logger.warn("Advertencia: Intento de calcular raíz cuadrada de número negativo: {}", number);
            throw new IllegalArgumentException("No se puede calcular la raíz cuadrada de un número negativo");
        }
        double result = Math.sqrt(number);
        logger.info("Raíz cuadrada calculada: sqrt({}) = {}", number, result);
        return result;
    }
}