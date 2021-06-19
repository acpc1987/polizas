package com.segurosbolivar.polizas.domain.dto;

import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
public class UserBasicInfoDTO extends BaseDTO implements Serializable
{
    public String documentType;
    public String document;
    public String email;
}
