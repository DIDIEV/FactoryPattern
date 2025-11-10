package Messages;

public class SMS extends Message {
    private long smsNumber;

    public SMS(Long smsNumber){
        this.smsNumber = smsNumber;
    }

    @Override
    public void send(String message) {
        System.out.println(smsNumber + " you've recieved a new SMS: " + message);
    }
}
