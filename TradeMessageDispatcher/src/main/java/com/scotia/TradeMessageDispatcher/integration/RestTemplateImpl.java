package com.scotia.TradeMessageDispatcher.integration;

import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class RestTemplateImpl implements RestTemplate {

    private final org.springframework.web.client.RestTemplate springRestTemplate = new org.springframework.web.client.RestTemplate();

    @Override
    public <R, T> T exchange(String url, HttpMethod method, R requestBody, Class<T> returnType) {

        org.springframework.http.HttpMethod springMethod = getMethod(method);
        HttpEntity<R> entity = new HttpEntity<>(requestBody);

        ResponseEntity<T> response = springRestTemplate.exchange(
            url,
            springMethod,
            entity,
            returnType
        );
        return response.getBody();
    }

    private org.springframework.http.HttpMethod getMethod(HttpMethod method) {
        switch (method) {
            case GET: return  org.springframework.http.HttpMethod.GET;
            case POST: return org.springframework.http.HttpMethod.POST;
            case PUT: return org.springframework.http.HttpMethod.PUT;
            case DELETE: return org.springframework.http.HttpMethod.DELETE;
            default: throw new IllegalArgumentException("Unsupported method: " + method);
        }
    }
}