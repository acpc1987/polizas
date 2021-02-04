package com.segurosbolivar.polizas.converter;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.segurosbolivar.common.enumerations.polizasTransationStatus;
import com.segurosbolivar.polizas.domain.dto.TransaccionCarritoDTO;
import com.segurosbolivar.polizas.domain.model.TransaccionCarrito;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.segurosbolivar.common.Constantespolizas;
import com.segurosbolivar.polizas.domain.dto.BasePaymentDTO;
import com.segurosbolivar.polizas.domain.dto.PlanDTO;
import com.segurosbolivar.polizas.domain.dto.ProductoDTO;
import com.segurosbolivar.polizas.domain.dto.BasePaymentDetailDTO;
import com.segurosbolivar.polizas.domain.model.Plan;
import com.segurosbolivar.polizas.domain.model.ProductoCarrito;
import com.segurosbolivar.polizas.domain.model.TipoUsuario;
import com.segurosbolivar.polizas.integration.payload.ProductAPIResponse;

public class PolizasConverter {

    private static final Logger logger = (Logger) LoggerFactory.getLogger(PolizasConverter.class);

}
