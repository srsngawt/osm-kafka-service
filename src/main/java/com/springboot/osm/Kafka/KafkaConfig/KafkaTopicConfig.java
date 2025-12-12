package com.springboot.osm.Kafka.KafkaConfig;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import static com.springboot.osm.Constants.CommonConstants.ORDER_EVENT_TOPIC_NAME;
import static com.springboot.osm.Constants.CommonConstants.USER_EVENT_TOPIC_NAME;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic userEventTopic(){
        return TopicBuilder.name(USER_EVENT_TOPIC_NAME)
                .partitions(1)
                .replicas(2)
                .build();
    }

    @Bean
    public NewTopic orderEventTopic(){
        return TopicBuilder.name(ORDER_EVENT_TOPIC_NAME)
                .partitions(1)
                .replicas(2)
                .build();
    }

}
