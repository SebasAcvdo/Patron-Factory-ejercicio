package client;
import factory.NotificacionFactory;
import product.Notificacion;

public class Mensajeria {
    NotificacionFactory factory;

    public Mensajeria(NotificacionFactory factory){
        this.factory = factory;
    }

    public Notificacion enviarnotificacion(String type){
        Notificacion notificacion;

        notificacion = factory.createNotificacion(type);
        return notificacion;
    }
}
