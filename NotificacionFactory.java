public class NotificacionFactory{
    public Notificacion createNotificacion(String type){
        Notificacion notificacion = null;

        if (type.equals("WhatsApp")){
            notificacion = new WhatsApp(); 
        } else if (type.equals("Sms")){
            notificacion = new Sms();
        } else if (type.equals("Email")){
            notificacion = new Email();
        }


        return notificacion;
    }
}