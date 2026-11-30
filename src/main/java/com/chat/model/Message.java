package main.java.com.chat.model;

import java.time.LocalDateTime;

public class Message {
    private final String sender;
    private final String content;
    private final LocalDateTime timeStamp;

    public Message(String sender, String content, LocalDateTime timeStamp){
        this.timeStamp = timeStamp;
        this.sender = sender;
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public String getSender() {
        return sender;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }
}
