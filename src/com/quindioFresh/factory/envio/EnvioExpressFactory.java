package com.quindioFresh.factory.envio;

public class EnvioExpressFactory implements EnvioFactory {
    @Override
    public Envio crearEnvio() {
        return new EnvioExpress();
    }
}
