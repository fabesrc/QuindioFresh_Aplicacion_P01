package com.quindioFresh.factory.notificacion;

public class Emailfactory implements NotificacionFactory {
    @Override
    public Notificacion crearNotificacion() {
        return new NotificadorEmail();
    }
}
