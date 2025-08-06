package com.scotia.TradeMessageDispatcher.config;

import org.springframework.context.annotation.Bean;

import com.scotia.TradeMessageDispatcher.integration.RestTemplate;
import com.scotia.TradeMessageDispatcher.integration.RestTemplateImpl;

public class AppConfig {

    @Bean
    public RestTemplate restTemplate () { 
        return new RestTemplateImpl();
    }
}
