package com.quindioFresh.factory.notificacion;

public class NotificadorEmail implements Notificacion{
    @Override
    public void notificar(String mensaje) {
        System.out.println("Email enviado: " + mensaje);
    }
}
