package com.segurosbolivar.common;

import lombok.Data;

@Data
public class APIResponse {

    private String status;
    private String messages;
    private ErrorResponse error;
}
