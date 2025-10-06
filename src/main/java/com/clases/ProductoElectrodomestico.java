package com.clases;

public class ProductoElectrodomestico {
    private String nombre;
    private double precio;
    private int cantidad_disponible;

    public ProductoElectrodomestico(String nombre, double precio, int cantidad_disponible){
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad_disponible = cantidad_disponible;
    }

    public void mostrarInformacion(){
        System.out.println("----------------------------------------------------");
        System.out.println("Informacion Producto");
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Precio: " + this.precio);
        System.out.println("Cantidad Disponible: " + this.cantidad_disponible);
        
    }

    public ProductoElectrodomestico(String nombre, double precio){
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad_disponible = 0;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public double getPrecio(){
        return precio;
    }

    public void setPrecio(double precio){
        this.precio = precio;
    }

    public int getCantidad_Disponible(){
        return cantidad_disponible;
    }

    public void setCantidad_Disponible(int cantidad_disponible){
        this.cantidad_disponible = cantidad_disponible;
    }
}