package com.quindioFresh.factory.notificacion;

public class NotificacionSMS implements Notificacion{
    @Override
    public void notificar(String mensaje) {
        System.out.println("Mensaje de texto enviado: " + mensaje);
    }
}
