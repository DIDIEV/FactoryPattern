import Messages.MessageFactory;
import Messages.MessageSender;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("Main.main()");
        MessageFactory messageFactory = new MessageFactory();
        MessageSender messageSender = new MessageSender(messageFactory);

        messageSender.sendMessage("whatsapp", "this is a totaly not a scam message yet");
        messageSender.sendMessage("sms", "this is not a scam message i swear");
        messageSender.sendMessage("email", "i'm almost sure this is not a scam");
    
    }
}
