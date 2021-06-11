package com.segurosbolivar.polizas.services.impl;

import com.segurosbolivar.config.ErrorsCodeEnum;
import com.segurosbolivar.config.ResponseBuilderDTO;
import com.segurosbolivar.polizas.domain.dto.PolicyDTO;
import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import com.segurosbolivar.polizas.domain.dto.base.ErrorDTO;
import com.segurosbolivar.polizas.domain.dto.base.ResponseDTO;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/**
 * <br>ResponseBuilderCommonsAPI.<br/>
 *
 * @author DREAMCODE
 * @since 04/06/2021
 * Historia de Modificaciones
 * ---------------------------
 * Autor              Fecha          Modificacion
 * DREAMCODE         04/06/2021      Creaci\u00f3n
 * -----------------  -------------- ----------------------------
 */
public class ResponseBuilderCommonsAPI extends ResponseBuilderDTO {
    private static final String ERROR_MESSAGE = "Remote server error";
    private static final String ERROR_CODE    = "500";
    private static final String OK_CODE       = "200";
    private static final String EMPTY_MESSAGE = "";

    public ResponseBuilderCommonsAPI(BaseDTO responseObject) {
        super();
        this.buildResponseDTO(responseObject);
    }

    @Override
    public void buildResponseDTO(BaseDTO responseObject) {
        PolicyDTO policyDTO = (PolicyDTO) responseObject;
        ResponseDTO<ArrayList> responseDTO = new ResponseDTO<>();
        if(policyDTO.getPolicys().isEmpty())
        {
            responseDTO.addError(new ErrorDTO(ErrorsCodeEnum.INTERNAL_SERVER_ERROR.getCode(),
                    ErrorsCodeEnum.INTERNAL_SERVER_ERROR.getDescription()));
            setResponseDTO(responseDTO);
        }
        else
            {
                responseDTO.setBody((ArrayList) policyDTO.getPolicys());
                setResponseDTO(responseDTO);
            }
    }
}
