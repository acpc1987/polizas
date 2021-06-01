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

    private static final String COOD_SECCION = "codSecc";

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

        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        //VEHICULOS MOCK 1
        LinkedHashMap<String, String> vehiclePoliciesOne = new LinkedHashMap<>();
        vehiclePoliciesOne.put("codCia","3");
        vehiclePoliciesOne.put(COOD_SECCION,"1");
        vehiclePoliciesOne.put("nombreSecc","AUTOMOVILES");

        vehiclePoliciesOne.put("codRamo","250");
        vehiclePoliciesOne.put(COOD_SECCION,"1");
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
        vehiclePoliciesTwo.put(COOD_SECCION,"2");
        vehiclePoliciesTwo.put("nombreSecc","CAMIONES");

        vehiclePoliciesTwo.put("codRamo","250");
        vehiclePoliciesTwo.put(COOD_SECCION,"1");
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
        vehicleRisksTwo.put("linea","DUSTER DAKAR 2.0");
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

        //HEALTH MOCK 1
        LinkedHashMap<String, String> healthPoliciesOne = new LinkedHashMap<>();
        healthPoliciesOne.put("codCia","2");
        healthPoliciesOne.put(COOD_SECCION,"21");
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

        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        //VEHICULOS MOCK 2
        LinkedHashMap<String, String> vehiclePoliciesOneA = new LinkedHashMap<>();
        vehiclePoliciesOneA.put("codCia","3");
        vehiclePoliciesOneA.put(COOD_SECCION,"1");
        vehiclePoliciesOneA.put("nombreSecc","AUTOMOVILES");

        vehiclePoliciesOneA.put("codRamo","250");
        vehiclePoliciesOneA.put(COOD_SECCION,"1");
        vehiclePoliciesOneA.put("nombreProducto","NUEVO PRODUCTO AUTOMOVILES");
        vehiclePoliciesOneA.put("poliza","1004539301701");
        vehiclePoliciesOneA.put("numeroSecuenciaPoliza","1");
        vehiclePoliciesOneA.put("polizaAnterior","1");
        vehiclePoliciesOneA.put("fechaVencimiento","2021-05-27");
        vehiclePoliciesOneA.put("fechaVigencia","2020-09-21");
        vehiclePoliciesOneA.put("valorTotalAsegurado","1");
        vehiclePoliciesOneA.put("tipoCarnet","1");
        vehiclePoliciesOneA.put("endoso","3");
        vehiclePoliciesOneA.put("numeroRiesgo","1");


        LinkedHashMap<String, String> vehiclePoliciesTwoA = new LinkedHashMap<>();
        vehiclePoliciesTwoA.put("codCia","4");
        vehiclePoliciesTwoA.put(COOD_SECCION,"2");
        vehiclePoliciesTwoA.put("nombreSecc","CAMIONES");

        vehiclePoliciesTwoA.put("codRamo","250");
        vehiclePoliciesTwoA.put(COOD_SECCION,"1");
        vehiclePoliciesTwoA.put("nombreProducto","NUEVO PRODUCTO CAMIONES");
        vehiclePoliciesTwoA.put("poliza","1004539301701");
        vehiclePoliciesTwoA.put("numeroSecuenciaPoliza","1");
        vehiclePoliciesTwoA.put("polizaAnterior","1");
        vehiclePoliciesTwoA.put("fechaVencimiento","2021-11-21");
        vehiclePoliciesTwoA.put("fechaVigencia","2020-09-21");
        vehiclePoliciesTwoA.put("valorTotalAsegurado","1");
        vehiclePoliciesTwoA.put("tipoCarnet","1");
        vehiclePoliciesTwoA.put("endoso","3");
        vehiclePoliciesTwoA.put("numeroRiesgo","1");


        LinkedHashMap<String, String> vehiclePoliciesThreeA = new LinkedHashMap<>();
        vehiclePoliciesThreeA.put("codCia","4");
        vehiclePoliciesThreeA.put(COOD_SECCION,"2");
        vehiclePoliciesThreeA.put("nombreSecc","CAMIONES");

        vehiclePoliciesThreeA.put("codRamo","250");
        vehiclePoliciesThreeA.put(COOD_SECCION,"1");
        vehiclePoliciesThreeA.put("nombreProducto","NUEVO PRODUCTO CAMIONES");
        vehiclePoliciesThreeA.put("poliza","1004539301701");
        vehiclePoliciesThreeA.put("numeroSecuenciaPoliza","1");
        vehiclePoliciesThreeA.put("polizaAnterior","1");
        vehiclePoliciesThreeA.put("fechaVencimiento","2021-07-01");
        vehiclePoliciesThreeA.put("fechaVigencia","2020-09-21");
        vehiclePoliciesThreeA.put("valorTotalAsegurado","1");
        vehiclePoliciesThreeA.put("tipoCarnet","1");
        vehiclePoliciesThreeA.put("endoso","3");
        vehiclePoliciesThreeA.put("numeroRiesgo","1");


        List<LinkedHashMap<String, String>> vehiclePoliciesListOneA = new ArrayList<>();
        vehiclePoliciesListOneA.add(vehiclePoliciesOneA);

        List<LinkedHashMap<String, String>> vehiclePoliciesListTwoA = new ArrayList<>();
        vehiclePoliciesListTwoA.add(vehiclePoliciesTwoA);

        List<LinkedHashMap<String, String>> vehiclePoliciesListThreeA = new ArrayList<>();
        vehiclePoliciesListThreeA.add(vehiclePoliciesThreeA);

        LinkedHashMap<String, Object> vehicleRisksOneA = new LinkedHashMap<>();
        vehicleRisksOneA.put("nombreRiesgo","NDZ204");
        vehicleRisksOneA.put("aliasRiesgo","MI VEHICULOS BOLIVAR");
        vehicleRisksOneA.put("polizas",vehiclePoliciesListOneA);
        vehicleRisksOneA.put("marca","NISSAN");
        vehicleRisksOneA.put("linea","SENTRA");
        vehicleRisksOneA.put("modelo","2014");

        LinkedHashMap<String, Object> vehicleRisksTwoA = new LinkedHashMap<>();
        vehicleRisksTwoA.put("nombreRiesgo","FVW202");
        vehicleRisksTwoA.put("aliasRiesgo","VEHICULOS BOLIVAR");
        vehicleRisksTwoA.put("polizas",vehiclePoliciesListTwoA);
        vehicleRisksTwoA.put("marca","RENAULT");
        vehicleRisksTwoA.put("linea","DUSTER DAKAR 2.0");
        vehicleRisksTwoA.put("modelo","2021");

        LinkedHashMap<String, Object> vehicleRisksThreeA = new LinkedHashMap<>();
        vehicleRisksThreeA.put("nombreRiesgo","EMR901");
        vehicleRisksThreeA.put("aliasRiesgo","VEHICULOS BOLIVAR");
        vehicleRisksThreeA.put("polizas",vehiclePoliciesListThreeA);
        vehicleRisksThreeA.put("marca","TOYOTA");
        vehicleRisksThreeA.put("linea","PRADO");
        vehicleRisksThreeA.put("modelo","2015");

        List<LinkedHashMap<String, Object>> vehicleRisksListA = new ArrayList<>();
        vehicleRisksListA.add(vehicleRisksOneA);
        vehicleRisksListA.add(vehicleRisksTwoA);
        vehicleRisksListA.add(vehicleRisksThreeA);

        LinkedHashMap<String, Object> vehicleSubWorldOneA = new LinkedHashMap<>();
        vehicleSubWorldOneA.put("nombreSubMundo","VEHICULOS");
        vehicleSubWorldOneA.put("riesgos",vehicleRisksListA);

        List<LinkedHashMap<String, Object>> vehicleSubWorldsA = new ArrayList<>();
        vehicleSubWorldsA.add(vehicleSubWorldOneA);

        LinkedHashMap<String, Object> vehicleWorldA = new LinkedHashMap<>();
        vehicleWorldA.put("nombreMundo","VEHICULOS");
        vehicleWorldA.put("subMundos",vehicleSubWorldsA);
        //END VEHICULOS MOCK

        //HEALTH MOCK 2
        LinkedHashMap<String, String> healthPoliciesOneA = new LinkedHashMap<>();
        healthPoliciesOneA.put("codCia","2");
        healthPoliciesOneA.put("codSecc","21");
        healthPoliciesOneA.put("nombreSecc","GRUPO PLAN CRECIENTE");
        healthPoliciesOneA.put("codRamo", "719");
        healthPoliciesOneA.put("nombreProducto", "SEGURO COLECTIVO DE VIDA GRUPO");
        healthPoliciesOneA.put("rol", "1");
        healthPoliciesOneA.put("poliza", "2787093610202");
        healthPoliciesOneA.put("numeroSecuenciaPoliza", "");
        healthPoliciesOneA.put("polizaAnterior", "");
        healthPoliciesOneA.put("fechaVencimiento", "2010-09-01");
        healthPoliciesOneA.put("fechaVigencia","2009-09-01");
        healthPoliciesOneA.put("valorTotalAsegurado","140113080");
        healthPoliciesOneA.put("tipoCarnet","");
        healthPoliciesOneA.put("endoso","1");
        healthPoliciesOneA.put("numeroRiesgo","1");

        List<LinkedHashMap<String, String>> healthPoliciesListA = new ArrayList<>();
        healthPoliciesListA.add(healthPoliciesOneA);

        LinkedHashMap<String, Object> healthRisksA = new LinkedHashMap<>();
        healthRisksA.put("nombreRiesgo","GUZMAN VASQUEZ ANGELA MARCELA");
        healthRisksA.put("aliasRiesgo", "MI GRUPO - PLAN CRECIENTE -");
        healthRisksA.put("polizas", healthPoliciesListA);

        List<LinkedHashMap<String, Object>> healthRisksListA = new ArrayList<>();
        healthRisksListA.add(healthRisksA);

        LinkedHashMap<String, Object> healthSubWorldOneA = new LinkedHashMap<>();
        healthSubWorldOneA.put("nombreSubMundo","VIDA");
        healthSubWorldOneA.put("riesgos",healthRisksListA);

        List<LinkedHashMap<String, Object>> healthSubWorldsA = new ArrayList<>();
        healthSubWorldsA.add(healthSubWorldOneA);

        LinkedHashMap<String, Object> healthWorldA = new LinkedHashMap<>();
        healthWorldA.put("nombreMundo","SALUD-VIDA");
        healthWorldA.put("subMundos",healthSubWorldsA);

        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        //HEALTH MOCK 3
        LinkedHashMap<String, String> healthPoliciesOneEmpty = new LinkedHashMap<>();
        healthPoliciesOneEmpty.put("codCia","2");
        healthPoliciesOneEmpty.put("codSecc","21");
        healthPoliciesOneEmpty.put("nombreSecc","GRUPO PLAN CRECIENTE");
        healthPoliciesOneEmpty.put("codRamo", "719");
        healthPoliciesOneEmpty.put("nombreProducto", "SEGURO COLECTIVO DE VIDA GRUPO");
        healthPoliciesOneEmpty.put("rol", "1");
        healthPoliciesOneEmpty.put("poliza", "2787093610202");
        healthPoliciesOneEmpty.put("numeroSecuenciaPoliza", "");
        healthPoliciesOneEmpty.put("polizaAnterior", "");
        healthPoliciesOneEmpty.put("fechaVencimiento", "2010-09-01");
        healthPoliciesOneEmpty.put("fechaVigencia","2009-09-01");
        healthPoliciesOneEmpty.put("valorTotalAsegurado","140113080");
        healthPoliciesOneEmpty.put("tipoCarnet","");
        healthPoliciesOneEmpty.put("endoso","1");
        healthPoliciesOneEmpty.put("numeroRiesgo","1");

        List<LinkedHashMap<String, String>> healthPoliciesListEmpty = new ArrayList<>();
        healthPoliciesListEmpty.add(healthPoliciesOneEmpty);

        LinkedHashMap<String, Object> healthRisksEmpty = new LinkedHashMap<>();
        healthRisksEmpty.put("nombreRiesgo","GUZMAN VASQUEZ ANGELA MARCELA");
        healthRisksEmpty.put("aliasRiesgo", "MI GRUPO - PLAN CRECIENTE -");
        healthRisksEmpty.put("polizas", healthPoliciesListEmpty);

        List<LinkedHashMap<String, Object>> healthRisksListEmpty = new ArrayList<>();
        healthRisksListEmpty.add(healthRisksEmpty);

        LinkedHashMap<String, Object> healthSubWorldOneEmpty = new LinkedHashMap<>();
        healthSubWorldOneEmpty.put("nombreSubMundo","VIDA");
        healthSubWorldOneEmpty.put("riesgos",healthRisksListEmpty);

        List<LinkedHashMap<String, Object>> healthSubWorldsEmpty = new ArrayList<>();
        healthSubWorldsEmpty.add(healthSubWorldOneEmpty);

        LinkedHashMap<String, Object> healthWorldEmpty = new LinkedHashMap<>();
        healthWorldEmpty.put("nombreMundo","SALUD-VIDA");
        healthWorldEmpty.put("subMundos",healthSubWorldsEmpty);


        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


        ArrayList<LinkedHashMap<String, Object>> response = new ArrayList<>();

        switch (documentId){
            case "70253162":
                response.add(vehicleWorld);
                response.add(healthWorld);
                break;
            case "74187593":
                response.add(vehicleWorldA);
                response.add(healthWorldA);
                break;
            default:
                response.add(healthWorldEmpty);
        }

        responseDTO.setBody(response);

        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }
}