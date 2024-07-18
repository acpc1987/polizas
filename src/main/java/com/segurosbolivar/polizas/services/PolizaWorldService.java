package com.segurosbolivar.polizas.services;

import com.segurosbolivar.polizas.domain.dto.base.ResponseDTO;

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
}
