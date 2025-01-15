package com.segurosbolivar.polizas.domain.dto.model;

import com.google.gson.annotations.SerializedName;
import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class ConsultDedtSimonRequest extends BaseDTO {
    @NotBlank(message = "documentType is required")
    @Schema(name = "documentType", description = "Tipo de documento de identidad", type = "String", example = "CC")
    @SerializedName("tipo_identificacion")
    private String documentType;

    @NotBlank(message = "identificationNumber is required")
    @Schema(name = "identificationNumber", description = "Número de documento de identidad", type = "Integer", example = "1023931865")
    @SerializedName("identificacion")
    private Integer identificationNumber;

    @Schema(name = "reference", description = "Número de referencia", type = "String", example = "1017000000202")
    @SerializedName("referencia")
    private String reference;

    @NotBlank(message = "operationType is required")
    @Schema(name = "operationType", description = "Tipo de operación", type = "Integer", example = "3")
    @SerializedName("tipo_operacion")
    private Integer operationType;

    @NotBlank(message = "channel is required")
    @Schema(name = "channel", description = "Canal", type = "Integer", example = "2")
    @SerializedName("canal")
    private Integer channel;

    @Schema(name = "invoice", description = "Número de factura", type = "Integer", example = "0")
    @SerializedName("factura")
    private Integer invoice;
}
