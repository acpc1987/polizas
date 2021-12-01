package com.segurosbolivar.polizas.service.impl;

import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import com.segurosbolivar.polizas.domain.dto.base.ResponseDTO;
import com.segurosbolivar.polizas.services.impl.PolizaWorldServiceImpl;
import org.junit.Assert;
import org.junit.jupiter.api.BeforeEach;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.ExchangeFunction;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.LinkedHashMap;

@RunWith(SpringRunner.class)
@SpringBootTest
class PolizaWorldServiceImplTest {

    private PolizaWorldServiceImpl polizaWorldService;
    @Mock
    private ExchangeFunction exchangeFunction;
    private WebClient webClient;
    private static final String CONTENT_TYPE = "content-type";
    private static final String APP_JSON = "application/json";

    private static final String PLATE_TEST = "HTU578";
    private static final String DOCUMENT_TYPE = "CC";
    private static final String DOCUMENT_ID = "00001";

    @BeforeEach
    void setUp()
    {
        polizaWorldService = Mockito.spy(new PolizaWorldServiceImpl());
        webClient = WebClient.builder()
                .exchangeFunction(exchangeFunction)
                .build();
        ReflectionTestUtils.setField(polizaWorldService, "endPointPolizas", "/polizasEndPoint");
        ReflectionTestUtils.setField(polizaWorldService, "endPointPlates", "/platesEndPoint");
        ReflectionTestUtils.setField(polizaWorldService, "endPointPolizasApiKey", "/polizasApiKey");
        ReflectionTestUtils.setField(polizaWorldService, "endPointPlatesApiKey", "/platesApiKey");
        ReflectionTestUtils.setField(polizaWorldService, "pathPlate", "/");
        ReflectionTestUtils.setField(polizaWorldService, "pathPolicy", "/");

    }

