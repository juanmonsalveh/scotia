package com.scotia.TradeMessageDispatcher.integration;


public interface RestTemplate {
    enum HttpMethod { GET, PUT, POST, DELETE }

    <R, T> T exchange(String url, HttpMethod method, R requestBody, Class<T> returnType);
}