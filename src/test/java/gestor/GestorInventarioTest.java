package gestor;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GestorInventarioTest {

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

    @Test
    public void hayStockSuficiente_ConStockExacto_RetornaTrue() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act
        boolean resultado = gestor.hayStockSuficiente(50, 50);
        // Assert
        assertTrue(resultado);
    }

    @Test
    public void hayStockSuficiente_ConStockMenor_RetornaFalse() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act
        boolean resultado = gestor.hayStockSuficiente(30, 50);
        // Assert
        assertFalse(resultado);
    }

    @Test
    public void hayStockSuficiente_ConCantidadSolicitadaCero_RetornaFalse() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act
        boolean resultado = gestor.hayStockSuficiente(50, 0);
        // Assert
        assertFalse(resultado);
    }

    @Test
    public void generarCodigoLote_ConCategoriaNula_RetornaNull() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act
        String resultado = gestor.generarCodigoLote(null, 123);
        // Assert
        assertNull(resultado);
    }

    @Test
    public void generarCodigoLote_ConCategoriaVacia_RetornaNull() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act
        String resultado = gestor.generarCodigoLote("   ", 456);
        // Assert
        assertNull(resultado);
    }

    @Test
    public void generarCodigoLote_ConNumeroCero_LanzaExcepcion() {
        // Arrange
        GestorInventario gestor = new GestorInventario();
        // Act y Assert
        assertThrows(IllegalArgumentException.class, () -> {
            gestor.generarCodigoLote("ELEC", 0);
        });
    }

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