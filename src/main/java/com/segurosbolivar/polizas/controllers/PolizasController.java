package com.segurosbolivar.polizas.controllers;


import com.bolivar.error.handling.exception.BolivarBusinessException;
import com.segurosbolivar.PolizasServiceApplication;
import com.segurosbolivar.config.ErrorsCodeEnum;
import com.segurosbolivar.polizas.domain.dto.UserBasicInfoDTO;
import com.segurosbolivar.polizas.domain.dto.PolicyDTO;
import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import com.segurosbolivar.polizas.domain.dto.base.ErrorDTO;
import com.segurosbolivar.polizas.domain.dto.base.ResponseDTO;
import com.segurosbolivar.polizas.domain.dto.SimonDebtDTO;
import com.segurosbolivar.polizas.domain.dto.model.SoatRequest;
import com.segurosbolivar.polizas.services.PolizaWorldService;
import com.segurosbolivar.polizas.services.impl.ProfileServiceImpl;
import io.swagger.annotations.ApiOperation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Arrays;
import java.util.List;

/**
 * PolizasController <br>
 *
 * @author DREAMCODE <br>
 *
 * @date 27/05/2021
 * @version 1.0
 */
@CrossOrigin(origins = "*", allowedHeaders = "*", methods= {RequestMethod.GET,RequestMethod.POST,RequestMethod.DELETE,RequestMethod.OPTIONS,RequestMethod.HEAD,RequestMethod.PUT,RequestMethod.PATCH})
@RestController
@RequestMapping(PolizasServiceApplication.PATH_SERVICE)
public class PolizasController
{
    private static final Logger LOG = LogManager.getLogger(PolizasController.class);

    private static final String ERROR_BOLIVAR_CONMIGO_MESSAGE = "Error en el servicio PolizaWorldService: %s";
    private static final String ERROR_BOLIVAR_CONMIGO_FUTURE = "Error en el servicio Poliza futuras: %s";
    private static final String ERROR_BOLIVAR_CONMIGO_TRANVERSAL = "Error en el servicio Poliza transversal: %s";

    ProfileServiceImpl profileService;
    PolizaWorldService polizaWorldService;

    @Autowired
    public PolizasController(PolizaWorldService polizaWorldService, ProfileServiceImpl profileService){
        this.polizaWorldService = polizaWorldService;
        this.profileService     =  profileService;
    }

