package com.example.messageproducer.service;

import com.example.messageproducer.config.AppConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    @Autowired
    private KafkaTemplate<String,String> kafkaTemplate;

    public boolean sendMessage(String message)
    {
        this.kafkaTemplate.send(AppConstants.TOPIC_NAME,message);
        return true;
    }
}
