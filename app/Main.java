
package app;

import client.Mensajeria;
import factory.NotificacionFactory;
import product.Notificacion;


public class Main {
    public static void main(String[] args) {
        NotificacionFactory factory = new NotificacionFactory();
        Mensajeria mensajeria = new Mensajeria(factory);

        Notificacion n1 = mensajeria.enviarnotificacion("WhatsApp");
        System.out.println(n1.getTipo());
        System.out.println("hola este mensaje es enviado a traves de " + n1.getTipo());

        Notificacion n2 = mensajeria.enviarnotificacion("Sms");
        System.out.println(n2.getTipo());
        System.out.println("hola este mensaje es enviado a traves de " + n2.getTipo());

        Notificacion n3 = mensajeria.enviarnotificacion("Email");
        System.out.println(n3.getTipo());
        System.out.println("hola este mensaje es enviado a traves de " + n3.getTipo());
    }
}
