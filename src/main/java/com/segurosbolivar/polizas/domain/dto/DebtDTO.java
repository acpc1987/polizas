package com.segurosbolivar.polizas.domain.dto;

import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

@Builder
@Data
@Schema(name = "DebtDTO")
public class DebtDTO extends BaseDTO {
    @NotBlank(message = "branchCode is required")
    @Schema(name = "branchCode", description = "Ramo", type = "Integer", example = "123")
    private Integer branchCode;

    @NotBlank(message = "reference is required")
    @Schema(name = "reference", description = "Referencia", type = "String", example = "1004539320901")
    private String reference;

    @NotBlank(message = "policySequenceNumber is required")
    @Schema(name = "policySequenceNumber", description = "Número de secuencia de póliza", type = "String", example = "29861331991")
    private String policySequenceNumber;

    @Schema(name = "productDescription", description = "Descripción del producto", type = "String", example = "Póliza - SEGURO TRANQUILIDAD HIJOS")
    private String productDescription;

    @Schema(name = "paymentType", description = "Tipo de pago", type = "String", example = "D")
    private String paymentType;

    @Schema(name = "quotationMark", description = "Marca cotizacion", type = "String", example = "C")
    private String quotationMark;

    @Schema(name = "lifeSavingsMark", description = "Marca vida ahorro", type = "String", example = "N")
    private String lifeSavingsMark;

    @NotNull(message = "invoiceDetailType is required")
    @Schema(name = "invoiceDetailType", description = "Lista del detalle de las facturas")
    private List<InvoiceDetailTypeDTO> invoiceDetailType;
}