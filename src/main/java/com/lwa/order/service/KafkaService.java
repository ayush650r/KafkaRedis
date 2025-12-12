package com.lwa.order.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class KafkaService {


    @Autowired
    private KafkaTemplate<String,String> kafkaTemplate;

    public void updateOrder(String items)
    {
        this.kafkaTemplate.send("Order-update-topic",items);
        log.info("Msg Sent");
    }
}
