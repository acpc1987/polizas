package com.segurosbolivar.config;

import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import com.segurosbolivar.polizas.domain.dto.base.ErrorDTO;
import com.segurosbolivar.polizas.domain.dto.base.ResponseDTO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * <br>ResponseBuilderDTO.<br/>
 *
 * @author DREAMCODE
 * @since 04/06/2021
 * Historia de Modificaciones
 * ---------------------------
 * Autor              Fecha          Modificacion
 * DREAMCODE         04/06/2021      Creaci\u00f3n
 * -----------------  -------------- ----------------------------
 */
public abstract class ResponseBuilderDTO<t extends ResponseDTO<BaseDTO>>
{
    private ResponseDTO<BaseDTO> responseDTO;
    private static final Logger LOG           = LogManager.getLogger(ResponseBuilderDTO.class);
    private static final String ERROR_MESSAGE = "Error consultando en sistema Comunes";

    /**
     * Convierte la respuesta de un API externa a una respuesta gen\u00e9rica ResponseDTO.
     * @param responseObject instancia BaseDTO que contiene la informaci\u00f3n de la respuesta externa de un API.
     */
    public abstract void buildResponseDTO(BaseDTO responseObject);

    /**
     * Establece la ResponseDTO<BaseDTO>.
     * @param responseDTO instancia ResponseDTO<BaseDTO>
     */
    protected void setResponseDTO(ResponseDTO<BaseDTO> responseDTO)
    {
        this.responseDTO = responseDTO;
    }

    /**
     *
     * @return instancia ResponseDTO<BaseDTO>.
     */
    public ResponseDTO<BaseDTO> getResponseDTO()
    {
        return responseDTO;
    }

    /**
     * Convierte la respuesta de un API externa a una respuesta gen\u00e9rica ResponseDTO.
     * @param errorCode c\u00f3digo error HTTP
     * @param errorMessage mensaje personalizado del error.
     * @param responseObject instancia BaseDTO remota.
     */
    protected void buildResponseDTO(String errorCode, String errorMessage, BaseDTO responseObject)
    {
        ResponseDTO<BaseDTO> responseDTO = new ResponseDTO<>();
        for (ErrorsCodeEnum value : ErrorsCodeEnum.values())
        {
            if(value.getCodeErrorHttp().equals(errorCode))
            {
                LOG.error(ERROR_MESSAGE,errorMessage);
                responseDTO.addError(new ErrorDTO(value.getCode(), value.getDescription()));
            }
        }
        if(!(responseDTO.isHasErrors()))
        {
            responseDTO.setBody(responseObject);
        }
        setResponseDTO(responseDTO);
    }
}
