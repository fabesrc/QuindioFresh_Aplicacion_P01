package com.quindioFresh.factory.notificacion;

public class SMSFactory implements NotificacionFactory {
    @Override
    public Notificacion crearNotificacion() {
        return new NotificacionSMS();
    }
}
