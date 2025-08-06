package com.scotia.TradeMessageDispatcher.domain;

import com.scotia.TradeMessageDispatcher.fix.IdSource;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class TradeMessage {
    // enum IdSource { ISIN, CUSIP, SEDOL, RIC }
    String tradeId;
    String account;
    String securityId;
    IdSource idSource;
    String isin;
    String sedol;
    String cusip;
    String ric;
    String ticker;
    Integer qty;
    Double price;
}
