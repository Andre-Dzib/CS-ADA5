package gestor;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

/**
 * Clase inventario
 * @author Gioser Andre Dzib Chan
 * @version 1.0
 */
public class GestorInventario {
    /**
     * Calcula precio final
     * Si es cliente frecuente se aplica descuento
     * @param precioBase precio base debe ser mayor a 0
     * @param porcentajeDescuento descuento porcentual debe ser mayor a 0 y menor a 100
     * @param esClienteFrecuente es o no cliente frecuente
     * @return Precio final con descuendo dependiendo del cliente
     */
    public double CalcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente){
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El porcentaje de descuento debe estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;
        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }

    /**
     * Verifica si hay stock suficiente
     * @param stockActual cantidad actual en stock
     * @param cantidadSolicitada cantidad que se solicita
     * @return si hay suficiente stock
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada){
        if(stockActual <0 || cantidadSolicitada <= 0){
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera código de lote
     * @param categoria nombre de la categoria
     * @param numero numero de lote mayor a 0
     * @return codigo de lote: CATEGORIA-numero
     */
    public String generarCodigoLote(String categoria, int numero){
        if (categoria == null || categoria.isBlank()) {
            return null;
        }
        if (numero <= 0) {
            throw new IllegalArgumentException("El número de lote debe ser mayor a cero");
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}