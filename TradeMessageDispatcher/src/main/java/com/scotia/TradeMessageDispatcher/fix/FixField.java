package com.scotia.TradeMessageDispatcher.fix;

/**
* FIX message object.
* 17 - execId
* 48 - securityId
* 22 - securityIdSource
* 1 - account
* 32 - lastShares (positive int)
* 6 - avgPx (positive double)
* 8 - side (BUY, SELL)
*/

public enum FixField {
    EXEC_ID(17),
    SECURITY_ID(48),
    SECURITY_ID_SOURCE(22),
    ACCOUNT(1),
    LAST_SHARES(32),
    AVG_PX(6),
    SIDE(8);

    private final int tag;

    FixField(int tag) {
        this.tag = tag;
    }

    public int getTag() {
        return tag;
    }

    public static FixField fromTag(int tag) {
        for (FixField field : values()) {
            if (field.tag == tag) {
                return field;
            }
        }
        throw new IllegalArgumentException("Unknown tag: " + tag);
    }
}