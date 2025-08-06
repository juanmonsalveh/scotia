package com.scotia.TradeMessageDispatcher.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SecurityId {
    String ric;
    String isin;
    String cusip;
    String sedol;
    String ticker;
    String name;
}
