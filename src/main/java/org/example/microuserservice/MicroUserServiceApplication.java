package org.example.microuserservice;

import org.example.microuserservice.config.kafka.KafkaTopicsProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(KafkaTopicsProperties.class)
public class MicroUserServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MicroUserServiceApplication.class, args);
    }

}
