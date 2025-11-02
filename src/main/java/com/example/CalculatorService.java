package com.example;

/**
 * Servicio que utiliza Calculator para realizar operaciones complejas.
 */
public class CalculatorService {
    
    private Calculator calculator;
    
    public CalculatorService(Calculator calculator) {
        this.calculator = calculator;
    }
    
    /**
     * Calcula el área de un círculo usando π * r²
     * @param radius el radio del círculo
     * @return el área del círculo
     */
    public double calculateCircleArea(double radius) {
        // Usamos la calculadora para hacer las operaciones
        double radiusSquared = calculator.power(radius, 2);
        return calculator.multiply((int)(Math.PI * 100), (int)radiusSquared) / 100.0;
    }
    
    /**
     * Calcula la hipotenusa de un triángulo usando teorema de Pitágoras
     * @param a cateto a
     * @param b cateto b
     * @return la hipotenusa
     */
    public double calculateHypotenuse(double a, double b) {
        double aSquared = calculator.power(a, 2);
        double bSquared = calculator.power(b, 2);
        double sum = calculator.add((int)aSquared, (int)bSquared);
        return calculator.sqrt(sum);
    }
    
    /**
     * Calcula un descuento porcentual
     * @param price precio original
     * @param discountPercent porcentaje de descuento
     * @return precio con descuento aplicado
     */
    public double applyDiscount(double price, double discountPercent) {
        double discountAmount = calculator.multiply((int)price, (int)discountPercent) / 100.0;
        return calculator.subtract((int)price, (int)discountAmount);
    }
}