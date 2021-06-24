package com.segurosbolivar.polizas.services.impl;

import com.segurosbolivar.config.ErrorsCodeEnum;
import com.segurosbolivar.polizas.domain.dto.PolicyDTO;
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

    private static final Logger LOG                  = LoggerFactory.getLogger(PolizaWorldServiceImpl.class);

    @Override
    public ResponseDTO getPolizasBolivarWorlds(String documentType, String document)
    {
        String finalUri = endPointPolizas.concat(pathPolicy).concat("?tipoDocumento=".concat(documentType).concat("&numeroDocumento=".concat(document)));
        PolicyDTO policyDTO = new PolicyDTO();
        try
        {
            var response = getWebClient().get().
                    uri(finalUri).
                    header(API_KEY, endPointPolizasApiKey).
                    retrieve().bodyToMono(ArrayList.class).block();

            response.forEach((map)->
            {
                var world = (LinkedHashMap) map;
                if(world.get(MOBILITY_KEY) != null && world.get(MOBILITY_KEY).equals(MOBILITY_WORLD))
                {
                    ArrayList mobileSubWorld = ((ArrayList) world.get(MOBILITY_SUB_WORLD));
                    mobileSubWorld.forEach((subMap)->
                    {
                        var mobiltyWorld = (LinkedHashMap) subMap;
                        var polizas = (ArrayList) mobiltyWorld.get(MOBILITY_POLIZA_KEY);
                        polizas.forEach((polizasMap)->
                                {
                                    var polizaMap         = (LinkedHashMap) polizasMap;
                                    LOG.info("polizaMap ".concat(String.valueOf(polizaMap)));
                                    LOG.info("polizaMap.get(".concat(MOBILITY_PLATE_KEY).concat(") ").concat(String.valueOf(polizaMap.get(MOBILITY_PLATE_KEY))));
                                    polizaMap.putAll(getInfoPlate(String.valueOf(polizaMap.get(MOBILITY_PLATE_KEY))));
                                    //polizaMap.putAll(getInfoPlate("HTU578"));
                                    LOG.info(String.valueOf(polizasMap));
                                }
                        );
                    });
                }
            });
            LOG.info(String.valueOf(response));
            policyDTO.setPolicys(response);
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
        LOG.info("plate ".concat(" * " + plate));
        LOG.info("url   ".concat(" * " + endPointPlates.concat(pathPlate).concat("/".concat(plate))));
        String urlRequest = endPointPlates.concat(pathPlate).concat("/".concat(plate));
        var response = getWebClient().get().uri(urlRequest).
                header(API_KEY, endPointPlatesApiKey).retrieve().bodyToMono(LinkedHashMap.class).block();
        LinkedHashMap<String, String> responsePlate = (LinkedHashMap) response.get("data");
        responsePlate.remove(PLATE_KEY);
        return responsePlate;
    }

    public WebClient getWebClient()
    {
        return WebClient.builder()
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MIME_TYPE)
                .build();
    }

}
