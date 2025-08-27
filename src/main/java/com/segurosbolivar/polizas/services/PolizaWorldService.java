package com.segurosbolivar.polizas.services;

import com.segurosbolivar.polizas.domain.dto.UserBasicInfoDTO;
import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import com.segurosbolivar.polizas.domain.dto.base.ResponseDTO;
import com.segurosbolivar.polizas.domain.dto.SimonDebtDTO;
import com.segurosbolivar.polizas.domain.dto.model.SoatRequest;

/**
 * PolizaWorldService <br>
 *
 * @author DREAMCODE <br>
 *
 * @date 27/05/2021
 * @version 1.0
 */
public interface PolizaWorldService
{
    ResponseDTO getPolizasBolivarWorlds(String documentType, String document);
    ResponseDTO getPolizasFuture(String documentType, String document, String dateConsult);
    ResponseDTO getPolizasClienteV3(String documentType, String document, String dateConsult);
    String getPolizasBase64ToPDF(SoatRequest soatRequest);
    ResponseDTO<BaseDTO> getDeudaSimon(UserBasicInfoDTO userBasicInfoDTO, SimonDebtDTO simonDebtDTO);
}
