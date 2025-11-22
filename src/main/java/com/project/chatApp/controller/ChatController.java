package com.project.chatApp.controller;

import com.project.chatApp.dto.ChatMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
@RequiredArgsConstructor
public class ChatController {
    private final RedisTemplate<String, Object> redisTemplate;

    //sends messages to te public
    @MessageMapping("/chat.send")
    public ChatMessage sendMessage(@Payload ChatMessage message){
        message.setTimestamp(LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        redisTemplate.convertAndSend("chat", message);
        return message;

    }
}
