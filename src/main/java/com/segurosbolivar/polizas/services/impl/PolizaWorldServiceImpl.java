package com.segurosbolivar.polizas.services.impl;

import com.google.gson.Gson;
import com.segurosbolivar.config.ErrorsCodeEnum;
import com.segurosbolivar.polizas.domain.dto.PolicyDTO;
import com.segurosbolivar.polizas.domain.dto.base.ResponseDTO;
import com.segurosbolivar.polizas.services.PolizaWorldService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.LinkedHashMap;


/**
 * <br>PolizaWorldServiceImpl.<br/>
 *
 * @author DREAMCODE
 * @since 27/05/2021
 * @version 1.0
 * Historia de Modificaciones
 * ---------------------------
 * Autor              Fecha          Modificacion
 * DREAMCODE         27/05/2021      Creaci\u00f3n
 * DREAMCODE         11/05/2021      Gesti\u00f3n de errores
 * -----------------  -------------- ----------------------------
 */
@Service
public class PolizaWorldServiceImpl implements PolizaWorldService
{
    private static final String MIME_TYPE            = "application/json";
    @Value("${polizasServiceUrl}")
    private String endPointPolizas;
    @Value("${vehiculoServiceUrl}")
    private String endPointPlates;

    @Value("${polizasServiceUrlApiKey}")
    private String endPointPolizasApiKey;
    @Value("${vehiculoServiceUrlApiKey}")
    private String endPointPlatesApiKey;
    @Value("${vehiculoServicePath}")
    private String pathPlate;
    @Value("${polizasServicesPath}")
    private String pathPolicy;



    private static final String MOBILITY_WORLD       = "VEHICULOS";
    private static final String MOBILITY_KEY         = "nombreMundo";
    private static final String MOBILITY_SUB_WORLD   = "subMundos";

    private static final String MOBILITY_POLIZA_KEY  = "riesgos";
    private static final String MOBILITY_PLATE_KEY   = "identificacionRiesgo";
    private static final String API_KEY              = "x-api-key";
    private static final String PLATE_KEY            = "placa";
    private static final String CONDITION_NULL = "#result == null";
    private static final Logger LOG                  = LogManager.getLogger(PolizaWorldServiceImpl.class);

    @Cacheable(value = ":polizas:getPolizasWorld", cacheManager = "cacheManagerOneDay", key = "{#documentType,#document}")
    @Override
    @Cacheable(value = ":polizas:getPolizasWorld", cacheManager = "getCachePolizas", key = "{#documentType,#document}",
            unless = CONDITION_NULL)
    public ResponseDTO getPolizasBolivarWorlds(String documentType, String document)
    {
        LOG.info("Entró a la implementación del servicio consultar polizas");
        LOG.info("endPointPolizas: {}", endPointPolizas);
        String finalUri = endPointPolizas.concat(pathPolicy).concat("?tipoDocumento=".concat(documentType).concat("&numeroDocumento=".concat(document)));
        LOG.info("finalUrl: {}", finalUri);
        PolicyDTO policyDTO = new PolicyDTO();
        try
        {
            LOG.info("Valida respuesta del servicio consultar polizas");
            var response = getWebClient().get().
                    uri(finalUri).
                    header(API_KEY, endPointPolizasApiKey).
                    retrieve().bodyToMono(ArrayList.class).block();
            LOG.info("Respuesta del servicio de consultar polizas: {}", (new Gson().toJson(response)));
            if(response != null)
            {
                LOG.info("Inicia proceso de validar respuesta");
                response.forEach((map)->
                {
                    var world = (LinkedHashMap) map;
                    if(world.get(MOBILITY_KEY) != null && world.get(MOBILITY_KEY).equals(MOBILITY_WORLD))
                    {
                        LOG.info("Encontro poliza de movilidad");
                        ArrayList mobileSubWorld = ((ArrayList) world.get(MOBILITY_SUB_WORLD));
                        mobileSubWorld.forEach((subMap)->
                        {
                            var mobiltyWorld = (LinkedHashMap) subMap;
                            var polizas = (ArrayList) mobiltyWorld.get(MOBILITY_POLIZA_KEY);
                            polizas.forEach((polizasMap)->
                                    {
                                        var polizaMap         = (LinkedHashMap) polizasMap;
                                        var infoPlate = getInfoPlate(String.valueOf(polizaMap.get(MOBILITY_PLATE_KEY)));
                                        if(infoPlate != null) {
                                            polizaMap.putAll(infoPlate);
                                            LOG.info("Parametros de poliza: {}", String.valueOf(polizasMap));
                                        }
                                    }
                            );
                        });
                    }
                });
                LOG.info("Respuesta validada: {}", String.valueOf(response));
                policyDTO.setPolicys(response);
            }
            return new ResponseBuilderCommonsAPI(policyDTO).getResponseDTO();
        }
        catch(org.springframework.web.reactive.function.client.WebClientResponseException err)
        {
            LOG.error(ErrorsCodeEnum.BAD_REQUEST.getDescription(), err);
            policyDTO.setStatus(String.valueOf(err.getStatusCode().value()));
            policyDTO.setPolicys(new ArrayList());
            return new ResponseBuilderCommonsAPI(policyDTO).getResponseDTO();
        }
        catch (Exception err)
        {
            LOG.error(ErrorsCodeEnum.INTERNAL_SERVER_ERROR.getDescription(), err);
            policyDTO.setStatus(ErrorsCodeEnum.INTERNAL_SERVER_ERROR.getCodeErrorHttp());
            policyDTO.setPolicys(new ArrayList());
            return new ResponseBuilderCommonsAPI(policyDTO).getResponseDTO();
        }
    }

    public LinkedHashMap getInfoPlate(String plate)
    {
        LOG.info("Entro a consultar servicio de placas");
        String urlRequest = endPointPlates.concat(pathPlate).concat("/".concat(plate));
        LOG.info("urlRequest: {}", urlRequest);
        var response = getWebClient().get().uri(urlRequest).
                header(API_KEY, endPointPlatesApiKey).retrieve().bodyToMono(LinkedHashMap.class).block();
        LOG.info("Respuesta del servicio de consultar placas: {}", (new Gson().toJson(response)));
        LinkedHashMap<String, String> responsePlate = (LinkedHashMap) response.get("data");
        if(responsePlate != null) {
            responsePlate.remove(PLATE_KEY);
        }
        return responsePlate;
    }

    public WebClient getWebClient()
    {
        return WebClient.builder()
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MIME_TYPE)
                .build();
    }

}
