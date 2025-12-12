package com.springboot.osm.Kafka.Producer;

import com.springboot.osm.Kafka.Event.OsmEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import static com.springboot.osm.Constants.CommonConstants.EVENT_CANCELLED;
import static com.springboot.osm.Constants.CommonConstants.EVENT_CREATED;
import static com.springboot.osm.Constants.CommonConstants.USER;
import static com.springboot.osm.Constants.CommonConstants.USER_EVENT_TOPIC_NAME;


@Service
@RequiredArgsConstructor
public class UserEventProducer {

    private final KafkaTemplate<String, OsmEvent> kafkaTemplate;

    public void produceUserEvent(Long userId){
        kafkaTemplate.send(USER_EVENT_TOPIC_NAME,
                new OsmEvent(USER,EVENT_CREATED,userId));
    }

}
