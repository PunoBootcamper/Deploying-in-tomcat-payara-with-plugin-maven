package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Clase de pruebas unitarias para Calculator.
 */
@ExtendWith(MockitoExtension.class)
public class CalculatorTest {
    
    private Calculator calculator;

    @BeforeEach
    public void setUp() {
        calculator = new Calculator();
    }
    
    @Test
    public void testAdd() {
        assertEquals(5, calculator.add(2, 3));
        assertEquals(0, calculator.add(-1, 1));
        assertEquals(-5, calculator.add(-2, -3));
    }
    
    @Test
    public void testSubtract() {
        assertEquals(1, calculator.subtract(3, 2));
        assertEquals(-2, calculator.subtract(-1, 1));
        assertEquals(1, calculator.subtract(-2, -3));
    }
    
    @Test
    public void testMultiply() {
        assertEquals(6, calculator.multiply(2, 3));
        assertEquals(0, calculator.multiply(0, 5));
        assertEquals(-6, calculator.multiply(-2, 3));
        assertEquals(6, calculator.multiply(-2, -3));
    }
    
    @Test
    public void testDivide() {
        assertEquals(2.0, calculator.divide(6, 3), 0.001);
        assertEquals(1.5, calculator.divide(3, 2), 0.001);
        assertEquals(-2.0, calculator.divide(-6, 3), 0.001);
    }
    @Disabled("Test deshabilitado temporalmente")
    @Test
    public void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(5, 0);
        });
    }
    
    @Test @Timeout(value = 100, unit = TimeUnit.MILLISECONDS)
    public void testPower() {
        assertEquals(8.0, calculator.power(2, 3), 0.001);
        assertEquals(1.0, calculator.power(5, 0), 0.001);
        assertEquals(0.25, calculator.power(2, -2), 0.001);
    }
    
    @Test
    public void testSqrt() {
        assertEquals(3.0, calculator.sqrt(9), 0.001);
        assertEquals(0.0, calculator.sqrt(0), 0.001);
        assertEquals(2.0, calculator.sqrt(4), 0.001);
    }
    
    @Test
    public void testSqrtNegativeNumber() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.sqrt(-1);
        });
    }
    
    @Test
    public void testComplexOperations() {
        // Prueba combinada: (2 + 3) * 4 = 20
        int sum = calculator.add(2, 3);
        int result = calculator.multiply(sum, 4);
        assertEquals(20, result);
        
        // Prueba combinada: sqrt(16) / 2 = 2
        double sqrt = calculator.sqrt(16);
        double division = calculator.divide((int)sqrt, 2);
        assertEquals(2.0, division, 0.001);
    }
    
    // ========== EJEMPLOS CON MOCKITO ==========
    
    @Mock
    private Calculator mockCalculator;
    
    @Test
    public void testCalculatorServiceWithMock() {
        // Configuramos el comportamiento del mock
        when(mockCalculator.power(3.0, 2.0)).thenReturn(9.0);
        when(mockCalculator.multiply(314, 9)).thenReturn(2826);
        
        // Creamos el servicio con el mock
        CalculatorService service = new CalculatorService(mockCalculator);
        
        // Ejecutamos el método que queremos probar
        double area = service.calculateCircleArea(3.0);
        
        // Verificamos el resultado
        assertEquals(28.26, area, 0.001);
        
        // Verificamos que se llamaron los métodos esperados
        verify(mockCalculator, times(1)).power(3.0, 2.0);
        verify(mockCalculator, times(1)).multiply(314, 9);
    }
    
    @Test
    public void testHypotenuseCalculationWithMock() {
        // Configuramos el mock para el teorema de Pitágoras
        when(mockCalculator.power(3.0, 2.0)).thenReturn(9.0);
        when(mockCalculator.power(4.0, 2.0)).thenReturn(16.0);
        when(mockCalculator.add(9, 16)).thenReturn(25);
        when(mockCalculator.sqrt(25.0)).thenReturn(5.0);
        
        CalculatorService service = new CalculatorService(mockCalculator);
        
        // Test del triángulo 3-4-5 (triángulo rectángulo clásico)
        double hypotenuse = service.calculateHypotenuse(3.0, 4.0);
        
        assertEquals(5.0, hypotenuse, 0.001);
        
        // Verificamos todas las llamadas
        verify(mockCalculator).power(3.0, 2.0);
        verify(mockCalculator).power(4.0, 2.0);
        verify(mockCalculator).add(9, 16);
        verify(mockCalculator).sqrt(25.0);
    }
    
    @Test
    public void testDiscountCalculationWithMock() {
        // Mock para cálculo de descuento del 20% en precio de 100
        when(mockCalculator.multiply(100, 20)).thenReturn(2000);
        when(mockCalculator.subtract(100, 20)).thenReturn(80);
        
        CalculatorService service = new CalculatorService(mockCalculator);
        
        double finalPrice = service.applyDiscount(100.0, 20.0);
        
        assertEquals(80.0, finalPrice, 0.001);
        
        verify(mockCalculator).multiply(100, 20);
        verify(mockCalculator).subtract(100, 20);
    }
}