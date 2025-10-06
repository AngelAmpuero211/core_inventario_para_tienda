package com.clases;

public class ComputadoraPortatil extends ProductoElectrodomestico {
    private String marca;
    private int memoria_ram;
    private int numero_serie;

    public ComputadoraPortatil(String nombre, double precio, int cantidad_disponible, String marca, int memoria_ram, int numero_serie){
        super(nombre, precio, cantidad_disponible);
        this.marca = marca;
        this.memoria_ram = memoria_ram;
        this.numero_serie = numero_serie;
    }

    public String getMarca(){
        return marca;
    }

    public void setMarca(String marca){
        this.marca = marca;
    }

    public int getMemoriaRAM(){
        return memoria_ram;
    }

    public void setMemoriaRAM(int memoria_ram){
        this.memoria_ram = memoria_ram;
    }

    public int getNumeroSerie(){
        return numero_serie;
    }

    public void setNumeroSerie(int numero_serie){
        this.numero_serie = numero_serie;
    }

    @Override
    public void mostrarInformacion(){
        System.out.println("----------------------------------------------------");
        System.out.println("Informacion Producto");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Precio: " + getPrecio());
        System.out.println("Cantidad Disponible: " + getCantidad_Disponible());
        System.out.println("Marca: " + this.marca);
        System.out.println("MemoriaRAM: " + this.memoria_ram);
        System.out.println("NumeroSerie: " + this.numero_serie);
    }
}