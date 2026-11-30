package main.java.com.chat.users;


import main.java.com.chat.mediator.ChatMediator;
import main.java.com.chat.model.Message;
import main.java.com.chat.view.ChatWindow;

public class ChatUser extends User {
    
    private ChatWindow window;

    public ChatUser(String username, ChatMediator mediator){
        super(username, mediator);
    }
    
    public void setWindow(ChatWindow window){
        this.window = window;


    }

    @Override
    public void receive(Message message) {
        String formattedMessage =
            "[" + message.getTimeStamp() + "]"
            + message.getSender() + ":"
            + message.getContent();
        window.displayMessage(formattedMessage);
    }
}
