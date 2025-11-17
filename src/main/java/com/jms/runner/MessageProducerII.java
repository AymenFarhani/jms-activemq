package com.jms.runner;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jms.core.JmsClient;
import org.springframework.stereotype.Component;

import static com.jms.JmsApplication.QUEUE;

@Component
public class MessageProducerII implements ApplicationRunner {

    private final JmsClient jmsClient;

    public MessageProducerII(JmsClient jmsClient) {
        this.jmsClient = jmsClient;
    }

    @Override
    public void run(ApplicationArguments args) throws InterruptedException {
        for (int i = 1; i < 11; i++) {
            jmsClient.destination(QUEUE).send(i + "- JMS Test " + i + " from Producer-II");
        }
    }
}
