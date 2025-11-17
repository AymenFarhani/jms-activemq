package com.jms.runner;

import com.jms.JmsApplication;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class MessageConsumer {

    @JmsListener(destination = JmsApplication.QUEUE)
    void onMessage(String message) {
        System.out.println("Received message: " + message);
    }
}
