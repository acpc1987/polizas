package com.segurosbolivar.polizas.domain.dto;

import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@Builder
@Data
@Schema(name = "InvoiceDetailTypeDTO")
public class InvoiceDetailTypeDTO extends BaseDTO {
    @NotBlank(message = "reference is required")
    @Schema(name = "reference", description = "Referencia", type = "String", example = "1004539320901")
    private String reference;

    @NotBlank(message = "branchCode is required")
    @Schema(name = "branchCode", description = "Código de ramo", type = "Integer", example = "123")
    private Integer branchCode;

    @NotBlank(message = "invoice is required")
    @Schema(name = "invoice", description = "Número de factura", type = "Integer", example = "1")
    private Integer invoice;

    @NotBlank(message = "policySequenceNumber is required")
    @Schema(name = "policySequenceNumber", description = "Número de secuencia de póliza", type = "String", example = "29861331991")
    private String policySequenceNumber;

    @Schema(name = "documentType", description = "Tipo de documento", type = "String", example = "CC")
    private String documentType;

    @Schema(name = "identificationNumber", description = "Número de identificación", type = "String", example = "123456789")
    private String identificationNumber;

    @Schema(name = "productCode", description = "Código del producto", type = "Integer", example = "789")
    private Integer productCode;

    @Schema(name = "collectionCode", description = "Código de cobro", type = "String", example = "CC")
    private String collectionCode;

    @Schema(name = "keyManager", description = "Clave gestor", type = "Integer", example = "101")
    private Integer keyManager;

    @Schema(name = "installmentNumber", description = "Número de cuota", type = "Integer", example = "1")
    private Integer installmentNumber;

    @Schema(name = "year", description = "Anualidad", type = "Long", example = "1")
    private Long year;

    @Schema(name = "sectionCode", description = "Código sección", type = "Integer", example = "123")
    private Integer sectionCode;

    @Schema(name = "policyNumber", description = "Número de póliza", type = "String", example = "1004539320901")
    private String policyNumber;

    @Schema(name = "endNumber", description = "Número de endoso", type = "Integer", example = "1")
    private Integer endNumber;

    @Schema(name = "policyPseNumber", description = "Numero de póliza - referencia", type = "String", example = "1004539320901")
    private String policyPseNumber;

    @Schema(name = "facConsecutive", description = "Consecutivo de factura", type = "Integer", example = "1")
    private Integer facConsecutive;

    @Schema(name = "currencyCode", description = "Código de moneda", type = "Integer", example = "1")
    private Integer currencyCode;

    @Schema(name = "tc", description = "Tipo de cambio", type = "BigDecimal", example = "1")
    private BigDecimal tc;

    @Schema(name = "productName", description = "Nombre del producto", type = "String", example = "SEGURO TRANQUILIDAD HIJOS")
    private String productName;

    @Schema(name = "debtValue", description = "Valor de la deuda", type = "BigDecimal", example = "1000.50")
    private BigDecimal debtValue;

    @Schema(name = "premiumAmount", description = "Monto de la prima", type = "BigDecimal", example = "200.00")
    private BigDecimal premiumAmount;

    @Schema(name = "localCurrencyAmount", description = "Monto en moneda local", type = "BigDecimal", example = "1500.00")
    private BigDecimal localCurrencyAmount;

    @Schema(name = "localCurrencyTaxesAmount", description = "Monto de impuestos en moneda local", type = "BigDecimal", example = "50.00")
    private BigDecimal localCurrencyTaxesAmount;

    @Schema(name = "taxDetailBase", description = "Base imponible de impuestos", type = "BigDecimal", example = "1000.00")
    private BigDecimal taxDetailBase;

    @Schema(name = "companyCode", description = "Código de la empresa", type = "Integer", example = "2")
    private Integer companyCode;

    @Schema(name = "companyName", description = "Nombre de la empresa", type = "String", example = "COMPANIA SEGUROS BOLIVAR S.A.")
    private String companyName;

    @Schema(name = "companyNit", description = "NIT de la empresa", type = "String", example = "8600025032")
    private String companyNit;

    @Schema(name = "validityDate", description = "Fecha de vigencia", type = "Date", example = "2023-07-31")
    private LocalDate validityDate;

    @Schema(name = "dueDate", description = "Fecha de vencimiento", type = "Date", example = "2023-07-31")
    private LocalDate dueDate;

    @Schema(name = "equipmentDate", description = "Fecha del equipo", type = "Date", example = "2023-07-31")
    private LocalDate equipmentDate;
}