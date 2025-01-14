package com.segurosbolivar.polizas.domain.dto.model;

import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import lombok.Data;

@Data
public class ParamsDedtSimonRequest extends BaseDTO {
    private ConsultDedtSimonRequest parameters;
    public ParamsDedtSimonRequest(ConsultDedtSimonRequest parameters){
        this.parameters = parameters;
    }
}
