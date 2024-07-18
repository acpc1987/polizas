package com.segurosbolivar.polizas.domain.dto.model;

import lombok.Data;

@Data
public class SoatRequest {

    private String compania;
    private String endoso;
    private String numeroPoliza;
    private String ramo;
    private String riesgo;
    private String seccion;
    private String secuPoliza;
    private String tipoPoliza;
    private String usuario;
}
