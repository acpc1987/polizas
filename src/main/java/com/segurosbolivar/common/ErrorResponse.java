package com.segurosbolivar.common;
import lombok.Data;
@Data
public class ErrorResponse {
    private String type;
    private String code;
    private String description;
    public ErrorResponse(){
    }
    public ErrorResponse(String type, String code){
        this.code = code;
        this.type = type;
    }
}
