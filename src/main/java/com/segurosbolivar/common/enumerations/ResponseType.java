package com.segurosbolivar.common.enumerations;

public enum ResponseType {
    EXCEPTION("Exception","01"),
    LOGIC("logic","02"),
    DATA_BASE("Data base","03");

    private final String value;
    private final String code;
    private ResponseType(String value, String code) {
        this.value = value;
        this.code = code;
    }

    public String getValue() {
        return value;
    }

    public String getCode() {
        return code;
    }
}
