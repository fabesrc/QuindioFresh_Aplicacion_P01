package com.quindioFresh.factory.pago;

/**
 * Implementa el metodo para procesar pagos específico para tarjeta de crédito.
 */

public class ProcesadorPagoTarjetaCredito implements ProcesadorPago {

    @Override
    public boolean procesarPago(double valor){
        System.out.println("Pago con tarjeta de crédito por un valor de: $" + valor);
        return true;
    }
}
