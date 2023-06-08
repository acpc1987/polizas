package com.segurosbolivar.polizas.domain.dto;

import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import lombok.Data;

@Data
public class RedisTimeDTO extends BaseDTO {
    private String keyName;
    private int time;
}
