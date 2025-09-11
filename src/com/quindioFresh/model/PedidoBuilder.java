package com.quindioFresh.model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class PedidoBuilder {

    private final String ID_PEDIDO;
    private String DIRECCION_ENVIO, NOTAS_ENTREGA, CODIGO_DESCUENTO;
    private final LocalDate FECHA_CREACION_PEDIDO;
    private final Cliente CLIENTE;
    private final Map<Producto, Integer> PRODUCTOS = new HashMap<>();

    //Constructor solo con los parametros obligatorios
    public PedidoBuilder(String idPedido, Cliente cliente) {
        this.ID_PEDIDO = idPedido;
        this.FECHA_CREACION_PEDIDO = LocalDate.now();
        this.CLIENTE = cliente;
    }


    public PedidoBuilder agregarProducto(Producto producto, int cantidad) {
        PRODUCTOS.put(producto, cantidad);
        return this;
    }

    //Métodos with para agregar los parametros opcionales de ser necesario

    public PedidoBuilder withDireccion(String direccion) {
        this.DIRECCION_ENVIO = direccion;
        return this;
    }

    public PedidoBuilder withNotas(String notas) {
        this.NOTAS_ENTREGA = notas;
        return this;
    }

    public PedidoBuilder withDescuento(String codigo) {
        this.CODIGO_DESCUENTO = codigo;
        return this;
    }

    public Pedido build() {
        return new Pedido(ID_PEDIDO, FECHA_CREACION_PEDIDO, CLIENTE, PRODUCTOS, DIRECCION_ENVIO, NOTAS_ENTREGA, CODIGO_DESCUENTO);
    }

}
