package com.quindioFresh.model;

import java.time.LocalDate;
import java.util.Map;

public class Pedido {
    private final String ID_PEDIDO, DIRECCION_ENVIO, NOTAS_ENTREGA, CODIGO_DESCUENTO;
    private final LocalDate FECHA_CREACION_PEDIDO;
    private final Cliente CLIENTE;
    private final Map<Producto, Integer> PRODUCTOS;

    public Pedido(String idPedido, LocalDate fechaCreacion, Cliente cliente, Map<Producto, Integer> productos, String direccionEnvio, String notasEntrega, String codigoDescuento) {
        this.ID_PEDIDO = idPedido;
        this.FECHA_CREACION_PEDIDO = fechaCreacion;
        this.CLIENTE = cliente;
        this.PRODUCTOS = productos;
        this.NOTAS_ENTREGA = notasEntrega;
        this.CODIGO_DESCUENTO = codigoDescuento;
        this.DIRECCION_ENVIO = direccionEnvio;
    }

    public String getIdPedido() {
        return ID_PEDIDO;
    }

    public Cliente getCliente() {
        return CLIENTE;
    }

    public Map<Producto, Integer> getProductos() {
        return  PRODUCTOS;
    }

    @Override
    public String toString() {
        return "Pedido #" + ID_PEDIDO + " para " + CLIENTE.getNombreCliente() + " con " + PRODUCTOS.size() + " productos.";
    }


}
