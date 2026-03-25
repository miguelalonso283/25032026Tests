package Almacen;
//@author Miguel Alonso
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AlmacenTest {

    @Test
    void getCapacidadMaxima() {
        assertEquals(1000, Almacen.getCapacidadMaxima());
    }

    @Test
    void getStockActual() {
        Almacen a = new Almacen(50);
        assertEquals(50, a.getStockActual());
    }

    @Test
    void getTotalEntradas() {
        Almacen a = new Almacen();
        a.recibirMercancia(100);
        assertEquals(100, a.getTotalEntradas());
    }

    @Test
    void getTotalSalidas() {
        Almacen a = new Almacen(200);
        a.enviarMercancia(50);
        assertEquals(50, a.getTotalSalidas());
    }

    @Test
    void recibirMercancia() {
        Almacen a = new Almacen(100);

        boolean resultado = a.recibirMercancia(200);

        assertTrue(resultado);
        assertEquals(300, a.getStockActual());
        assertEquals(200, a.getTotalEntradas());
    }

    @Test
    void recibirMercanciaExcedeCapacidad() {
        Almacen a = new Almacen(900);

        boolean resultado = a.recibirMercancia(200);

        assertFalse(resultado);
        assertEquals(900, a.getStockActual());
    }

    @Test
    void enviarMercancia() {
        Almacen a = new Almacen(200);

        boolean resultado = a.enviarMercancia(50);

        assertTrue(resultado);
        assertEquals(150, a.getStockActual());
        assertEquals(50, a.getTotalSalidas());
    }

    @Test
    void enviarMercanciaSinStock() {
        Almacen a = new Almacen(30);

        boolean resultado = a.enviarMercancia(50);

        assertFalse(resultado);
        assertEquals(30, a.getStockActual());
    }

    @Test
    void transferirProductos() {
        Almacen origen = new Almacen(200);
        Almacen destino = new Almacen(100);

        boolean resultado = origen.transferirProductos(50, destino);

        assertTrue(resultado);
        assertEquals(150, origen.getStockActual());
        assertEquals(150, destino.getStockActual());
        assertEquals(50, origen.getTotalSalidas());
        assertEquals(50, destino.getTotalEntradas());
    }

    @Test
    void transferirProductosSinStock() {
        Almacen origen = new Almacen(20);
        Almacen destino = new Almacen(100);

        boolean resultado = origen.transferirProductos(50, destino);

        assertFalse(resultado);
    }

    @Test
    void calcularPorcentajeOcupacion() {
        Almacen a = new Almacen(500);

        double porcentaje = a.calcularPorcentajeOcupacion();

        assertEquals(50.0, porcentaje);
    }

    @Test
    void reiniciarEstadisticas() {
        Almacen a = new Almacen(100);

        a.recibirMercancia(50);
        a.enviarMercancia(30);

        a.reiniciarEstadisticas();

        assertEquals(0, a.getTotalEntradas());
        assertEquals(0, a.getTotalSalidas());
        assertEquals(120, a.getStockActual()); // el stock NO cambia
    }

    @Test
    void consultarEstado() {
        Almacen a = new Almacen(100);

        String estado = a.consultarEstado();

        assertTrue(estado.contains("Stock actual: 100"));
        assertTrue(estado.contains("Entradas totales: 0"));
        assertTrue(estado.contains("Salidas totales: 0"));
        assertTrue(estado.contains("Ocupación"));
    }
}