    @ApiOperation(value = "M\u00e9todo que retorna la inforamci\u00f3n de polizas de un usuario", response = ResponseEntity.class)
    @GetMapping(value = "consultaPolizasCliente", produces = {MediaType.APPLICATION_JSON_VALUE})
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public ResponseEntity<ResponseDTO<BaseDTO>> getPolizas(@RequestHeader(HttpHeaders.AUTHORIZATION) String token){
        LOG.info("Entró al controlador del servicio de consultar Polizas");
        try
        {
            UserBasicInfoDTO userBasicInfoDTO = profileService.getProfileInfoFromToken(token);
            return new ResponseEntity<>(polizaWorldService.getPolizasBolivarWorlds(userBasicInfoDTO.getDocumentType(), userBasicInfoDTO.getDocument()), HttpStatus.OK);
        }
        catch(Exception err)
        {
            LOG.error(String.format(ERROR_BOLIVAR_CONMIGO_MESSAGE, err));
            return new ResponseEntity<>(new ResponseDTO<>(Arrays.asList(new ErrorDTO(ErrorsCodeEnum.INTERNAL_SERVER_ERROR.getCode(), ErrorsCodeEnum.INTERNAL_SERVER_ERROR.getDescription())) ,
                    null, true), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @ApiOperation(value = "M\u00e9todo que retorna la inforamci\u00f3n de polizas futuras de un usuario", response = ResponseEntity.class)
    @GetMapping(value = "consultaPolizasFuture", produces = {MediaType.APPLICATION_JSON_VALUE})
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public ResponseEntity<ResponseDTO<BaseDTO>> getPolizasFuture(@RequestHeader(HttpHeaders.AUTHORIZATION) String token,
                                                                 @RequestParam(required = true) String fechaCorte) {
        LOG.info("Entró al controlador del servicio de consultar Polizas Futuras");
        try {
            UserBasicInfoDTO userBasicInfoDTO = profileService.getProfileInfoFromToken(token);
            return new ResponseEntity<>(polizaWorldService.getPolizasFuture(userBasicInfoDTO.getDocumentType(), userBasicInfoDTO.getDocument(), fechaCorte), HttpStatus.OK);
        } catch (Exception err) {
            LOG.error(String.format(ERROR_BOLIVAR_CONMIGO_FUTURE, err));
            return new ResponseEntity<>(new ResponseDTO<>(Arrays.asList(new ErrorDTO(ErrorsCodeEnum.INTERNAL_SERVER_ERROR.getCode(), ErrorsCodeEnum.INTERNAL_SERVER_ERROR.getDescription())),
                    null, true), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @ApiOperation(value = "Método que retorna la información de polizas de cliente V3", response = ResponseEntity.class)
    @GetMapping(value = "3/consultaPolizasCliente", produces = {MediaType.APPLICATION_JSON_VALUE})
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public ResponseEntity<ResponseDTO<BaseDTO>> getPolizasClienteV3(@RequestHeader(HttpHeaders.AUTHORIZATION) String token,
                                                                    @RequestParam(required = true) String fechaCorte) {
        LOG.info("Entró al controlador del servicio de consultar Polizas Cliente V3");
        try {
            UserBasicInfoDTO userBasicInfoDTO = profileService.getProfileInfoFromToken(token);
            return new ResponseEntity<>(polizaWorldService.getPolizasClienteV3(userBasicInfoDTO.getDocumentType(), userBasicInfoDTO.getDocument(), fechaCorte), HttpStatus.OK);
        } catch (Exception err) {
            LOG.error(String.format(ERROR_BOLIVAR_CONMIGO_TRANVERSAL, err));
            return new ResponseEntity<>(new ResponseDTO<>(Arrays.asList(new ErrorDTO(ErrorsCodeEnum.INTERNAL_SERVER_ERROR.getCode(), ErrorsCodeEnum.INTERNAL_SERVER_ERROR.getDescription())),
                    null, true), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @ApiOperation(value = "Metodo que obtiene la información de poliza en base 64 por compania, endoso, numeroPoliza, ramo, riesgo, seccion, secuPoliza, tipoPoliza, usuario", response = ResponseEntity.class)
    @PostMapping(value = "/getPolizaBase64ToPDF", produces = {MediaType.APPLICATION_JSON_VALUE})
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public ResponseEntity<String> getPolizaBase64ToPDF(@Valid @RequestBody SoatRequest soatRequest,
                                                      @RequestHeader(HttpHeaders.AUTHORIZATION) String token) throws BolivarBusinessException {

        LOG.info("Entró al controlador del servicio de descarga de PDF:");
        UserBasicInfoDTO userBasicInfoDTO = profileService.getProfileInfoFromToken(token);
        soatRequest.setUsuario(userBasicInfoDTO.document);

        return new ResponseEntity<>(polizaWorldService.getPolizasBase64ToPDF(soatRequest), HttpStatus.OK);
    }

    @ApiOperation(value = "Metodo para consultar la deuda de simón", response = ResponseEntity.class)
    @PostMapping(value = "/consultaDeudaSimon", produces = {MediaType.APPLICATION_JSON_VALUE})
    @ResponseBody
    public ResponseEntity<ResponseDTO<BaseDTO>> getDeudaSimon(@Valid @RequestBody SimonDebtDTO simonDebtDTO,
                                                              @RequestHeader(HttpHeaders.AUTHORIZATION) String token) throws BolivarBusinessException {

        LOG.info("Entró al controlador del servicio consultar deuda del cliente:");

        try {
            UserBasicInfoDTO userBasicInfoDTO = profileService.getProfileInfoFromToken(token);
            return new ResponseEntity<>(polizaWorldService.getDeudaSimon(userBasicInfoDTO, simonDebtDTO), HttpStatus.OK);
        } catch (Exception err) {
            LOG.error(String.format(ERROR_BOLIVAR_CONMIGO_TRANVERSAL, err));
            return new ResponseEntity<>(new ResponseDTO<>(List.of(new ErrorDTO(ErrorsCodeEnum.INTERNAL_SERVER_ERROR.getCode(), ErrorsCodeEnum.INTERNAL_SERVER_ERROR.getDescription())),
                    null, true), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}