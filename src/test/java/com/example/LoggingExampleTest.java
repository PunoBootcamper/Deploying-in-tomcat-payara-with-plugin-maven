package com.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test que demuestra el uso de logging en las pruebas.
 */
public class LoggingExampleTest {
    
    private static final Logger logger = LogManager.getLogger(LoggingExampleTest.class);
    private LoggingExample loggingExample;
    
    @BeforeEach
    public void setUp() {
        loggingExample = new LoggingExample();
        logger.warn("=== Iniciando test de logging ===");
    }
    
    @Test
    public void testLoggingLevels() {
        logger.warn("Ejecutando test de niveles de logging");
        
        // Este test simplemente ejecuta el método para ver los logs
        assertDoesNotThrow(() -> loggingExample.demonstrateLoggingLevels());
        
        logger.warn("Test de niveles completado exitosamente");
    }
    
    @Test
    public void testCalculationsWithLogging() {
        logger.warn("Ejecutando test de cálculos con logging");
        
        // Este test ejecuta cálculos que generan diferentes tipos de logs
        assertDoesNotThrow(() -> loggingExample.performCalculations());
        
        logger.warn("Test de cálculos completado");
    }
    
    @Test
    public void testErrorScenariosLogging() {
        logger.warn("Ejecutando test de escenarios de error");
        
        assertDoesNotThrow(() -> loggingExample.simulateErrorScenarios());
        
        logger.warn("Test de escenarios de error completado");
    }
    
    @Test
    public void testCalculatorWithDirectLogging() {
        Calculator calculator = new Calculator();
        
        logger.warn("=== Test directo de Calculator con logging ===");
        
        // Test normal que debe generar logs
        int result = calculator.add(10, 5);
        assertEquals(15, result);
        logger.warn("Suma completada: 10 + 5 = {}", result);
        
        // Test que genera WARNING
        assertThrows(IllegalArgumentException.class, () -> {
            logger.warn("Probando raíz cuadrada de número negativo...");
            calculator.sqrt(-10);
        });
        
        // Test que genera ERROR
        assertThrows(IllegalArgumentException.class, () -> {
            logger.warn("Probando división por cero...");
            calculator.divide(100, 0);
        });
        
        logger.warn("=== Test directo completado ===");
    }
}