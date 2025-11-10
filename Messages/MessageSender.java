package Messages;

public class MessageSender {
    
    MessageFactory messageFactory;
    public MessageSender(MessageFactory messageFactory){
        this.messageFactory = messageFactory;
    }

    public Message sendMessage(String method,String messageBody){
        Message message;

        message = messageFactory.creatMessage(method);

        message.send(messageBody);
        
        return message;
    }

}
