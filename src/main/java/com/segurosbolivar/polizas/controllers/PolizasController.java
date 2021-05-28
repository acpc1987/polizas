package com.segurosbolivar.polizas.controllers;


import com.segurosbolivar.PolizasServiceApplication;
import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import com.segurosbolivar.polizas.domain.dto.base.ErrorDTO;
import com.segurosbolivar.polizas.domain.dto.base.ResponseDTO;
import com.segurosbolivar.polizas.services.PolizaWorldService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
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

    private static final Logger LOG = LoggerFactory.getLogger(PolizasController.class);

    private static final String ERROR_BOLIVAR_CONMIGO_MESSAGE = "Error en el servicio PolizaWorldService: %s";
    private static final String ERROR_BOLIVAR_CONMIGO_GENERAL = "Error en la petici\u00f3n de informaci\u00f3n de Polizas por usuario";


    PolizaWorldService polizaWorldService;

    @Autowired
    public PolizasController(PolizaWorldService polizaWorldService){
        this.polizaWorldService = polizaWorldService;
    }

    @GetMapping(value = "/info", produces = {MediaType.APPLICATION_JSON_VALUE})
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public ResponseEntity<ResponseDTO<BaseDTO>> getPolizas(@RequestParam String documentType, @RequestParam String documentId){
        try{

            return new ResponseEntity<>(polizaWorldService.getPolizasBolivarWorlds(documentType, documentId), HttpStatus.OK);
        }
        catch(Exception err)
        {
            LOG.error(String.format(ERROR_BOLIVAR_CONMIGO_MESSAGE, err));
            return new ResponseEntity<>(new ResponseDTO<>(Arrays.asList(new ErrorDTO(HttpStatus.INTERNAL_SERVER_ERROR.toString(), ERROR_BOLIVAR_CONMIGO_GENERAL)) ,
                    null, true), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping(value = {"consultaPolizasCliente/{documentType}/{documentId}"}, produces = {MediaType.APPLICATION_JSON_VALUE})
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public ResponseEntity<ResponseDTO<BaseDTO>> getPolizasMock(@PathVariable(value = "documentType")  String documentType, @PathVariable(value = "documentId")  String documentId){

        ResponseDTO responseDTO = new ResponseDTO<>();

        //VEHICULOS MOCK
        LinkedHashMap<String, String> vehiclePoliciesOne = new LinkedHashMap<>();
        vehiclePoliciesOne.put("codCia","3");
        vehiclePoliciesOne.put("codSecc","1");
        vehiclePoliciesOne.put("nombreSecc","AUTOMOVILES");

        vehiclePoliciesOne.put("codRamo","250");
        vehiclePoliciesOne.put("codSecc","1");
        vehiclePoliciesOne.put("nombreProducto","NUEVO PRODUCTO AUTOMOVILES");
        vehiclePoliciesOne.put("poliza","1004539301701");
        vehiclePoliciesOne.put("numeroSecuenciaPoliza","1");
        vehiclePoliciesOne.put("polizaAnterior","1");
        vehiclePoliciesOne.put("fechaVencimiento","2021-05-27");
        vehiclePoliciesOne.put("fechaVigencia","2020-09-21");
        vehiclePoliciesOne.put("valorTotalAsegurado","1");
        vehiclePoliciesOne.put("tipoCarnet","1");
        vehiclePoliciesOne.put("endoso","3");
        vehiclePoliciesOne.put("numeroRiesgo","1");


        LinkedHashMap<String, String> vehiclePoliciesTwo = new LinkedHashMap<>();
        vehiclePoliciesTwo.put("codCia","4");
        vehiclePoliciesTwo.put("codSecc","2");
        vehiclePoliciesTwo.put("nombreSecc","CAMIONES");

        vehiclePoliciesTwo.put("codRamo","250");
        vehiclePoliciesTwo.put("codSecc","1");
        vehiclePoliciesTwo.put("nombreProducto","NUEVO PRODUCTO CAMIONES");
        vehiclePoliciesTwo.put("poliza","1004539301701");
        vehiclePoliciesTwo.put("numeroSecuenciaPoliza","1");
        vehiclePoliciesTwo.put("polizaAnterior","1");
        vehiclePoliciesTwo.put("fechaVencimiento","2021-11-21");
        vehiclePoliciesTwo.put("fechaVigencia","2020-09-21");
        vehiclePoliciesTwo.put("valorTotalAsegurado","1");
        vehiclePoliciesTwo.put("tipoCarnet","1");
        vehiclePoliciesTwo.put("endoso","3");
        vehiclePoliciesTwo.put("numeroRiesgo","1");

        List<LinkedHashMap<String, String>> vehiclePoliciesListOne = new ArrayList<>();
        vehiclePoliciesListOne.add(vehiclePoliciesOne);

        List<LinkedHashMap<String, String>> vehiclePoliciesListTwo = new ArrayList<>();
        vehiclePoliciesListTwo.add(vehiclePoliciesTwo);

        LinkedHashMap<String, Object> vehicleRisksOne = new LinkedHashMap<>();
        vehicleRisksOne.put("nombreRiesgo","ZXU898");
        vehicleRisksOne.put("aliasRiesgo","MI VEHICULOS BOLIVAR");
        vehicleRisksOne.put("polizas",vehiclePoliciesListOne);
        vehicleRisksOne.put("marca","NISSAN");
        vehicleRisksOne.put("linea","SENTRA");
        vehicleRisksOne.put("modelo","2014");

        LinkedHashMap<String, Object> vehicleRisksTwo = new LinkedHashMap<>();
        vehicleRisksTwo.put("nombreRiesgo","FZW563");
        vehicleRisksTwo.put("aliasRiesgo","VEHICULOS BOLIVAR");
        vehicleRisksTwo.put("polizas",vehiclePoliciesListTwo);
        vehicleRisksTwo.put("marca","RENAULT");
        vehicleRisksTwo.put("linea","RENAULT DUSTER DAKAR 2.0");
        vehicleRisksTwo.put("modelo","2021");

        List<LinkedHashMap<String, Object>> vehicleRisksList = new ArrayList<>();
        vehicleRisksList.add(vehicleRisksOne);
        vehicleRisksList.add(vehicleRisksTwo);

        LinkedHashMap<String, Object> vehicleSubWorldOne = new LinkedHashMap<>();
        vehicleSubWorldOne.put("nombreSubMundo","VEHICULOS");
        vehicleSubWorldOne.put("riesgos",vehicleRisksList);

        List<LinkedHashMap<String, Object>> vehicleSubWorlds = new ArrayList<>();
        vehicleSubWorlds.add(vehicleSubWorldOne);

        LinkedHashMap<String, Object> vehicleWorld = new LinkedHashMap<>();
        vehicleWorld.put("nombreMundo","VEHICULOS");
        vehicleWorld.put("subMundos",vehicleSubWorlds);
        //END VEHICULOS MOCK

        //HEALTH MOCK
        LinkedHashMap<String, String> healthPoliciesOne = new LinkedHashMap<>();
        healthPoliciesOne.put("codCia","2");
        healthPoliciesOne.put("codSecc","21");
        healthPoliciesOne.put("nombreSecc","GRUPO PLAN CRECIENTE");
        healthPoliciesOne.put("codRamo", "719");
        healthPoliciesOne.put("nombreProducto", "SEGURO COLECTIVO DE VIDA GRUPO");
        healthPoliciesOne.put("rol", "1");
        healthPoliciesOne.put("poliza", "2787093610202");
        healthPoliciesOne.put("numeroSecuenciaPoliza", "");
        healthPoliciesOne.put("polizaAnterior", "");
        healthPoliciesOne.put("fechaVencimiento", "2010-09-01");
        healthPoliciesOne.put("fechaVigencia","2009-09-01");
        healthPoliciesOne.put("valorTotalAsegurado","140113080");
        healthPoliciesOne.put("tipoCarnet","");
        healthPoliciesOne.put("endoso","1");
        healthPoliciesOne.put("numeroRiesgo","1");

        List<LinkedHashMap<String, String>> healthPoliciesList = new ArrayList<>();
        healthPoliciesList.add(healthPoliciesOne);

        LinkedHashMap<String, Object> healthRisks = new LinkedHashMap<>();
        healthRisks.put("nombreRiesgo","GUZMAN VASQUEZ ANGELA MARCELA");
        healthRisks.put("aliasRiesgo", "MI GRUPO - PLAN CRECIENTE -");
        healthRisks.put("polizas", healthPoliciesList);

        List<LinkedHashMap<String, Object>> healthRisksList = new ArrayList<>();
        healthRisksList.add(healthRisks);

        LinkedHashMap<String, Object> healthSubWorldOne = new LinkedHashMap<>();
        healthSubWorldOne.put("nombreSubMundo","VIDA");
        healthSubWorldOne.put("riesgos",healthRisksList);

        List<LinkedHashMap<String, Object>> healthSubWorlds = new ArrayList<>();
        healthSubWorlds.add(healthSubWorldOne);

        LinkedHashMap<String, Object> healthWorld = new LinkedHashMap<>();
        healthWorld.put("nombreMundo","SALUD-VIDA");
        healthWorld.put("subMundos",healthSubWorlds);
        //END HEALTH MOCK


        ArrayList<LinkedHashMap<String, Object>> response = new ArrayList<>();
        response.add(vehicleWorld);
        response.add(healthWorld);

        responseDTO.setBody(response);

        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }
}