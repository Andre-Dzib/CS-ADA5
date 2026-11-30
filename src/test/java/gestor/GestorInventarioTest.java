package gestor;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Encargado de probar la clase gestor
 * @author Gioser Andre Dzib Chan
 * @version 1.0
 */
public class GestorInventarioTest {

    /**
     * test: precio final - descuento 0
     * retorna precio base
     */
    @Test
    public void calcularPrecioFinal_ConDescuentoCero_RetornaPrecioBase() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        double precioBase = 200.0;
        // Act
        double resultado = gestor.CalcularPrecioFinal(precioBase, 0.0, false);
        // Assert
        assertEquals(200.0, resultado, 0.001);
    }

    /**
     * test: precio final - descuento total y cliente frecuente
     * Debe retornar 0
     */
    @Test
    public void calcularPrecioFinal_ConDescuentoTotalYClienteFrecuente_RetornaCero() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        double precioBase = 200.0;
        // Act
        double resultado = gestor.CalcularPrecioFinal(precioBase, 100.0, true);
        // Assert
        assertEquals(0.0, resultado, 0.001);
    }

    /**
     * test: precio final - descuento negativo
     * Debe dispara excepcion
     */
    @Test
    public void calcularPrecioFinal_ConDescuentoNegativo_LanzaExcepcion() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        double precioBase = 200.0;
        // Act y Assert
        assertThrows(IllegalArgumentException.class, () -> {
            gestor.CalcularPrecioFinal(precioBase, -10.0, false);
        });
    }

    /**
     * test: stock suficiente - con stock solicitado exacto al stock actual
     * debe devolver true
     */
    @Test
    public void hayStockSuficiente_ConStockExacto_RetornaTrue() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act
        boolean resultado = gestor.hayStockSuficiente(50, 50);
        // Assert
        assertTrue(resultado);
    }

    /**
     * test: stock suficiente - con stock actual menor al stock solicitado
     * debe retornar false
     */
    @Test
    public void hayStockSuficiente_ConStockMenor_RetornaFalse() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act
        boolean resultado = gestor.hayStockSuficiente(30, 50);
        // Assert
        assertFalse(resultado);
    }

    /**
     * test: stock suficiente - stock solicitado 0
     * debe retornar false
     */
    @Test
    public void hayStockSuficiente_ConCantidadSolicitadaCero_RetornaFalse() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act
        boolean resultado = gestor.hayStockSuficiente(50, 0);
        // Assert
        assertFalse(resultado);
    }

    /**
     * test: cogio por lote - categoria nula
     * debe retornar null
     */
    @Test
    public void generarCodigoLote_ConCategoriaNula_RetornaNull() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act
        String resultado = gestor.generarCodigoLote(null, 123);
        // Assert
        assertNull(resultado);
    }

    /**
     * test: codigo de lote - categoria vacia
     * debe retornar null
     */
    @Test
    public void generarCodigoLote_ConCategoriaVacia_RetornaNull() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act
        String resultado = gestor.generarCodigoLote("   ", 456);
        // Assert
        assertNull(resultado);
    }

    /**
     * test: codigo de lote - numero = 0
     * debe lanzar excepcion
     */
    @Test
    public void generarCodigoLote_ConNumeroCero_LanzaExcepcion() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act y Assert
        assertThrows(IllegalArgumentException.class, () -> {
            gestor.generarCodigoLote("ELEC", 0);
        });
    }

    /**
     * test: codigo de lote - numero negativo
     * debe lanzar exepcion
     */
    @Test
    public void generarCodigoLote_ConNumeroNegativo_LanzaExcepcion() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act y Assert
        assertThrows(IllegalArgumentException.class, () -> {
            gestor.generarCodigoLote("ELEC", -5);
        });
    }
}