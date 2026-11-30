
package main.java.com.chat;

import main.java.com.chat.implementation.ChatRoom;
import main.java.com.chat.mediator.ChatMediator;
import main.java.com.chat.users.ChatUser;

public class Main {

    public static void main(String[] args) {

        ChatMediator mediator = new ChatRoom();

        ChatUser julian = new ChatUser("Julian", mediator);
        ChatUser ana = new ChatUser("Ana", mediator);
        ChatUser carlos = new ChatUser("Carlos", mediator);

        mediator.addUser(julian);
        mediator.addUser(ana);
        mediator.addUser(carlos);

        julian.send("Hola a todos");
        ana.send("Hola Julian!");
    }
}

