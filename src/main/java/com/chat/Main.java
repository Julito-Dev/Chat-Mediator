package main.java.com.chat;

import main.java.com.chat.implementation.ChatRoom;
import main.java.com.chat.mediator.ChatMediator;
import main.java.com.chat.users.ChatUser;
import main.java.com.chat.view.ChatWindow;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Crear el Mediator
            ChatMediator mediator = new ChatRoom();

            // Crear usuarios
            ChatUser julian = new ChatUser("Julian", mediator);
            ChatUser ana = new ChatUser("Ana", mediator);
            ChatUser carlos = new ChatUser("Carlos", mediator);

            // Crear ventanas
            ChatWindow windowJulian = new ChatWindow("Julian");
            ChatWindow windowAna = new ChatWindow("Ana");
            ChatWindow windowCarlos = new ChatWindow("Carlos");

            // Asociar usuarios con sus ventanas
            julian.setWindow(windowJulian);
            ana.setWindow(windowAna);
            carlos.setWindow(windowCarlos);

            // Registrar usuarios en el Mediator
            mediator.addUser(julian);
            mediator.addUser(ana);
            mediator.addUser(carlos);

            // Configurar acciones de envío
            windowJulian.setSendAction(() -> {
                String message = windowJulian.getMessageInput();

                if (!message.isBlank()) {
                    julian.send(message);
                    windowJulian.clearMessageInput();
                }
            });

            windowAna.setSendAction(() -> {
                String message = windowAna.getMessageInput();

                if (!message.isBlank()) {
                    ana.send(message);
                    windowAna.clearMessageInput();
                }
            });

            windowCarlos.setSendAction(() -> {
                String message = windowCarlos.getMessageInput();

                if (!message.isBlank()) {
                    carlos.send(message);
                    windowCarlos.clearMessageInput();
                }
            });

            // Mostrar ventanas
            windowJulian.setVisible(true);
            windowAna.setVisible(true);
            windowCarlos.setVisible(true);

        });
    }
}
