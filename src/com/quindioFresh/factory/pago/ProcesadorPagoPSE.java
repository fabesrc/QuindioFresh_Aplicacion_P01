package com.quindioFresh.factory.pago;

/**
 * Implementa el metodo para procesar pagos específico para PSE.
 */
public class ProcesadorPagoPSE implements ProcesadorPago {
    @Override
    public boolean procesarPago(double valor) {
        System.out.println("Pago de PSE por un valor de: $" + valor);
        return true;
    }
}
