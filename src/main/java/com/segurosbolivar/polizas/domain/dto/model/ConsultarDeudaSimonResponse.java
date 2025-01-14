package com.segurosbolivar.polizas.domain.dto.model;

import com.segurosbolivar.polizas.domain.dto.DebtDTO;
import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

@Builder
@Data
@Schema(name = "ConsultaDeudaSimonResponse")
public class ConsultarDeudaSimonResponse extends BaseDTO {
    //@NotNull(message = "debts is required")
    @Schema(name = "debts", description = "Lista de deudas", type = "List<DebtDto>")
    private List<DebtDTO> debts;
}