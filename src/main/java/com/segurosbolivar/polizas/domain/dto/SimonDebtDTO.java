package com.segurosbolivar.polizas.domain.dto;

import com.google.gson.annotations.SerializedName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
@Data
public class SimonDebtDTO {
    @Schema(name = "reference", description = "Número de referencia", type = "String", example = "1017000000202")
    @SerializedName("referencia")
    public String reference;

    @NotBlank(message = "operationType is required")
    @Schema(name = "operationType", description = "Tipo de operación", type = "Integer", example = "3")
    @SerializedName("tipo_operacion")
    public Integer operationType;

    @NotBlank(message = "channel is required")
    @Schema(name = "channel", description = "Canal", type = "Integer", example = "2")
    @SerializedName("canal")
    public Integer channel;

    @Schema(name = "invoice", description = "Número de factura", type = "Integer", example = "0")
    @SerializedName("factura")
    public Integer invoice;
}
