package com.springboot.osm.Kafka.Consumer;

import com.springboot.osm.Kafka.Event.OsmEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import static com.springboot.osm.Constants.CommonConstants.ORDER_EVENT_GROUP;
import static com.springboot.osm.Constants.CommonConstants.ORDER_EVENT_TOPIC_NAME;

@Service
public class OrderEventConsumer {

    @KafkaListener(topics = ORDER_EVENT_TOPIC_NAME , groupId = ORDER_EVENT_GROUP)
    public void consumeOrderEvent(OsmEvent event){
        System.out.println("Order event received: " + event);
    }

}
