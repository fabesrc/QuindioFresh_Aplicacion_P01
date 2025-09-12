package com.quindioFresh.factory.pago;

public class PagoPseFactory implements PagoFactory {
    @Override
    public ProcesadorPago generarPago() {
        return new ProcesadorPagoPSE();
    }
}
