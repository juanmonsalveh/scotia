package com.scotia.TradeMessageDispatcher.messaging;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.eq;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.doNothing;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.test.util.ReflectionTestUtils;

import com.scotia.TradeMessageDispatcher.domain.SecurityId;
import com.scotia.TradeMessageDispatcher.domain.TradeMessage;
import com.scotia.TradeMessageDispatcher.fix.IdSource;
import com.scotia.TradeMessageDispatcher.fix.Message;
import com.scotia.TradeMessageDispatcher.integration.RestTemplate;
import com.scotia.TradeMessageDispatcher.integration.RestTemplateImpl;

@ExtendWith(MockitoExtension.class)
class TradeProcessorTest {

    @Mock
    private RestTemplateImpl restTemplate;
    
    @Mock
    private KafkaTemplate kafkaTemplate;
    
    @Mock
    private SimpMessagingTemplate messagingTemplate;

    @InjectMocks
    private TradeProcessor tradeProcessor;
    
    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(tradeProcessor, "SECURITY_API", "http://mock-api.local/security");
    }

    @Test
    void testOnMessage_enrichesAndSendsToKafka() {
        // given 
        String fix = String.join("\u0001", List.of(
            "17=TRD12345",    
            "48=US1234567890",
            "22=ISIN",        
            "1=ACCT001",      
            "32=100",         
            "6=99.50",        
            "8=BUY"           
        ));

        Message fixMessage = new Message(fix);

        SecurityId mockResponse = new SecurityId();
        mockResponse.setIsin("US1234567890");
        mockResponse.setRic("RIC_XY");
        mockResponse.setSedol("SEDOL_YZ");
        mockResponse.setCusip("CUSIP_ZZ");
        mockResponse.setTicker("TICKER_ABC");

        when(restTemplate.exchange(
            eq("http://mock-api.local/security"),
            eq(RestTemplate.HttpMethod.POST),
            any(SecurityId.class),
            eq(SecurityId.class))
        ).thenReturn(mockResponse);

        doNothing().when(messagingTemplate).convertAndSend(eq("/topic/trades"), any(TradeMessage.class));

        // When
        tradeProcessor.onMessage(fixMessage);
        
        // Then 
        ArgumentCaptor<TradeMessage> captor = ArgumentCaptor.forClass(TradeMessage.class);
        Mockito.verify(kafkaTemplate).sendDefault(captor.capture());
        
        TradeMessage sentMessage = captor.getValue();
        assertNotNull(sentMessage);

        // original fields
        assertEquals("TRD12345", sentMessage.getTradeId());
        assertEquals("ACCT001", sentMessage.getAccount());
        assertEquals("US1234567890", sentMessage.getSecurityId());
        assertEquals(IdSource.ISIN, sentMessage.getIdSource());
        assertEquals(100, sentMessage.getQty());
        assertEquals(99.50, sentMessage.getPrice());

        // added  fields
        assertEquals("US1234567890", sentMessage.getIsin());
        assertEquals("RIC_XY", sentMessage.getRic());
        assertEquals("SEDOL_YZ", sentMessage.getSedol());
        assertEquals("CUSIP_ZZ", sentMessage.getCusip());
        assertEquals("TICKER_ABC", sentMessage.getTicker());
    }
}