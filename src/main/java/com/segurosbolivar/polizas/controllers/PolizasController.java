package com.segurosbolivar.polizas.controllers;


import com.segurosbolivar.PolizasServiceApplication;
import com.segurosbolivar.config.ErrorsCodeEnum;
import com.segurosbolivar.polizas.domain.dto.UserBasicInfoDTO;
import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import com.segurosbolivar.polizas.domain.dto.base.ErrorDTO;
import com.segurosbolivar.polizas.domain.dto.base.ResponseDTO;
import com.segurosbolivar.polizas.services.PolizaWorldService;
import com.segurosbolivar.polizas.services.impl.ProfileServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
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

    @Autowired
    ProfileServiceImpl profileService;


    PolizaWorldService polizaWorldService;

    private static final String COD_SECCION    = "codSecc";
    private static final String COD_RAMO        = "codRamo";
    private static final String NOMBRE_SECC     = "nombreSecc";
    private static final String NOMBRE_PRODUCTO = "nombreProducto";
    private static final String COD_SIA         = "codCia";
    private static final String FECHA_VENCIMIENTO = "fechaVencimiento";
    private static final String FECHA_VIGENCIA = "fechaVigencia";

    private static final String NOMBRE_RIESGO = "nombreRiesgo";
    private static final String ALIAS_RIESGO  = "aliasRiesgo";
    private static final String POLIZAS = "polizas";
    private static final String MARCA = "marca";
    private static final String LINEA = "linea";
    private static final String MODELO = "modelo";

    private static final String NOMBRE_SUBMUNDO = "nombreSubMundo";
    private static final String NOMBRE_MUNDO = "nombreMundo";
    private static final String SUB_MUNDOS = "subMundos";
    private static final String RIESGOS = "riesgos";
    private static final String POLIZA = "poliza";

    private static final String NUM_SEC_POL =  "numeroSecuenciaPoliza";
    private static final String AUTOMOVILES =  "AUTOMOVILES";
    private static final String TIPO_CARNET = "tipoCarnet";
    private static final String POLIZA_ANTERIOR =  "polizaAnterior";
    private static final String VALOR_TOTAL_ASEGURADO = "valorTotalAsegurado";
    private static final String ENDOSO = "endoso";
    private static final String NUM_RIESGO = "numeroRiesgo";


    ////VALUES
    private static final String SALUD_VIDA = "SALUD-VIDA";
    private static final String CAMIONES = "CAMIONES";
    private static final String VEHICULOS = "VEHICULOS";

    private static final String VIDA = "VIDA";


    @Autowired
    public PolizasController(PolizaWorldService polizaWorldService, ProfileServiceImpl profileService){
        this.polizaWorldService = polizaWorldService;
        this.profileService     =  profileService;
    }

    @GetMapping(value = "consultaPolizasCliente/{documentType}/{documentId}", produces = {MediaType.APPLICATION_JSON_VALUE})
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public ResponseEntity<ResponseDTO<BaseDTO>> getPolizas(@PathVariable(value = "documentType")  String documentType, @PathVariable(value = "documentId") String documentId, @RequestHeader(HttpHeaders.AUTHORIZATION) String token){
        LOG.info("PolizasController URL   ".concat(token));
        System.out.println("PolizasController TOKEN ".concat(token));
        try
        {
            UserBasicInfoDTO userBasicInfoDTO = profileService.getProfileInfoFromToken(token);
            return new ResponseEntity<>(polizaWorldService.getPolizasBolivarWorlds(userBasicInfoDTO.getDocumentType(), userBasicInfoDTO.getDocument()), HttpStatus.OK);
        }
        catch(Exception err)
        {
            LOG.error(String.format(ERROR_BOLIVAR_CONMIGO_MESSAGE, err));
            err.printStackTrace();
            return new ResponseEntity<>(new ResponseDTO<>(Arrays.asList(new ErrorDTO(ErrorsCodeEnum.INTERNAL_SERVER_ERROR.getCode(), ErrorsCodeEnum.INTERNAL_SERVER_ERROR.getDescription())) ,
                    null, true), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping(value = {"info/{documentType}/{documentId}"}, produces = {MediaType.APPLICATION_JSON_VALUE})
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public ResponseEntity<ResponseDTO<BaseDTO>> getPolizasMock(@PathVariable(value = "documentType")  String documentType,
                                                               @PathVariable(value = "documentId")  String documentId,
                                                               @RequestHeader(HttpHeaders.AUTHORIZATION) String token)
    {
        ResponseDTO responseDTO = new ResponseDTO<>();

        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        //VEHICULOS MOCK 1
        LinkedHashMap<String, String> vehiclePoliciesOne = new LinkedHashMap<>();
        vehiclePoliciesOne.put(COD_SIA,"3");
        vehiclePoliciesOne.put(COD_SECCION,"1");
        vehiclePoliciesOne.put(NOMBRE_SECC,AUTOMOVILES);

        vehiclePoliciesOne.put(COD_RAMO,"250");
        vehiclePoliciesOne.put(NOMBRE_PRODUCTO,"NUEVO PRODUCTO AUTOMOVILES");
        vehiclePoliciesOne.put(POLIZA,"1004539301701");
        vehiclePoliciesOne.put(POLIZA_ANTERIOR,"1");
        vehiclePoliciesOne.put(FECHA_VENCIMIENTO,"2021-05-27");
        vehiclePoliciesOne.put(FECHA_VIGENCIA,"2020-09-21");
        vehiclePoliciesOne.put(VALOR_TOTAL_ASEGURADO,"1");
        vehiclePoliciesOne.put(TIPO_CARNET,"1");
        vehiclePoliciesOne.put(ENDOSO,"3");
        vehiclePoliciesOne.put(NUM_RIESGO,"1");


        LinkedHashMap<String, String> vehiclePoliciesTwo = new LinkedHashMap<>();
        vehiclePoliciesTwo.put(COD_SIA,"4");
        vehiclePoliciesTwo.put(COD_SECCION,"2");
        vehiclePoliciesTwo.put(NOMBRE_SECC,CAMIONES);

        vehiclePoliciesTwo.put(COD_RAMO,"250");
        vehiclePoliciesTwo.put(NOMBRE_PRODUCTO,"NUEVO PRODUCTO CAMIONES");
        vehiclePoliciesTwo.put(POLIZA,"1004539301701");
        vehiclePoliciesTwo.put(NUM_SEC_POL,"1");
        vehiclePoliciesTwo.put(POLIZA_ANTERIOR,"1");
        vehiclePoliciesTwo.put(FECHA_VENCIMIENTO,"2021-11-21");
        vehiclePoliciesTwo.put(FECHA_VIGENCIA,"2020-09-21");
        vehiclePoliciesTwo.put(VALOR_TOTAL_ASEGURADO,"1");
        vehiclePoliciesTwo.put(TIPO_CARNET,"1");
        vehiclePoliciesTwo.put(ENDOSO,"3");
        vehiclePoliciesTwo.put(NUM_RIESGO,"1");

        List<LinkedHashMap<String, String>> vehiclePoliciesListOne = new ArrayList<>();
        vehiclePoliciesListOne.add(vehiclePoliciesOne);

        List<LinkedHashMap<String, String>> vehiclePoliciesListTwo = new ArrayList<>();
        vehiclePoliciesListTwo.add(vehiclePoliciesTwo);

        LinkedHashMap<String, Object> vehicleRisksOne = new LinkedHashMap<>();
        vehicleRisksOne.put(NOMBRE_RIESGO,"ZXU898");
        vehicleRisksOne.put(ALIAS_RIESGO,"MI VEHICULOS BOLIVAR");
        vehicleRisksOne.put(POLIZAS,vehiclePoliciesListOne);
        vehicleRisksOne.put(MARCA,"NISSAN");
        vehicleRisksOne.put(LINEA,"MARCH");
        vehicleRisksOne.put(MODELO,"2014");

        LinkedHashMap<String, Object> vehicleRisksTwo = new LinkedHashMap<>();
        vehicleRisksTwo.put(NOMBRE_RIESGO,"FZW563");
        vehicleRisksTwo.put(ALIAS_RIESGO,"VEHICULOS BOLIVAR");
        vehicleRisksTwo.put(POLIZAS,vehiclePoliciesListTwo);
        vehicleRisksTwo.put(MARCA,"RENAULT");
        vehicleRisksTwo.put(LINEA,"DUSTER DAKAR 1.6");
        vehicleRisksTwo.put(MODELO,"2021");

        List<LinkedHashMap<String, Object>> vehicleRisksList = new ArrayList<>();
        vehicleRisksList.add(vehicleRisksOne);
        vehicleRisksList.add(vehicleRisksTwo);

        LinkedHashMap<String, Object> vehicleSubWorldOne = new LinkedHashMap<>();
        vehicleSubWorldOne.put(NOMBRE_SUBMUNDO,VEHICULOS);
        vehicleSubWorldOne.put(RIESGOS,vehicleRisksList);

        List<LinkedHashMap<String, Object>> vehicleSubWorlds = new ArrayList<>();
        vehicleSubWorlds.add(vehicleSubWorldOne);

        LinkedHashMap<String, Object> vehicleWorld = new LinkedHashMap<>();
        vehicleWorld.put(NOMBRE_MUNDO,VEHICULOS);
        vehicleWorld.put(SUB_MUNDOS,vehicleSubWorlds);
        //END VEHICULOS MOCK

        //HEALTH MOCK 1
        LinkedHashMap<String, String> healthPoliciesOne = new LinkedHashMap<>();
        healthPoliciesOne.put(COD_SIA,"2");
        healthPoliciesOne.put(COD_SECCION,"21");
        healthPoliciesOne.put(NOMBRE_SECC,"GRUPO PLAN CRECIENTE");
        healthPoliciesOne.put(COD_RAMO, "719");
        healthPoliciesOne.put(NOMBRE_PRODUCTO, "SEGURO COLECTIVO DE VIDA");
        healthPoliciesOne.put("rol", "1");
        healthPoliciesOne.put(POLIZA, "2787093610202");
        healthPoliciesOne.put(NUM_SEC_POL, "");
        healthPoliciesOne.put(POLIZA_ANTERIOR, "");
        healthPoliciesOne.put(FECHA_VENCIMIENTO, "2010-09-01");
        healthPoliciesOne.put(FECHA_VIGENCIA,"2009-09-01");
        healthPoliciesOne.put(VALOR_TOTAL_ASEGURADO,"140113080");
        healthPoliciesOne.put(TIPO_CARNET,"");
        healthPoliciesOne.put(ENDOSO,"1");
        healthPoliciesOne.put(NUM_RIESGO,"1");

        List<LinkedHashMap<String, String>> healthPoliciesList = new ArrayList<>();
        healthPoliciesList.add(healthPoliciesOne);

        LinkedHashMap<String, Object> healthRisks = new LinkedHashMap<>();
        healthRisks.put(NOMBRE_RIESGO,"GUZMAN VASQUEZ ANGELA MARCELA");
        healthRisks.put(ALIAS_RIESGO, "MI GRUPO -- PLAN BASICO -");
        healthRisks.put(POLIZAS, healthPoliciesList);

        List<LinkedHashMap<String, Object>> healthRisksList = new ArrayList<>();
        healthRisksList.add(healthRisks);

        LinkedHashMap<String, Object> healthSubWorldOne = new LinkedHashMap<>();
        healthSubWorldOne.put(NOMBRE_SUBMUNDO,VIDA);
        healthSubWorldOne.put(RIESGOS,healthRisksList);

        List<LinkedHashMap<String, Object>> healthSubWorlds = new ArrayList<>();
        healthSubWorlds.add(healthSubWorldOne);

        LinkedHashMap<String, Object> healthWorld = new LinkedHashMap<>();
        healthWorld.put(NOMBRE_MUNDO,SALUD_VIDA);
        healthWorld.put(SUB_MUNDOS,healthSubWorlds);
        //END HEALTH MOCK

        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        //VEHICULOS MOCK 2
        LinkedHashMap<String, String> vehiclePoliciesOneA = new LinkedHashMap<>();
        vehiclePoliciesOneA.put(COD_SIA,"3");
        vehiclePoliciesOneA.put(COD_SECCION,"1");
        vehiclePoliciesOneA.put(NOMBRE_SECC,AUTOMOVILES);

        vehiclePoliciesOneA.put(COD_RAMO,"250");
        vehiclePoliciesOneA.put(NOMBRE_PRODUCTO,"NUEVO PRODUCTO - AUTOMOVILES");
        vehiclePoliciesOneA.put(POLIZA,"1004539301701");
        vehiclePoliciesOneA.put(POLIZA_ANTERIOR,"1");
        vehiclePoliciesOneA.put(FECHA_VENCIMIENTO,"2021-05-27");
        vehiclePoliciesOneA.put(FECHA_VIGENCIA,"2020-09-21");
        vehiclePoliciesOneA.put(VALOR_TOTAL_ASEGURADO,"1");
        vehiclePoliciesOneA.put(TIPO_CARNET,"1");
        vehiclePoliciesOneA.put(ENDOSO,"3");
        vehiclePoliciesOneA.put(NUM_RIESGO,"1");


        LinkedHashMap<String, String> vehiclePoliciesTwoA = new LinkedHashMap<>();
        vehiclePoliciesTwoA.put(COD_SIA,"4");
        vehiclePoliciesTwoA.put(COD_SECCION,"2");
        vehiclePoliciesTwoA.put(NOMBRE_SECC,CAMIONES);

        vehiclePoliciesTwoA.put(COD_RAMO,"250");
        vehiclePoliciesTwoA.put(NOMBRE_PRODUCTO,"NUEVO PRODUCTO - CAMIONES");
        vehiclePoliciesTwoA.put(POLIZA,"1004539301701");
        vehiclePoliciesTwoA.put(POLIZA_ANTERIOR,"1");
        vehiclePoliciesTwoA.put(FECHA_VENCIMIENTO,"2021-11-21");
        vehiclePoliciesTwoA.put(FECHA_VIGENCIA,"2020-09-21");
        vehiclePoliciesTwoA.put(VALOR_TOTAL_ASEGURADO,"1");
        vehiclePoliciesTwoA.put(TIPO_CARNET,"1");
        vehiclePoliciesTwoA.put(ENDOSO,"3");
        vehiclePoliciesTwoA.put(NUM_RIESGO,"1");


        LinkedHashMap<String, String> vehiclePoliciesThreeA = new LinkedHashMap<>();
        vehiclePoliciesThreeA.put(COD_SIA,"4");
        vehiclePoliciesThreeA.put(COD_SECCION,"2");
        vehiclePoliciesThreeA.put(NOMBRE_SECC,CAMIONES);

        vehiclePoliciesThreeA.put(COD_RAMO,"250");
        vehiclePoliciesThreeA.put(NOMBRE_PRODUCTO,"NUEVO PRODUCTO CAMIONES");
        vehiclePoliciesThreeA.put(POLIZA,"1004539301701");
        vehiclePoliciesThreeA.put(POLIZA_ANTERIOR,"1");
        vehiclePoliciesThreeA.put(FECHA_VENCIMIENTO,"2021-07-01");
        vehiclePoliciesThreeA.put(FECHA_VIGENCIA,"2020-09-21");
        vehiclePoliciesThreeA.put(VALOR_TOTAL_ASEGURADO,"1");
        vehiclePoliciesThreeA.put(TIPO_CARNET,"1");
        vehiclePoliciesThreeA.put(ENDOSO,"3");
        vehiclePoliciesThreeA.put(NUM_RIESGO,"1");


        List<LinkedHashMap<String, String>> vehiclePoliciesListOneA = new ArrayList<>();
        vehiclePoliciesListOneA.add(vehiclePoliciesOneA);

        List<LinkedHashMap<String, String>> vehiclePoliciesListTwoA = new ArrayList<>();
        vehiclePoliciesListTwoA.add(vehiclePoliciesTwoA);

        List<LinkedHashMap<String, String>> vehiclePoliciesListThreeA = new ArrayList<>();
        vehiclePoliciesListThreeA.add(vehiclePoliciesThreeA);

        LinkedHashMap<String, Object> vehicleRisksOneA = new LinkedHashMap<>();
        vehicleRisksOneA.put(NOMBRE_RIESGO,"NDZ204");
        vehicleRisksOneA.put(ALIAS_RIESGO,"MI VEHICULOS BOLIVAR");
        vehicleRisksOneA.put(POLIZAS,vehiclePoliciesListOneA);
        vehicleRisksOneA.put(MARCA,"NISSAN");
        vehicleRisksOneA.put(LINEA,"SENTRA");
        vehicleRisksOneA.put(MODELO,"2014");

        LinkedHashMap<String, Object> vehicleRisksTwoA = new LinkedHashMap<>();
        vehicleRisksTwoA.put(NOMBRE_RIESGO,"FVW202");
        vehicleRisksTwoA.put(ALIAS_RIESGO,"VEHICULOS BOLIVAR");
        vehicleRisksTwoA.put(POLIZAS,vehiclePoliciesListTwoA);
        vehicleRisksTwoA.put(MARCA,"RENAULT");
        vehicleRisksTwoA.put(LINEA,"DUSTER DAKAR 2.0");
        vehicleRisksTwoA.put(MODELO,"2021");

        LinkedHashMap<String, Object> vehicleRisksThreeA = new LinkedHashMap<>();
        vehicleRisksThreeA.put(NOMBRE_RIESGO,"EMR901");
        vehicleRisksThreeA.put(ALIAS_RIESGO,"VEHICULOS BOLIVAR");
        vehicleRisksThreeA.put(POLIZAS,vehiclePoliciesListThreeA);
        vehicleRisksThreeA.put(MARCA,"TOYOTA");
        vehicleRisksThreeA.put(LINEA,"PRADO");
        vehicleRisksThreeA.put(MODELO,"2015");

        List<LinkedHashMap<String, Object>> vehicleRisksListA = new ArrayList<>();
        vehicleRisksListA.add(vehicleRisksOneA);
        vehicleRisksListA.add(vehicleRisksTwoA);
        vehicleRisksListA.add(vehicleRisksThreeA);

        LinkedHashMap<String, Object> vehicleSubWorldOneA = new LinkedHashMap<>();
        vehicleSubWorldOneA.put(NOMBRE_SUBMUNDO,VEHICULOS);
        vehicleSubWorldOneA.put(RIESGOS,vehicleRisksListA);

        List<LinkedHashMap<String, Object>> vehicleSubWorldsA = new ArrayList<>();
        vehicleSubWorldsA.add(vehicleSubWorldOneA);

        LinkedHashMap<String, Object> vehicleWorldA = new LinkedHashMap<>();
        vehicleWorldA.put(NOMBRE_MUNDO,VEHICULOS);
        vehicleWorldA.put(SUB_MUNDOS,vehicleSubWorldsA);
        //END VEHICULOS MOCK

        //HEALTH MOCK 2
        LinkedHashMap<String, String> healthPoliciesOneA = new LinkedHashMap<>();
        healthPoliciesOneA.put(COD_SIA,"2");
        healthPoliciesOneA.put(COD_SECCION,"21");
        healthPoliciesOneA.put(NOMBRE_SECC,"GRUPO PLAN - CRECIENTE");
        healthPoliciesOneA.put(COD_RAMO, "719");
        healthPoliciesOneA.put(NOMBRE_PRODUCTO, "SEGURO DE VIDA - INDIVIDUAL");
        healthPoliciesOneA.put("rol", "1");
        healthPoliciesOneA.put(POLIZA, "2787093610202");
        healthPoliciesOneA.put(POLIZA_ANTERIOR, "");
        healthPoliciesOneA.put(FECHA_VENCIMIENTO, "2010-09-01");
        healthPoliciesOneA.put(FECHA_VIGENCIA,"2009-09-01");
        healthPoliciesOneA.put(VALOR_TOTAL_ASEGURADO,"140113080");
        healthPoliciesOneA.put(TIPO_CARNET,"");
        healthPoliciesOneA.put(ENDOSO,"1");
        healthPoliciesOneA.put(NUM_RIESGO,"1");

        List<LinkedHashMap<String, String>> healthPoliciesListA = new ArrayList<>();
        healthPoliciesListA.add(healthPoliciesOneA);

        LinkedHashMap<String, Object> healthRisksA = new LinkedHashMap<>();
        healthRisksA.put(NOMBRE_RIESGO,"GUZMAN VASQUEZ ANGELA MARCELA");
        healthRisksA.put(ALIAS_RIESGO, "MI GRUPO - PLAN CRECIENTE");
        healthRisksA.put(POLIZAS, healthPoliciesListA);

        List<LinkedHashMap<String, Object>> healthRisksListA = new ArrayList<>();
        healthRisksListA.add(healthRisksA);

        LinkedHashMap<String, Object> healthSubWorldOneA = new LinkedHashMap<>();
        healthSubWorldOneA.put(NOMBRE_SUBMUNDO,VIDA);
        healthSubWorldOneA.put(RIESGOS,healthRisksListA);

        List<LinkedHashMap<String, Object>> healthSubWorldsA = new ArrayList<>();
        healthSubWorldsA.add(healthSubWorldOneA);

        LinkedHashMap<String, Object> healthWorldA = new LinkedHashMap<>();
        healthWorldA.put(NOMBRE_MUNDO,SALUD_VIDA);
        healthWorldA.put(SUB_MUNDOS,healthSubWorldsA);

        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        //HEALTH MOCK 3
        LinkedHashMap<String, String> healthPoliciesOneEmpty = new LinkedHashMap<>();
        healthPoliciesOneEmpty.put(COD_SIA,"2");
        healthPoliciesOneEmpty.put(COD_SECCION,"21");
        healthPoliciesOneEmpty.put(NOMBRE_SECC,"GRUPO PLAN - CRECIENTE");
        healthPoliciesOneEmpty.put(COD_RAMO, "719");
        healthPoliciesOneEmpty.put(NOMBRE_PRODUCTO, "SEGURO - COLECTIVO DE VIDA GRUPO");
        healthPoliciesOneEmpty.put("rol", "1");
        healthPoliciesOneEmpty.put(POLIZA, "2787093610202");
        healthPoliciesOneEmpty.put(NUM_SEC_POL, "");
        healthPoliciesOneEmpty.put(POLIZA_ANTERIOR, "");
        healthPoliciesOneEmpty.put(FECHA_VENCIMIENTO, "2010-09-01");
        healthPoliciesOneEmpty.put(FECHA_VIGENCIA,"2009-09-01");
        healthPoliciesOneEmpty.put(VALOR_TOTAL_ASEGURADO,"140113080");
        healthPoliciesOneEmpty.put(TIPO_CARNET,"");
        healthPoliciesOneEmpty.put(ENDOSO,"1");
        healthPoliciesOneEmpty.put(NUM_RIESGO,"1");

        List<LinkedHashMap<String, String>> healthPoliciesListEmpty = new ArrayList<>();
        healthPoliciesListEmpty.add(healthPoliciesOneEmpty);

        LinkedHashMap<String, Object> healthRisksEmpty = new LinkedHashMap<>();
        healthRisksEmpty.put(NOMBRE_RIESGO,"GUZMAN VASQUEZ ANGELA MARCELA");
        healthRisksEmpty.put(ALIAS_RIESGO, "GRUPO - PLAN CRECIENTE -");
        healthRisksEmpty.put(POLIZAS, healthPoliciesListEmpty);

        List<LinkedHashMap<String, Object>> healthRisksListEmpty = new ArrayList<>();
        healthRisksListEmpty.add(healthRisksEmpty);

        LinkedHashMap<String, Object> healthSubWorldOneEmpty = new LinkedHashMap<>();
        healthSubWorldOneEmpty.put(NOMBRE_SUBMUNDO,VIDA);
        healthSubWorldOneEmpty.put(RIESGOS,healthRisksListEmpty);

        List<LinkedHashMap<String, Object>> healthSubWorldsEmpty = new ArrayList<>();
        healthSubWorldsEmpty.add(healthSubWorldOneEmpty);

        LinkedHashMap<String, Object> healthWorldEmpty = new LinkedHashMap<>();
        healthWorldEmpty.put(NOMBRE_MUNDO,SALUD_VIDA);
        healthWorldEmpty.put(SUB_MUNDOS,healthSubWorldsEmpty);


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