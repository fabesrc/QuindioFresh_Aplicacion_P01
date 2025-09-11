package com.quindioFresh.app;

import com.quindioFresh.model.Cliente;
import com.quindioFresh.model.Pedido;
import com.quindioFresh.model.PedidoBuilder;
import com.quindioFresh.model.Producto;
import com.quindioFresh.singleton.CatalogoProductos;

public class Main {

	public static void main(String[] args) {
        CatalogoProductos catalogo= CatalogoProductos.getInstancia(); //Se llama la instancia y si no existe la creará.

        catalogo.agregarProdcuto(new Producto("P001", "Manzana", 5000));
        catalogo.agregarProdcuto(new Producto("P002", "Lulo", 3000));

        Cliente cliente= new Cliente("Pedro Perez", "pedroperez@gmail.com", "5555555");


        Pedido pedido = new PedidoBuilder("PE001", cliente)
                //Se agregan los productos desde el catálogo por SKU usando el metodo obtener producto.
                .agregarProducto(catalogo.obtenerProducto("P001"), 2)
                .agregarProducto(catalogo.obtenerProducto("P002"), 3)
                // Se usan los métodos with para agregar parámetros opcionales
                .withDireccion("Calle falsa 123")
                .withNotas("Entregar en la mañana")
                .withDescuento("FRESH10")
                .build();

        System.out.println(pedido);


    }

}
