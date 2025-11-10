package Messages;

public class Email extends Message {
    private String emailDirection;

    public Email(String emailDirection){
        this.emailDirection = emailDirection;
    }


    @Override
    public void send(String message) {
        System.out.println("hey " + emailDirection +" you've recived a new message: " + message);
    }
}
