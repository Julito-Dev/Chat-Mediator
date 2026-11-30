
package main.java.com.chat.view;

import javax.swing.*;
import java.awt.*;

public class ChatWindow extends JFrame {

    private final JTextArea chatHistory;
    private final JTextField messageField;
    private final JButton sendButton;

    public ChatWindow(String username) {

        setTitle("Chat - " + username);
        setSize(450, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Historial de mensajes
        chatHistory = new JTextArea();
        chatHistory.setEditable(false);
        chatHistory.setLineWrap(true);
        chatHistory.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(chatHistory);

        // Campo de escritura
        messageField = new JTextField();

        // Boton de envio
        sendButton = new JButton("Enviar");

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        bottomPanel.add(messageField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        // Layout principal
        setLayout(new BorderLayout(5, 5));
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    public void displayMessage(String message) {
        chatHistory.append(message + "\n");
    }

    public String getMessageInput() {
        return messageField.getText();
    }

    public void clearMessageInput() {
        messageField.setText("");
    }

    public void setSendAction(Runnable action) {
        sendButton.addActionListener(e -> action.run());

        messageField.addActionListener(e -> action.run());
    }
}
