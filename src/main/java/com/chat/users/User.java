package main.java.com.chat.users;

import main.java.com.chat.model.Message;

import java.time.LocalDateTime;

import main.java.com.chat.mediator.ChatMediator;

public abstract class User {
    protected final String username;
    protected final ChatMediator mediator;

    public User(String username, ChatMediator mediator){
        this.username = username;
        this.mediator = mediator;
    }

    public String getUsername() {
        return username;
    }

    public void send(String content){
        Message message = new Message(username, content, LocalDateTime.now());
        mediator.sendMessage(message, this);
    }

    public abstract void receive(Message message);
    // Es abstracta porque un usuario puede imprimir el mensaje en la consola
    // y otro puede actualizar su vista con swing...

}
 