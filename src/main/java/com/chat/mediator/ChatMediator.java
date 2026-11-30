package main.java.com.chat.mediator;
import main.java.com.chat.model.Message;
import main.java.com.chat.users.User;


public interface ChatMediator {

    void addUser(User user);
    void sendMessage(Message message, User sender);

}
