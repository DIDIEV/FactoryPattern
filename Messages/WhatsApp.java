package Messages;

public class WhatsApp extends Message {
    String name;
    
    public WhatsApp(String name){
        this.name = name;
    }
    @Override
    public void send(String message) {
        System.out.println( name + " you've recived a new message: " + message);
    }
}
