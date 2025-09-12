package com.quindioFresh.factory.pago;
/**
 * Esta clase que extiende la interface PagoFactory implementa su propia lógica de crear un metodo de pago.
 */
public class PagoTarjetaCreditoFactory implements PagoFactory {

    @Override
    public ProcesadorPago generarPago(){
        return new ProcesadorPagoTarjetaCredito();
    }
}
