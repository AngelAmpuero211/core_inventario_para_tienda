package com.clases;
import java.util.ArrayList;

public class TiendaElectronica {
    private final ArrayList<ProductoElectrodomestico> listaDeProductos;

    public TiendaElectronica(){
        this.listaDeProductos = new ArrayList<>();
    }

    public void agregarProducto(ProductoElectrodomestico producto) {
        this.listaDeProductos.add(producto);
    }
    public ProductoElectrodomestico BuscarProductoElectrodomestico (String nombre) {
        for (ProductoElectrodomestico p : listaDeProductos) {
            if (p.getNombre().equals(nombre)){
            return p;
            }
        }
        return null;
    }

    public void RealizarVenta(String nombre_producto, int cantidad_vendida) {
        ProductoElectrodomestico producto = BuscarProductoElectrodomestico(nombre_producto);

        if (producto == null) {
            System.out.println("Error: " + nombre_producto + " No registrado");
            return;
        }
        int disponible = producto.getCantidad_Disponible();

        if (disponible == 0) {
            System.out.println("Producto agotado: " + producto.getNombre());
        } else if (disponible >= cantidad_vendida) {
            producto.setCantidad_Disponible(disponible - cantidad_vendida);
            System.out.println("Venta exitosa: " + cantidad_vendida + " unidades de " + producto.getNombre());
        } else {
            System.out.println("Cantidad supera existencias, Stock disponible: " + disponible + " unidades de " + producto.getNombre());
        }
    }

    public void MostrarProductosDisponibles() {
        System.out.println("-------INVENTARIO TIEMPO REAL TIENDA-------");
        for (ProductoElectrodomestico producto : listaDeProductos) {
            producto.mostrarInformacion();
        }
    }
}
