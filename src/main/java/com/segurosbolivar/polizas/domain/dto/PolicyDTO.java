package com.segurosbolivar.polizas.domain.dto;

import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
public class PolicyDTO extends BaseDTO implements Serializable
{
    List policys;
    String status;
}
