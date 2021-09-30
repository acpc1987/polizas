package com.segurosbolivar.polizas.domain.dto.base;

import lombok.Data;

import java.io.Serializable;

/**
 * ErrorDTO <br>.
 * Clase utilitaria que representa una estructura de errores gen\u00e9rica.
 * @author DREAMCODE <br>
 *
 * @date 27/05/2021
 * @version 1.0
 */
@Data
public class ErrorDTO implements Serializable
{
    private String errorCode;
    private String errorDescription;

    /**
     * Constructor.
     * @param errorCode c\u00f3digo del error
     * @param errorDescription descripci\u00f3n del error.
     */
    public ErrorDTO(String errorCode, String errorDescription)
    {
        this.errorCode = errorCode;
        this.errorDescription = errorDescription;
    }
}
