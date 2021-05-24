package com.segurosbolivar.polizas.controllers;


import com.segurosbolivar.PolizasServiceApplication;
import com.segurosbolivar.common.ErrorResponse;
import com.segurosbolivar.common.enumerations.ResponseType;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@CrossOrigin(origins = "*", allowedHeaders = "*", methods= {RequestMethod.GET,RequestMethod.POST,RequestMethod.DELETE,RequestMethod.OPTIONS,RequestMethod.HEAD,RequestMethod.PUT,RequestMethod.PATCH})
@RestController
@RequestMapping(PolizasServiceApplication.PATH_SERVICE)
public class PolizasController {

    private static final Logger LOG = LoggerFactory.getLogger(PolizasController.class);


}