package com.scotia.TradeMessageDispatcher.messaging;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import com.scotia.TradeMessageDispatcher.domain.SecurityId;
import com.scotia.TradeMessageDispatcher.domain.TradeMessage;
import com.scotia.TradeMessageDispatcher.fix.FixField;
import com.scotia.TradeMessageDispatcher.fix.IdSource;
import com.scotia.TradeMessageDispatcher.fix.Message;
import com.scotia.TradeMessageDispatcher.integration.RestTemplate;

@Component
public class TradeProcessor {
    @Value(value = "${security.api}")
    private String SECURITY_API;

    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private SimpMessagingTemplate messagingTemplate;
    @Autowired
    private KafkaTemplate kafkaTemplate;

    public void onMessage(Message msg) {
        TradeMessage message = buildTradeMessage(msg);
        addSecurityDetails(message);
        messagingTemplate.convertAndSend("/topic/trades", message);
        try {
            kafkaTemplate.sendDefault(message);
        } catch (Exception e) {
            System.out.println("ERROR: sending TradeMessage throught kafka default topic: " + e.getMessage());
        }

    }

    private TradeMessage buildTradeMessage(Message msg) {
        IdSource idSource = IdSource.fromString(msg.getString(FixField.SECURITY_ID_SOURCE.getTag()));
        
        return TradeMessage.builder()
            .tradeId(msg.getString(FixField.EXEC_ID.getTag()))
            .securityId(msg.getString(FixField.SECURITY_ID.getTag()))
            .idSource(idSource)
            .account(msg.getString(FixField.ACCOUNT.getTag()))
            .qty(msg.getInt(FixField.LAST_SHARES.getTag() )) // not sure if this mapping is fine
            .price(msg.getDouble(FixField.AVG_PX.getTag()))
            .build();
    }

    private void addSecurityDetails(TradeMessage message) {
        SecurityId secId = new SecurityId();
        String securityId = message.getSecurityId();

        switch (message.getIdSource()) {
            case CUSIP -> secId.setCusip(securityId);
            case ISIN  -> secId.setIsin(securityId);
            case RIC   -> secId.setRic(securityId);
            case SEDOL -> secId.setSedol(securityId);
            default    -> { System.out.println("unexpected id source: " + message.getIdSource()); }
        }
        try {
            SecurityId updatedSecId = restTemplate.exchange(
            SECURITY_API,
            RestTemplate.HttpMethod.POST,
            secId,
            SecurityId.class);
        
            message.setRic(updatedSecId.getRic());
            message.setIsin(updatedSecId.getIsin());
            message.setCusip(updatedSecId.getCusip());
            message.setSedol(updatedSecId.getSedol());
            message.setTicker(updatedSecId.getTicker());
        } catch (Exception e) {
            System.out.println("ERROR: trying to reach security api: " + e.getMessage());
        }
    }
}