package Messages;


public class MessageFactory {
    
    public Message creatMessage(String sendMethod){
        
        Message message = null;
        String methodRequirements;

        if(sendMethod.equals("email")){

            methodRequirements =  "Susana_horia@email.com";
            message = new Email(methodRequirements);

        }else if (sendMethod.equals("sms")){

            methodRequirements = "3157554895";
            message = new SMS(Long.parseLong(methodRequirements));

        }else if(sendMethod.equals("whatsapp")){
            
            methodRequirements = "Susana Horia";
            message = new WhatsApp(methodRequirements);
        
        }
        return message;
    }

}
