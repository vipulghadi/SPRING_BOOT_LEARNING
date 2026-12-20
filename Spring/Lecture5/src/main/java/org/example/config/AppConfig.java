package org.example.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@ComponentScan("org.example.amazonNotificationSystem")
@Configuration
public class AppConfig {

    @Bean
    String getDBUrl(){
        return "www.kaleen.com";
    }
}
