package com.segurosbolivar.polizas.controllers;

import com.segurosbolivar.polizas.services.TransaccionCarritoService;
import com.segurosbolivar.polizas.services.polizasSynchronizeService;
import com.segurosbolivar.polizas.services.polizasService;
import com.segurosbolivar.polizas.services.NotificacionesService;
import com.segurosbolivar.polizas.services.PortafolioProductosUsuarioService;
import com.segurosbolivar.polizas.services.ProductoCarritoService;
import com.segurosbolivar.polizas.services.PlanService;
import com.segurosbolivar.common.ErrorResponse;
import com.segurosbolivar.common.enumerations.ResponseType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.segurosbolivar.polizasServiceApplication;
import com.segurosbolivar.common.Api;
import com.segurosbolivar.common.Constantespolizas;
import com.segurosbolivar.polizas.controllers.payload.BasePaymentAPIResponse;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;

@CrossOrigin(origins = "*", allowedHeaders = "*", methods= {RequestMethod.GET,RequestMethod.POST,RequestMethod.DELETE,RequestMethod.OPTIONS,RequestMethod.HEAD,RequestMethod.PUT,RequestMethod.PATCH})
@RestController
@RequestMapping(ProfileServiceApplication.PATH_SERVICE)
public class PolizasController {
}