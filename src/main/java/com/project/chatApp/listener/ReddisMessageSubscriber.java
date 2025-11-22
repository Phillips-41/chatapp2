package com.project.chatApp.listener;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.chatApp.dto.ChatMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ReddisMessageSubscriber implements MessageListener {

    private final RedisTemplate<String, String> redisTemplate;
    private final ObjectMapper objectMapper;
    private final SimpMessagingTemplate simpMessagingTemplate;
    @Override
    public void onMessage(Message message, byte[] pattern) {
        String publishedMessage= redisTemplate.getStringSerializer().deserialize(message.getBody());
        try {
            ChatMessage chatMessage = objectMapper.readValue(publishedMessage,ChatMessage.class);
            simpMessagingTemplate.convertAndSend("/topic/public",chatMessage);
        } catch (RuntimeException | JsonProcessingException e) {
            throw new RuntimeException(e);
        }

    }
}
