// email notification
// text notification
// Factory Pattern
interface Notification{
    public  void send(String message);
}
class EmailNotification implements Notification{
    public void send(String message){
        System.out.println(message);
    }
}
class TextNotification implements Notification{
    public void send(String message){
        System.out.println(message);
    }

}

class WhatsAppNotification implements Notification{
    public void send(String message){
        System.out.println(message);
    }
}

interface NotificationFactory{
    public Notification createNotification();
}

class EmailFactory implements  NotificationFactory{
    public Notification createNotification(){
        return new EmailNotification();
    }
}
class TextFactory implements  NotificationFactory{
    public Notification createNotification(){
        return new TextNotification();
    }
}

class WhatsAppFactory implements  NotificationFactory{   /// object creation
    public Notification createNotification(){
        return new WhatsAppNotification();
    }
}

class NotificationClient{                  // do not know what to return
    private final Notification notification;

    public NotificationClient(NotificationFactory factory){
        notification = factory.createNotification();
    }
    public Notification getNotification(){
       return notification;
    }
}

public class NotificationSystem {
    public static void main(String[] args){
        NotificationFactory emailFactory = new EmailFactory();
        NotificationClient client = new NotificationClient(emailFactory);
        Notification notification = client.getNotification();
        notification.send("This is Email");

        NotificationFactory whatsappFactory = new WhatsAppFactory();
        NotificationClient wclient = new NotificationClient(whatsappFactory);
        Notification wnotification = client.getNotification();
        notification.send("This is whatsapp");
    }
}
