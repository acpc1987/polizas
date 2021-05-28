package com.segurosbolivar.polizas.services.impl;

import com.segurosbolivar.polizas.domain.dto.base.ResponseDTO;
import com.segurosbolivar.polizas.services.PolizaWorldService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/**
 * PolizaWorldServiceImpl <br>
 *
 * @author DREAMCODE <br>
 *
 * @date 27/05/2021
 * @version 1.0
 */
@Service
public class PolizaWorldServiceImpl implements PolizaWorldService
{
    private static final String MIME_TYPE  = "application/json";
    @Value("${polizasServiceUrl}")
    private String endPointPolizas;
    @Value("${vehiculoServiceUrl}")
    private String endPointPlates;

    @Value("${polizasServiceUrlApiKey}")
    private String endPointPolizasApiKey;
    @Value("${vehiculoServiceUrlApiKey}")
    private String endPointPlatesApiKey;



    private static final String MOBILITY_WORLD      = "VEHICULOS";
    private static final String MOBILITY_KEY        = "nombreMundo";
    private static final String MOBILITY_SUB_WORLD  = "subMundos";

    private static final String MOBILITY_POLIZA_KEY  = "riesgos";
    private static final String MOBILITY_PLATE_KEY   = "nombreRiesgo";

    private static final Logger LOG = LoggerFactory.getLogger(PolizaWorldServiceImpl.class);

    @Override
    public ResponseDTO getPolizasBolivarWorlds(String documentType, String document) {

        String finalUri = endPointPolizas.concat("?tipoDocumento=".concat(documentType).concat("&numeroDocumento=".concat(document)));
        ResponseDTO responseDTO = new ResponseDTO();
        var response = getWebClient().get().
                uri(finalUri).
                header("x-api-key", endPointPolizasApiKey).
                retrieve().bodyToMono(ArrayList.class).block();

        response.forEach((map)->{
            var world = (LinkedHashMap) map;
            if(world.get(MOBILITY_KEY) != null && world.get(MOBILITY_KEY).equals(MOBILITY_WORLD)){
                ArrayList mobileSubWorld = ((ArrayList) world.get(MOBILITY_SUB_WORLD));
                mobileSubWorld.forEach((subMap)->{
                    var mobiltyWorld = (LinkedHashMap) subMap;
                    var polizas = (ArrayList) mobiltyWorld.get(MOBILITY_POLIZA_KEY);
                    polizas.forEach((polizasMap)->{
                        var polizaMap         = (LinkedHashMap) polizasMap;
                        polizaMap.putAll(getInfoPlate(String.valueOf(polizaMap.get(MOBILITY_PLATE_KEY))));
                        //polizaMap.putAll(getInfoPlate("HTU578"));
                        LOG.info(String.valueOf(polizasMap));
                    });
                });
            }
        });
        responseDTO.setBody(( (ArrayList) response ));
        LOG.info(String.valueOf(response));
        return  responseDTO;
    }

    public LinkedHashMap getInfoPlate(String plate)
    {
        String urlRequest = endPointPlates.concat("/".concat(plate));
        var response = getWebClient().get().uri(urlRequest).
                header("x-api-key", endPointPlatesApiKey).retrieve().bodyToMono(LinkedHashMap.class).block();
        LinkedHashMap<String, String> responsePlate = (LinkedHashMap) response.get("data");
        responsePlate.remove("placa");
        return responsePlate;
    }

    public WebClient getWebClient()
    {
        return WebClient.builder()
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MIME_TYPE)
                .build();
    }

}
