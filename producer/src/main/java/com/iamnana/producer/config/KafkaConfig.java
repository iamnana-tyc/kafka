package com.iamnana.producer.config;

import com.iamnana.producer.RiderLocation;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic myKafkaTopic(){
        return new NewTopic("my-new-topic", 3, (short) 1);
    }
}
