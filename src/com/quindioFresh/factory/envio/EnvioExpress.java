package com.quindioFresh.factory.envio;

public class EnvioExpress implements Envio{
    double costoFijo=15000;

    @Override
    public double calcularCosto(){
        return costoFijo;
    }

}
