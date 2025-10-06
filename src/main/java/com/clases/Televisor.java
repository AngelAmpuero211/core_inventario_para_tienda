package com.clases;

public class Televisor extends ProductoElectrodomestico {
    private int tamaño_pantalla;
    private String resolucion;

    public Televisor(String nombre, double precio, int cantidad_disponible, int tamaño_pantalla, String resolucion){
        super(nombre, precio, cantidad_disponible);
        this.tamaño_pantalla = tamaño_pantalla;
        this.resolucion = resolucion;
    }

    public int getTamañoPantalla(){
        return tamaño_pantalla;
    }

    public void setTamañoPantalla(int tamaño_pantalla){
        this.tamaño_pantalla = tamaño_pantalla;
    }

    public String getResolucion(){
        return resolucion;
    }

    public void setResolucion(String resolucion){
        this.resolucion = resolucion;
    }

    @Override
    public void mostrarInformacion(){
        System.out.println("----------------------------------------------------");
        System.out.println("Informacion Producto");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Precio: " + getPrecio());
        System.out.println("Cantidad Disponible: " + getCantidad_Disponible());
        System.out.println("Tamaño Pantalla: " + this.tamaño_pantalla + " Pulgadas");
        System.out.println("Resolucion" + this.resolucion);
    }
}
