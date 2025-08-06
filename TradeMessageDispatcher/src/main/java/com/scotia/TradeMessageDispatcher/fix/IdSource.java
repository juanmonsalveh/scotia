package com.scotia.TradeMessageDispatcher.fix;

public enum IdSource {
    ISIN,
    CUSIP,
    SEDOL,
    RIC;

    public static IdSource fromString(String value) {
        if (value == null) {
            throw new IllegalArgumentException("IdSource cannot be null");
        }

        try {
            return IdSource.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Unknown IdSource: " + value);
        }
    }
}