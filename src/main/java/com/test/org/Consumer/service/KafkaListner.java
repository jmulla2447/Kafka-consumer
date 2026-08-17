package com.test.org.Consumer.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaListner {

    @KafkaListener(topics = "mulla", groupId = "myGroup")
    public void consume(String str){
        System.out.println(String.format("Consumer got msg : %s", str));
    }
}
