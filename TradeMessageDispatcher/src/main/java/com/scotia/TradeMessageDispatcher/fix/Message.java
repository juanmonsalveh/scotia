package com.scotia.TradeMessageDispatcher.fix;

import java.util.HashMap;
import java.util.Map;

public class Message {

    public static String FIX_DELIMITER = "\u0001";

    private final Map<Integer, String> fields = new HashMap<>();

    public Message(String fixMessage) {
        fixMessage = fixMessage.replace("\\u0001", "\u0001");

        String[] fixFields = fixMessage.split(FIX_DELIMITER);
        
        for (String field : fixFields) {
            if (!field.contains("=")) continue;
            String[] parts = field.split("=", 2);

            try {
                int tag = Integer.parseInt(parts[0]);
                String value = parts[1];
                fields.put(tag, value);
            } catch (NumberFormatException e) {
                System.out.println("Malformed tag: " + field);
            }
        }
    }

    public String getString(int tag) {
        return fields.get(tag);
    }

    public Integer getInt(int tag) {
        String val = fields.get(tag);
        return val != null ? Integer.parseInt(val) : null;
    }

    public Double getDouble(int tag) {
        String val = fields.get(tag);
        return val != null ? Double.parseDouble(val) : null;
    }
}
