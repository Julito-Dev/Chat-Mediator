package main.java.com.chat.implementation;

import main.java.com.chat.mediator.ChatMediator;
import main.java.com.chat.users.User;
import main.java.com.chat.model.Message;

import java.util.ArrayList;
import java.util.List;
public class ChatRoom implements ChatMediator{ 
    private final List<User> users;
    
    public ChatRoom(){
        this.users = new ArrayList<>();
    }

    @Override 
    public void addUser(User user) {
        users.add(user);
    }

    @Override
    public void sendMessage(Message message, User sender) {
        for (User user: users){
            if (user!= sender){
                user.receive(message);
            }
        }
    }
}
