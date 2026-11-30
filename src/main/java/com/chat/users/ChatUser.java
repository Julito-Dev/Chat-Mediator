package main.java.com.chat.users;


import main.java.com.chat.mediator.ChatMediator;
import main.java.com.chat.model.Message;

public class ChatUser extends User {
    
    public ChatUser(String username, ChatMediator mediator){
        super(username, mediator);
    }
 
    @Override
    public void receive(Message message) {
        // Por ahora, se imprimen los mensajes en la consola. Mas adelante se modificara esta logica para actualizar el componente de swing.
        System.out.println(
            "[" + message.getTimeStamp() + "]"
            + message.getSender() + ":"
            + message.getContent()
        );
    }
}
