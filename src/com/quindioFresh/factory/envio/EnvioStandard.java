package com.quindioFresh.factory.envio;

public class EnvioStandard implements Envio{
    double costoFijo=7000;

    @Override
    public double calcularCosto() {
        return costoFijo;
    }
}
