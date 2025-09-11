package com.quindioFresh.singleton;

import com.quindioFresh.model.Producto;

import java.util.HashMap;
import java.util.Map;

public class CatalogoProductos {
    private static CatalogoProductos instancia; //Instancia de la clase
    private final Map<String, Producto> productos;

    //Constructor privado como requisito para implementación de Singleton
    private CatalogoProductos(){
        productos= new HashMap<>();
    }

    //El metodo getInstancia es el único punto de acceso al catalogo. Si no ha sido creado, lo hace a través del llamado al constructor.
    public static CatalogoProductos getInstancia(){
        if(instancia==null){
            instancia= new CatalogoProductos();
        }
        return instancia;
    }

    public void agregarProdcuto(Producto producto){
        productos.put(producto.getSku(), producto);
    }

    public Producto obtenerProducto(String sku){
        return productos.get(sku);
    }

    public Map<String, Producto> listarProductos() {
        return productos;
    }
}
