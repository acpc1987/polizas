package com.segurosbolivar.polizas.domain.dto.base;

/**
 * ResponseDTO <br>
 * Clase que representa la estructura de respuesta gen\u00e9rica en
 * las capas de servicio.
 *
 * @author DREAMCODE <br>
 *
 * @date 09/02/2021
 * @version 1.0
 */
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * ResponseDTO <br>
 *
 * @author DREAMCODE <br>
 *
 * @date 27/05/2021
 * @version 1.0
 */
public class ResponseDTO<T extends Serializable> extends BaseDTO
{
    private static final long serialVersionUID = 2076140798235745183L;

    private List<ErrorDTO> errorList = new ArrayList<>();
    private T body;
    //permite almacenar un objeto con formato JSON sin perder la codificaci\u00f3n.
    private String rawBody;
    private boolean hasErrors = false;

    public ResponseDTO()
    {
        super();
    }

    public ResponseDTO(List<ErrorDTO> errors, T body, boolean hasErrors)
    {
        super();
        this.errorList = errors;
        this.body = body;
        this.hasErrors = hasErrors;
    }

    public void addError(ErrorDTO errorDTO)
    {
        errorList.add(errorDTO);
        setHasErrors(true);
    }

    public void addErrors(List<ErrorDTO> errorsDTO)
    {
        if(errorsDTO != null && !(errorsDTO.isEmpty()))
        {
            errorList.addAll(errorsDTO);
            setHasErrors(true);
        }
    }

    public List<ErrorDTO> getErrors() {
        return errorList;
    }

    public void setErrors(List<ErrorDTO> errors) {
        this.errorList = errors;
    }

    public T getBody() {
        return body;
    }

    public void setBody(T body) {
        this.body = body;
    }

    public boolean isHasErrors()
    {
        return this.hasErrors;
    }

    public void setHasErrors(boolean hasErrors) {
        this.hasErrors = hasErrors;
    }

    public String getRawBody()
    {
        return rawBody;
    }

    public void setRawBody(String rawBody)
    {
        this.rawBody = rawBody;
    }

}
