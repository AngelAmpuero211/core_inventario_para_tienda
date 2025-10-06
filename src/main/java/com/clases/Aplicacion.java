package com.clases;

public class Aplicacion {
    public static void main(String[] args) {
        TiendaElectronica T1 = new TiendaElectronica();
        
        ProductoElectrodomestico PE1 = new ProductoElectrodomestico("Lavadora", 800.00, 10);
        ProductoElectrodomestico PE2 = new ProductoElectrodomestico("Microondas", 60.00);
        Televisor Tv1 = new Televisor("Samsung", 500.00, 3, 30, "4K");
        ComputadoraPortatil CP1 = new ComputadoraPortatil("Dell XPS 13", 1200.00, 7, "Dell", 32, 12345);

        T1.agregarProducto(PE1);
        T1.agregarProducto(PE2);
        T1.agregarProducto(Tv1);
        T1.agregarProducto(CP1);

        System.out.println("-------SIMULACION DE VENTAS-------");

        T1.RealizarVenta("Samsung", 2);
        T1.RealizarVenta("Microondas", 1);
        T1.RealizarVenta("Lavadora", 100);
        T1.RealizarVenta("Del XPS 13", 10);

        T1.MostrarProductosDisponibles();
    }
}
