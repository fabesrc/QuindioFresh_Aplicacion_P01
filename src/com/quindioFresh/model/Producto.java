package com.quindioFresh.model;

public class Producto {
    private String sku, nombreProducto;
    private double precio;

    public  Producto(String sku, String nombreProdcuto, double precio) {
        this.sku = sku;
        this.nombreProducto = nombreProdcuto;
        this.precio = precio;
    }

    //Métodos GET
    public String getSku() {
        return sku;
    }

    public double getPrecio() {
        return precio;
    }

    public String getNombreProdcuto() {
        return nombreProducto;
    }

    //Métodos SET
    public void setPrecio(double precio){
        this.precio= precio;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public void setNombreProdcuto(String nombreProdcuto) {
        this.nombreProducto = nombreProdcuto;
    }

    @Override
    public String toString(){
        return nombreProducto + " - " + precio;
    }
}
