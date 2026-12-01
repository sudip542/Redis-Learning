package com.example.ecomerce.listener;

import java.nio.charset.StandardCharsets;

import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventSubscriber implements MessageListener {

    @Override
    public void onMessage(Message message, byte[] pattern) {

        String event = new String(
                message.getBody(),
                StandardCharsets.UTF_8
        );

        System.out.println("Received order event: " + event);
    }
}