package org.example.springwebsocketstom.controller;

import java.util.Objects;
import org.example.springwebsocketstom.model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    @MessageMapping("/chat.register")
    @SendTo("/topic/public")
    public ChatMessage registerUserToChat(@Payload ChatMessage message, SimpMessageHeaderAccessor simpMessageHeaderAccessor) {
        Objects.requireNonNull(simpMessageHeaderAccessor.getSessionAttributes()).put("username", message.getSender());
        return message;
    }

    @MessageMapping("/chat.send")
    @SendTo("/topic/public")
    public ChatMessage sendMessageToChat(@Payload ChatMessage message) {
        return message;
    }
}
