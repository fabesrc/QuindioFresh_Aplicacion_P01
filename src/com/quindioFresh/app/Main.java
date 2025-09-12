package com.quindioFresh.app;

import com.quindioFresh.factory.envio.Envio;
import com.quindioFresh.factory.envio.EnvioExpressFactory;
import com.quindioFresh.factory.envio.EnvioFactory;
import com.quindioFresh.factory.envio.EnvioStandardFactory;
import com.quindioFresh.factory.notificacion.Emailfactory;
import com.quindioFresh.factory.notificacion.Notificacion;
import com.quindioFresh.factory.notificacion.NotificacionFactory;
import com.quindioFresh.factory.notificacion.SMSFactory;
import com.quindioFresh.factory.pago.*;
import com.quindioFresh.model.Cliente;
import com.quindioFresh.model.Pedido;
import com.quindioFresh.model.PedidoBuilder;
import com.quindioFresh.model.Producto;
import com.quindioFresh.singleton.CatalogoProductos;

public class Main {

	public static void main(String[] args) {
        /**
        * RF-01: Gestión de Catálogo de Productos: El sistema debe manejar un catálogo de
        * productos. Cada Producto tiene un SKU (código único), nombre y precio. Este catálogo
        * es la única fuente de verdad para los productos disponibles.
        * */

        System.out.println("RF-01");

        CatalogoProductos catalogo= CatalogoProductos.getInstancia(); //Se llama la instancia y si no existe la creará.

        catalogo.agregarProdcuto(new Producto("P001", "Manzana", 5000));
        catalogo.agregarProdcuto(new Producto("P002", "Lulo", 3000));

        System.out.println(catalogo.listarProductos());

        System.out.println("-----------------------------------------------------------------------------------------");

        /**
        * RF-02: Gestión de Clientes: El sistema debe registrar la información básica de los
        * clientes, como nombre, email y teléfono.
        * */

        System.out.println("RF-02");

        Cliente cliente= new Cliente("Pedro Perez", "pedroperez@gmail.com", "5555555");
        System.out.println(cliente);
        System.out.println("-----------------------------------------------------------------------------------------");
        /**
        * RF-03: Creación de Pedidos: Los clientes pueden crear un Pedido. Un pedido debe
        contener:
        *   ○ Un número de identificación único y la fecha de creación.
        *   ○ El Cliente que realiza el pedido.
        *   ○ Una lista de Productos y la cantidad solicitada de cada uno.
        *   ○ La dirección de envío (puede ser opcional si se permite recogida en tienda).
        *   ○ Notas especiales para la entrega (opcional).
        *   ○ Un código de descuento (opcional).
        * */
        System.out.println("RF-03");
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

        System.out.println("-----------------------------------------------------------------------------------------");
        /**
        * RF-04: Procesamiento de Pagos: Una vez creado el pedido, se debe procesar el pago.
        * El sistema debe soportar los siguientes métodos:
        *   ○ Tarjeta de Crédito
        *   ○ PSE
        * */

        System.out.println("RF-04");

        //Pago TC
        double monto=20000;
        PagoFactory factoryPago= new PagoTarjetaCreditoFactory();
        ProcesadorPago procesarPago= factoryPago.generarPago();
        boolean pagoExitoso= procesarPago.procesarPago(monto);

        System.out.println("El resultado del proceso de pago con tarjeta de crédito es: " +  pagoExitoso);

        //Pago PSE
        monto= 100000;
        factoryPago= new PagoPseFactory();
        procesarPago= factoryPago.generarPago();
        pagoExitoso= procesarPago.procesarPago(monto);

        System.out.println("El resultado del proceos de pago vía PSE es: " + pagoExitoso);

        System.out.println("-----------------------------------------------------------------------------------------");
        /**
         * RF-05: Cálculo de Envíos: Tras un pago exitoso, se debe calcular el costo del envío. El
         * sistema debe ofrecer:
         *  ○ Envío Estándar (costo fijo bajo - $7.000).
         *  ○ Envío Express (costo fijo alto - $15.000).
         */

        System.out.println("RF-05");
        EnvioFactory factoryEnvio= new EnvioExpressFactory();
        Envio envio= factoryEnvio.crearEnvio();

        System.out.println("El costo del envío Express es: " + envio.calcularCosto());

        factoryEnvio= new EnvioStandardFactory();
        envio= factoryEnvio.crearEnvio();

        System.out.println("El costo del envío Standard es: " + envio.calcularCosto());

        System.out.println("-----------------------------------------------------------------------------------------");

        /**
         * RF-06: Notificación al Cliente: Al finalizar el proceso, se debe notificar al cliente. Los
         * canales de notificación soportados son:
         *  ○ SMS
         *  ○ Email
         * */
        System.out.println("RF-06");

        NotificacionFactory notificacionFactory= new Emailfactory();
        Notificacion notificacion= notificacionFactory.crearNotificacion();
        notificacion.notificar("Su pago ha sido exitoso");

        notificacionFactory= new SMSFactory();
        notificacion= notificacionFactory.crearNotificacion();
        notificacion.notificar("Su pago ha sido exitoso");
    }

}
