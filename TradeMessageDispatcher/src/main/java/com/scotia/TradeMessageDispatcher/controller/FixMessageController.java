package com.scotia.TradeMessageDispatcher.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import com.scotia.TradeMessageDispatcher.fix.Message;
import com.scotia.TradeMessageDispatcher.messaging.TradeProcessor;

@Controller
public class FixMessageController {
    
@Autowired
TradeProcessor tradeProcessor;

  @MessageMapping("/fix")
  @SendTo("/topic/fix-messages")
  public void greeting(String fixMessage) throws Exception {

    Message msg = new Message(fixMessage);
    tradeProcessor.onMessage(msg);
  }

}
