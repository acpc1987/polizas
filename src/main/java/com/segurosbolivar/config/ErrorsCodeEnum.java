package com.segurosbolivar.config;

import lombok.Getter;

/**
 * <br>ErrorsCodeEnum.<br/>
 *
 * @author DREAMCODE
 * @since 04/06/2021
 * Historia de Modificaciones
 * ---------------------------
 * Autor              Fecha          Modificacion
 * DREAMCODE         04/06/2021      Creaci\u00f3n
 * DREAMCODE         07/15/2021      Adici\u00f3n m\u00e9todo getErrorsCodeEnum
 * -----------------  -------------- ----------------------------
 */
@Getter
public enum ErrorsCodeEnum
{
    BAD_REQUEST("01","400","Request inv\u00e1lida"),
    UNAUTHORIZED("02","401","Autenticaci\u00f3n necesaria"),
    FORBIDDEN("03","403","No tiene permisos"),
    NOT_FOUND("04","404","Servicio no encontrado"),
    METHOD_NOT_ALLOWED("05","405","Servicio deshabilitado"),
    INTERNAL_SERVER_ERROR("06","500","Error en el servidor"),
    BAD_GATEWAY("07","502","Respuesta inv\u00e1lida\""),
    SERVICE_UNAVAILABLE("08","503","Servidor no disponible");

    private String code;
    private String description;
    private String codeErrorHttp;

    ErrorsCodeEnum(String code, String codeErrorHttp ,String description)
    {
        this.code          = code;
        this.codeErrorHttp = codeErrorHttp;
        this.description   = description;
    }

    public static ErrorsCodeEnum getErrorsCodeEnum(String codeErrorHttp)
    {
        for(ErrorsCodeEnum errorsCodeEnum: ErrorsCodeEnum.values())
        {
            if(errorsCodeEnum.getCodeErrorHttp().equals(codeErrorHttp))
            {
                return errorsCodeEnum;
            }
        }
        return null;
    }
}
