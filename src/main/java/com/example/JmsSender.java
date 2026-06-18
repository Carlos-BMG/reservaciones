package com.example;

import java.util.Map;

import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

import jakarta.jms.JMSException;
import jakarta.jms.TextMessage;

@Component
public class JmsSender {

    private final JmsTemplate jmsTemplate;

    public JmsSender(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void sendMessage(String queue, String message, 
        Map<String, String> properties) {
            jmsTemplate.send(queue, session -> {
                TextMessage textMessage = session.createTextMessage(message);
                if(properties != null) {
                    properties.forEach((key, value) -> {
                        try {
                            textMessage.setStringProperty(key, value);
                        } catch (JMSException e) {
                            e.printStackTrace();
                        }
                    });
                }
                return textMessage;
            });
        }
}
