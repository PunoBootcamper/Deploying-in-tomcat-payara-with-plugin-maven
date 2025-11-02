package com.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Clase que demuestra el uso de diferentes niveles de logging con Log4j2.
 */
public class LoggingExample {
    
    private static final Logger logger = LogManager.getLogger(LoggingExample.class);
    
    public static void main(String[] args) {
        LoggingExample example = new LoggingExample();
        example.demonstrateLoggingLevels();
        example.performCalculations();
    }
    
    /**
     * Demuestra todos los niveles de logging disponibles.
     * Como tenemos configurado WARN como nivel mínimo, solo veremos WARN, ERROR y FATAL.
     */
    public void demonstrateLoggingLevels() {
        logger.trace("Mensaje TRACE - NO se mostrará (nivel muy bajo)");
        logger.debug("Mensaje DEBUG - NO se mostrará (nivel bajo)");
        logger.info("Mensaje INFO - NO se mostrará (nivel medio)");
        logger.warn("Mensaje WARN - SÍ se mostrará ⚠️");
        logger.error("Mensaje ERROR - SÍ se mostrará ❌");
        logger.fatal("Mensaje FATAL - SÍ se mostrará 💀");
    }
    
    /**
     * Realiza cálculos que generan diferentes tipos de logs.
     */
    public void performCalculations() {
        Calculator calculator = new Calculator();
        
        logger.warn("=== Iniciando pruebas de calculadora ===");
        
        try {
            // Esta operación generará logs de WARNING debido a la raíz cuadrada negativa
            logger.warn("Intentando calcular raíz cuadrada de número negativo...");
            calculator.sqrt(-5);
        } catch (IllegalArgumentException e) {
            logger.error("Error capturado: {}", e.getMessage());
        }
        
        try {
            // Esta operación generará logs de ERROR debido a división por cero
            logger.warn("Intentando división por cero...");
            calculator.divide(10, 0);
        } catch (IllegalArgumentException e) {
            logger.error("Error capturado en división: {}", e.getMessage());
        }
        
        // Operaciones normales (solo veremos logs de nivel WARN o superior)
        logger.warn("Realizando operaciones válidas...");
        //int sum = calculator.add(5, 3);
        //double sqrt = calculator.sqrt(16);
        
        logger.warn("=== Pruebas completadas ===");
    }
    
    /**
     * Simula diferentes escenarios de error para demostrar logging.
     */
    public void simulateErrorScenarios() {
        logger.warn("Iniciando simulación de escenarios de error");
        
        // Simular situación de advertencia
        logger.warn("Situación sospechosa detectada: valor muy alto en entrada");
        
        // Simular error de sistema
        logger.error("Error de conexión a base de datos");
        
        // Simular error crítico
        logger.fatal("Sistema fuera de memoria, cerrando aplicación");
    }
}