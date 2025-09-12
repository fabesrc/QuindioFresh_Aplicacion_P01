package com.quindioFresh.factory.envio;

public class EnvioStandardFactory implements EnvioFactory {
    @Override
    public Envio crearEnvio() {
        return new EnvioStandard();
    }
}
