package com.springboot.osm.Kafka.Consumer;

import com.springboot.osm.Kafka.Event.OsmEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import static com.springboot.osm.Constants.CommonConstants.USER_EVENT_GROUP;
import static com.springboot.osm.Constants.CommonConstants.USER_EVENT_TOPIC_NAME;

@Service
public class UserEventConsumer {

    @KafkaListener(topics = USER_EVENT_TOPIC_NAME, groupId = USER_EVENT_GROUP)
    public void consumeUserEvent(OsmEvent event){
        System.out.println("User event received: " + event);
    }

}
