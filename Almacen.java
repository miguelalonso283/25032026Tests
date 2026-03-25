package Almacen;
/*
@author Miguel Alonso Carretero
 */
// ---- PROGRAMAR EL RESTO DE LOS MÉTODOS ----

public class Almacen {
    
    // -------------------------------------
    // Atributos de Clase 
    // -------------------------------------
    
    private int stockActual;           // Productos disponibles actualmente
    private int totalEntradas;          // Total de productos que han entrado
    private int totalSalidas;           // Total de productos que han salido
    private static final int CAPACIDAD_MAXIMA = 1000; // Capacidad máxima del almacén
    
    // -------------------------------------
    //   METODOS:
    // -------------------------------------
    
    
    public static int getCapacidadMaxima() {
        return CAPACIDAD_MAXIMA;
    }
    
    // --METODOS DE INSTANCIA (OBJETOS) ----------------------------  
    
    // Constructores
    public Almacen(int stockInicial) {
        if (stockInicial >= 0 && stockInicial <= CAPACIDAD_MAXIMA) {
            this.stockActual = stockInicial;
        } else {
            this.stockActual = 0; // Valor por defecto si el stock inicial no es válido
        }
        this.totalEntradas = 0;
        this.totalSalidas = 0;
    }
    
    public Almacen() {
        this(0); // Llamo al primer constructor con stock inicial 0
    }
    
    // Getters
    public int getStockActual() {
        return stockActual;
    }
    
    public int getTotalEntradas() {
        return totalEntradas;
    }
    
    public int getTotalSalidas() {
        return totalSalidas;
    }
    
    // Resto de los MÉTODOS
    
    /**
     * Añade productos al almacén
     * @param cantidad Número de productos a añadir (debe ser positivo)
     * @return true si se pudo realizar la operación, false en caso contrario
     */
    public boolean recibirMercancia(int cantidad) {
        if (cantidad>0 && this.stockActual+cantidad<=CAPACIDAD_MAXIMA) {
            this.stockActual+=cantidad;
            this.totalEntradas += cantidad;
            return true;
        } else {
            return false;
        }
    }
    
    /**
     * Retira productos del almacén
     * @param cantidad Número de productos a retirar (debe ser positivo)
     * @return true si se pudo realizar la operación, false en caso contrario
     */
    public boolean enviarMercancia(int cantidad) {
        if (cantidad > 0 && cantidad <= this.stockActual) {
            this.stockActual -= cantidad;
            this.totalSalidas += cantidad;
            return true;
        }
        return false;
    }
    
    /**
     * Transfiere productos de este almacén a otro
     * @param cantidad Cantidad a transferir
     * @param destino Almacén destino
     * @return true si se pudo realizar la transferencia
     */
    public boolean transferirProductos(int cantidad, Almacen destino) {
        if (cantidad <= 0) return false;

        // Verificar stock en origen
        if (cantidad > this.stockActual) return false;

        // Verificar capacidad en destino
        if (destino.stockActual + cantidad > CAPACIDAD_MAXIMA) return false;

        // Realizar operación
        this.stockActual -= cantidad;
        this.totalSalidas += cantidad;

        destino.stockActual += cantidad;
        destino.totalEntradas += cantidad;

        return true;
    }
    
    /**
     * Calcula el porcentaje de ocupación del almacén
     * @return porcentaje de ocupación (0-100)
     */
    public double calcularPorcentajeOcupacion() {
        return (double) this.stockActual / CAPACIDAD_MAXIMA * 100;
    }
    
    /**
     * Reinicia las estadísticas del almacén (entradas y salidas)
     * pero mantiene el stock actual
     */
    public void reiniciarEstadisticas() {
        this.totalEntradas = 0;
        this.totalSalidas = 0;
    }
    
    /**
     * Consultar el estado del almacén
     * @return String con la información del almacén
     */
    public String consultarEstado() {
        return "Stock actual: " + stockActual + 
               " | Entradas totales: " + totalEntradas + 
               " | Salidas totales: " + totalSalidas +
               " | Ocupación: " + String.format("%.1f", calcularPorcentajeOcupacion()) + "%";
    }
}