    @org.junit.jupiter.api.Test
    void whenGetPolizasThenReturnPolizasByCLient()
    {
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        LinkedHashMap<String, String> header = new LinkedHashMap<>();
        header.put("code","200");
        header.put("status","Success");
        LinkedHashMap<String, String> data = new LinkedHashMap<>();
        data.put("placa","HTU578");
        data.put("marca","NISSAN");
        data.put("linea","SENTRA");
        data.put("modelo","2014");
        LinkedHashMap<String, LinkedHashMap<String, String>> plateInfo = new LinkedHashMap<>();
        plateInfo.put("dataHeader",header);
        plateInfo.put("data",data);
        //Mockito.when(polizaWorldService.getInfoPlate("HTU578")).thenReturn(plateInfo);
        Mockito.doReturn(plateInfo).when(polizaWorldService).getInfoPlate(PLATE_TEST);
        Mockito.when(exchangeFunction.exchange
                (Mockito.any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .body("[\n" +
                                "  {\n" +
                                "    \"nombreMundo\": \"VEHICULOS\",\n" +
                                "    \"subMundos\": [\n" +
                                "      {\n" +
                                "        \"nombreSubMundo\": \"VEHICULOS\",\n" +
                                "        \"riesgos\": [\n" +
                                "          {\n" +
                                "            \"nombreRiesgo\": \"HTU578\",\n" +
                                "            \"identificacionRiesgo\": \"HTU578\",\n" +
                                "            \"aliasRiesgo\": \"MI VEHICULOS BOLIVAR\",\n" +
                                "            \"polizas\": [\n" +
                                "              {\n" +
                                "                \"codCia\": 3,\n" +
                                "                \"codSecc\": \"1\",\n" +
                                "                \"nombreSecc\": \"AUTOMOVILES\"\n" +
                                "              }\n" +
                                "            ]\n" +
                                "          }\n" +
                                "        ]\n" +
                                "      }\n" +
                                "    ]\n" +
                                "  }\n" +
                                "]")
                        .build()));
        var response = polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID);
        Assert.assertFalse(response.isHasErrors());
    }

    @org.junit.jupiter.api.Test
    void whenGetPolizasThenReturnPolizasByCLientWitoutPlateInfo()
    {
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        Mockito.doReturn(null).when(polizaWorldService).getInfoPlate(PLATE_TEST);
        Mockito.when(exchangeFunction.exchange
                (Mockito.any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .body("[\n" +
                                "  {\n" +
                                "    \"nombreMundo\": \"VEHICULOS\",\n" +
                                "    \"subMundos\": [\n" +
                                "      {\n" +
                                "        \"nombreSubMundo\": \"VEHICULOS\",\n" +
                                "        \"riesgos\": [\n" +
                                "          {\n" +
                                "            \"nombreRiesgo\": \"HTU578\",\n" +
                                "            \"identificacionRiesgo\": \"HTU578\",\n" +
                                "            \"aliasRiesgo\": \"MI VEHICULOS BOLIVAR\",\n" +
                                "            \"polizas\": [\n" +
                                "              {\n" +
                                "                \"codCia\": 3,\n" +
                                "                \"codSecc\": \"1\",\n" +
                                "                \"nombreSecc\": \"AUTOMOVILES\"\n" +
                                "              }\n" +
                                "            ]\n" +
                                "          }\n" +
                                "        ]\n" +
                                "      }\n" +
                                "    ]\n" +
                                "  }\n" +
                                "]")
                        .build()));
        var response = polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID);
        Assert.assertFalse(response.isHasErrors());
    }

    @org.junit.jupiter.api.Test
    void whenGetPlate_thenReturnPlateByCLient(){
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        Mockito.when(exchangeFunction.exchange
                (Mockito.any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .body("{\n" +
                                "    \"dataHeader\": {\n" +
                                "        \"code\": 200,\n" +
                                "        \"status\": \"Success\"    },\n" +
                                "    \"data\": {\n" +
                                "        \"placa\": \"HTU578\",\n" +
                                "        \"marca\": \"NISSAN\",\n" +
                                "        \"linea\": \"SENTRA\",\n" +
                                "        \"modelo\": \"2014\"    }\n" +
                                "}")
                        .build()));
        var response = polizaWorldService.getInfoPlate(PLATE_TEST);
        Assert.assertTrue(response.containsKey("linea"));
    }

    @org.junit.jupiter.api.Test
    void whenGetPlate_thenReturnEmptyPlateByCLient(){
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        Mockito.when(exchangeFunction.exchange
                (Mockito.any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .body("{\n" +
                                "    \"dataHeader\": {\n" +
                                "        \"code\": 200,\n" +
                                "        \"status\": \"Success\"    },\n" +
                                "    \"data\": null\n" +
                                "}")
                        .build()));
        var response = polizaWorldService.getInfoPlate(PLATE_TEST);
        Assert.assertNull(response);
    }

    @org.junit.jupiter.api.Test
    void whenGetPolizasThenReturnFailPolizasByCLient()
    {
        Mockito.when(polizaWorldService.getWebClient().get()).thenThrow(RuntimeException.class);
        var responseFailOne = polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID);
        Assert.assertTrue(responseFailOne.isHasErrors());
    }

    @org.junit.jupiter.api.Test
    void whenGetPolizasThenReturnFailWebClientPolizasByCLient()
    {
        Mockito.when(polizaWorldService.getWebClient().get()).thenThrow(new org.springframework.web.reactive.function.
                client.WebClientResponseException(500, "Server exception", null, null, null));
        var responseFailOne = polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID);
        Assert.assertTrue(responseFailOne.isHasErrors());
    }

    @org.junit.jupiter.api.Test
    void whenGetPolizasThenReturnEmptyWebClientPolizasByCLient()
    {
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        Mockito.when(exchangeFunction.exchange
                (Mockito.any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .build()));
        var responseEmpty = polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID);
        Assert.assertTrue(responseEmpty.getBody() != null);
    }

}
