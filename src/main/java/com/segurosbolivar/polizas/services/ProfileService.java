package com.segurosbolivar.polizas.services;

import com.segurosbolivar.polizas.domain.dto.UserBasicInfoDTO;

/**
 * <br>ProfileService.<br/>
 *
 * @author DREAMCODE
 * @since 18/06/2021
 * @version 1.0
 * Historia de Modificaciones
 * ---------------------------
 * Autor              Fecha          Modificacion
 * DREAMCODE         18/06/2021      Creaci\u00f3n
 * -----------------  -------------- ----------------------------
 */
public interface ProfileService
{
    UserBasicInfoDTO getProfileInfoFromToken(String token);
}
