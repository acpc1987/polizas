package com.segurosbolivar.polizas.service.impl;

import com.segurosbolivar.polizas.domain.dto.model.BcProductEntity;
import com.segurosbolivar.polizas.repository.BcProductRepository;
import com.segurosbolivar.polizas.services.impl.PolizaWorldServiceImpl;
import org.junit.Assert;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.http.HttpStatus;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.ExchangeFunction;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;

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

    BcProductRepository bcProductRepository;
    List<BcProductEntity> subProductInfo;

    @BeforeEach
    void setUp() {
        bcProductRepository = Mockito.mock(BcProductRepository.class);
        exchangeFunction = Mockito.mock((ExchangeFunction.class));
        polizaWorldService = Mockito.spy(new PolizaWorldServiceImpl(bcProductRepository));
        webClient = WebClient.builder()
                .exchangeFunction(exchangeFunction)
                .build();
        ReflectionTestUtils.setField(polizaWorldService, "endPointPolizas", "/polizasEndPoint");
        ReflectionTestUtils.setField(polizaWorldService, "endPointPlates", "/platesEndPoint");
        ReflectionTestUtils.setField(polizaWorldService, "endPointPolizasApiKey", "/polizasApiKey");
        ReflectionTestUtils.setField(polizaWorldService, "endPointPlatesApiKey", "/platesApiKey");
        ReflectionTestUtils.setField(polizaWorldService, "pathPlate", "/");
        ReflectionTestUtils.setField(polizaWorldService, "pathPolicy", "/");
        ReflectionTestUtils.setField(polizaWorldService, "endPointPolizasFuture", "/polizasEndPointFuture");
        ReflectionTestUtils.setField(polizaWorldService, "paramX_OP", "ac");

        subProductInfo = new ArrayList<>();
        BcProductEntity bcProductEntity = new BcProductEntity();
        bcProductEntity.setCodSecc("310");
        bcProductEntity.setProductCode("250");
        bcProductEntity.setProductName("NUEVO PRODUCTO AUTOMOVILES");
        bcProductEntity.setSubProductCode("251");
        bcProductEntity.setSubProductName("VEHICULOS BOLIVAR");
        bcProductEntity.setMcaOfiVirtualProd(true);
        bcProductEntity.setMcaOfiVirtualSubProd(true);
        bcProductEntity.setCarousel(true);
        bcProductEntity.setMyInsurance(true);
        bcProductEntity.setGreenButton(true);
        bcProductEntity.setScheduledServices(true);
        subProductInfo.add(bcProductEntity);
    }

    @org.junit.jupiter.api.Test
    void whenGetPolizasThenReturnPolizasByCLient() {
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        LinkedHashMap<String, String> header = new LinkedHashMap<>();
        header.put("code", "200");
        header.put("status", "Success");
        LinkedHashMap<String, String> data = new LinkedHashMap<>();
        data.put("placa", "HTU578");
        data.put("marca", "NISSAN");
        data.put("linea", "SENTRA");
        data.put("modelo", "2014");
        LinkedHashMap<String, LinkedHashMap<String, String>> plateInfo = new LinkedHashMap<>();
        plateInfo.put("dataHeader", header);
        plateInfo.put("data", data);
        //Mockito.when(polizaWorldService.getInfoPlate("HTU578")).thenReturn(plateInfo);
        Mockito.doReturn(plateInfo).when(polizaWorldService).getInfoPlate(PLATE_TEST);
        Mockito.when(exchangeFunction.exchange(any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .body("[\n"
                                + "  {\n"
                                + "    \"nombreMundo\": \"VEHICULOS\",\n"
                                + "    \"subMundos\": [\n"
                                + "      {\n"
                                + "        \"nombreSubMundo\": \"VEHICULOS\",\n"
                                + "        \"riesgos\": [\n"
                                + "          {\n"
                                + "            \"nombreRiesgo\": \"HTU578\",\n"
                                + "            \"identificacionRiesgo\": \"HTU578\",\n"
                                + "            \"aliasRiesgo\": \"MI VEHICULOS BOLIVAR\",\n"
                                + "            \"polizas\": [\n"
                                + "              {\n"
                                + "                \"codCia\": 3,\n"
                                + "                \"codSecc\": \"1\",\n"
                                + "                \"nombreSecc\": \"AUTOMOVILES\"\n"
                                + "              }\n"
                                + "            ]\n"
                                + "          }\n"
                                + "        ]\n"
                                + "      }\n"
                                + "    ]\n"
                                + "  }\n"
                                + "]")
                        .build()));
        Mockito.when(bcProductRepository.findAll()).thenReturn(subProductInfo);
        var response = polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID);
        Assert.assertFalse(response.isHasErrors());
    }

    @org.junit.jupiter.api.Test
    void whenGetPolizasThenReturnPolizasByCLientWitoutPlateInfo() {
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        Mockito.doReturn(null).when(polizaWorldService).getInfoPlate(PLATE_TEST);
        Mockito.when(exchangeFunction.exchange(any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .body("[\n"
                                + "  {\n"
                                + "    \"nombreMundo\": \"VEHICULOS\",\n"
                                + "    \"subMundos\": [\n"
                                + "      {\n"
                                + "        \"nombreSubMundo\": \"VEHICULOS\",\n"
                                + "        \"riesgos\": [\n"
                                + "          {\n"
                                + "            \"nombreRiesgo\": \"HTU578\",\n"
                                + "            \"identificacionRiesgo\": \"HTU578\",\n"
                                + "            \"aliasRiesgo\": \"MI VEHICULOS BOLIVAR\",\n"
                                + "            \"polizas\": [\n"
                                + "              {\n"
                                + "                \"codCia\": 3,\n"
                                + "                \"codSecc\": \"1\",\n"
                                + "                \"nombreSecc\": \"AUTOMOVILES\"\n"
                                + "              }\n"
                                + "            ]\n"
                                + "          }\n"
                                + "        ]\n"
                                + "      }\n"
                                + "    ]\n"
                                + "  }\n"
                                + "]")
                        .build()));
        Mockito.when(bcProductRepository.findAll()).thenReturn(subProductInfo);
        var response = polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID);
        Assert.assertFalse(response.isHasErrors());
    }

    @org.junit.jupiter.api.Test
    void whenGetPlate_thenReturnPlateByCLient() {
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        Mockito.when(exchangeFunction.exchange(any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .body("{\n"
                                + "    \"dataHeader\": {\n"
                                + "        \"code\": 200,\n"
                                + "        \"status\": \"Success\"    },\n"
                                + "    \"data\": {\n"
                                + "        \"placa\": \"HTU578\",\n"
                                + "        \"marca\": \"NISSAN\",\n"
                                + "        \"linea\": \"SENTRA\",\n"
                                + "        \"modelo\": \"2014\"    }\n"
                                + "}")
                        .build()));
        var response = polizaWorldService.getInfoPlate(PLATE_TEST);
        Assert.assertTrue(response.containsKey("linea"));
    }

    @org.junit.jupiter.api.Test
    void whenGetPlate_thenReturnEmptyPlateByCLient() {
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        Mockito.when(exchangeFunction.exchange(any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .body("{\n"
                                + "    \"dataHeader\": {\n"
                                + "        \"code\": 200,\n"
                                + "        \"status\": \"Success\"    },\n"
                                + "    \"data\": null\n"
                                + "}")
                        .build()));
        var response = polizaWorldService.getInfoPlate(PLATE_TEST);
        Assert.assertNull(response);
    }

    @org.junit.jupiter.api.Test
    void whenGetPolizasThenReturnFailPolizasByCLient() {
        Mockito.when(bcProductRepository.findAll()).thenReturn(subProductInfo);
        Mockito.when(polizaWorldService.getWebClient().get()).thenThrow(RuntimeException.class);
        var responseFailOne = polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID);
        Assert.assertTrue(responseFailOne.isHasErrors());
    }

    @org.junit.jupiter.api.Test
    void whenGetPolizasThenReturnFailWebClientPolizasByCLient() {
        Mockito.when(bcProductRepository.findAll()).thenReturn(subProductInfo);
        Mockito.when(polizaWorldService.getWebClient().get()).thenThrow(new org.springframework.web.reactive.function.client.WebClientResponseException(500, "Server exception", null, null, null));
        var responseFailOne = polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID);
        Assert.assertTrue(responseFailOne.isHasErrors());
    }

    @org.junit.jupiter.api.Test
    void whenGetPolizasThenReturnEmptyWebClientPolizasByCLient() {
        Mockito.when(bcProductRepository.findAll()).thenReturn(subProductInfo);
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        Mockito.when(exchangeFunction.exchange(any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .build()));
        var responseEmpty = polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID);
        Assert.assertTrue(responseEmpty.getBody() != null);
    }

    @org.junit.jupiter.api.Test
    void whenGetPoliciesThenReturnPoliciesAndProductsByClient() {

        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        LinkedHashMap<String, String> header = new LinkedHashMap<>();
        header.put("code", "200");
        header.put("status", "Success");
        LinkedHashMap<String, String> data = new LinkedHashMap<>();
        data.put("placa", "HTU578");
        data.put("marca", "NISSAN");
        data.put("linea", "SENTRA");
        data.put("modelo", "2014");
        LinkedHashMap<String, LinkedHashMap<String, String>> plateInfo = new LinkedHashMap<>();
        plateInfo.put("dataHeader", header);
        plateInfo.put("data", data);

        Mockito.doReturn(plateInfo).when(polizaWorldService).getInfoPlate(PLATE_TEST);
        Mockito.when(exchangeFunction.exchange(any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .body("[\n"
                                + "  {\n"
                                + "    \"nombreMundo\": \"VEHICULOS\",\n"
                                + "    \"subMundos\": [\n"
                                + "      {\n"
                                + "        \"nombreSubMundo\": \"VEHICULOS\",\n"
                                + "        \"riesgos\": [\n"
                                + "          {\n"
                                + "            \"nombreRiesgo\": \"HTU578\",\n"
                                + "            \"identificacionRiesgo\": \"HTU578\",\n"
                                + "            \"aliasRiesgo\": \"MI VEHICULOS BOLIVAR\",\n"
                                + "            \"polizas\": [\n"
                                + "              {\n"
                                + "                \"codCia\": 3,\n"
                                + "                \"codSecc\": \"1\",\n"
                                + "                \"nombreSecc\": \"AUTOMOVILES\"\n"
                                + "              }\n"
                                + "            ]\n"
                                + "          }\n"
                                + "        ]\n"
                                + "      }\n"
                                + "    ]\n"
                                + "  }\n"
                                + "]")
                        .build()));

        Mockito.when(bcProductRepository.findAll()).thenReturn(subProductInfo);

        var response = polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID);
        Assert.assertFalse(response.isHasErrors());
    }

    @org.junit.jupiter.api.Test
    void validateSubProductTest() {
        LinkedHashMap<String, Boolean> worldMap = new LinkedHashMap<>();
        polizaWorldService.validateProductsAndSubProducts(subProductInfo, "null", "251", worldMap);
        Assert.assertTrue(worldMap.isEmpty());
    }

    @org.junit.jupiter.api.Test
    void validateSubProductTest2() {
        LinkedHashMap<String, Boolean> worldMap = new LinkedHashMap<>();
        polizaWorldService.validateProductsAndSubProducts(subProductInfo, "null", "400", worldMap);
        Assert.assertTrue(worldMap.isEmpty());
    }

    @org.junit.jupiter.api.Test
    void validateSubProductTest3() {
        LinkedHashMap<String, Boolean> worldMap = new LinkedHashMap<>();
        polizaWorldService.validateProductsAndSubProducts(subProductInfo, "310", "251", worldMap);
        Assert.assertTrue(worldMap.isEmpty());
    }
    @Test
    void whenGetPolizasFutureThenReturnPolizasByCLient() {
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        LinkedHashMap<String, String> header = new LinkedHashMap<>();
        header.put("code", "200");
        header.put("status", "Success");
        LinkedHashMap<String, String> data = new LinkedHashMap<>();
        data.put("placa", "HTU578");
        data.put("marca", "NISSAN");
        data.put("linea", "SENTRA");
        data.put("modelo", "2014");
        LinkedHashMap<String, LinkedHashMap<String, String>> plateInfo = new LinkedHashMap<>();
        plateInfo.put("dataHeader", header);
        plateInfo.put("data", data);
        Mockito.doReturn(plateInfo).when(polizaWorldService).getInfoPlate(PLATE_TEST);
        Mockito.when(exchangeFunction.exchange(any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .body("[\n"
                                + "  {\n"
                                + "    \"nombreMundo\": \"VEHICULOS\",\n"
                                + "    \"subMundos\": [\n"
                                + "      {\n"
                                + "        \"nombreSubMundo\": \"VEHICULOS\",\n"
                                + "        \"riesgos\": [\n"
                                + "          {\n"
                                + "            \"nombreRiesgo\": \"HTU578\",\n"
                                + "            \"identificacionRiesgo\": \"HTU578\",\n"
                                + "            \"aliasRiesgo\": \"MI VEHICULOS BOLIVAR\",\n"
                                + "            \"polizas\": [\n"
                                + "              {\n"
                                + "                \"codCia\": 3,\n"
                                + "                \"codSecc\": \"1\",\n"
                                + "                \"nombreSecc\": \"AUTOMOVILES\"\n"
                                + "              }\n"
                                + "            ]\n"
                                + "          }\n"
                                + "        ]\n"
                                + "      }\n"
                                + "    ]\n"
                                + "  }\n"
                                + "]")
                        .build()));
        Mockito.when(bcProductRepository.findAll()).thenReturn(subProductInfo);
        var response = polizaWorldService.getPolizasFuture(DOCUMENT_TYPE, DOCUMENT_ID, "2024-05-13");
        Assert.assertFalse(response.isHasErrors());
    }
    @org.junit.jupiter.api.Test
    void whenGetPolizasThenReturnPolizasFutureByCLientWitoutPlateInfo() {
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        Mockito.doReturn(null).when(polizaWorldService).getInfoPlate(PLATE_TEST);
        Mockito.when(exchangeFunction.exchange(any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .body("[\n"
                                + "  {\n"
                                + "    \"nombreMundo\": \"VEHICULOS\",\n"
                                + "    \"subMundos\": [\n"
                                + "      {\n"
                                + "        \"nombreSubMundo\": \"VEHICULOS\",\n"
                                + "        \"riesgos\": [\n"
                                + "          {\n"
                                + "            \"nombreRiesgo\": \"HTU578\",\n"
                                + "            \"identificacionRiesgo\": \"HTU578\",\n"
                                + "            \"aliasRiesgo\": \"MI VEHICULOS BOLIVAR\",\n"
                                + "            \"polizas\": [\n"
                                + "              {\n"
                                + "                \"codCia\": 3,\n"
                                + "                \"codSecc\": \"1\",\n"
                                + "                \"nombreSecc\": \"AUTOMOVILES\"\n"
                                + "              }\n"
                                + "            ]\n"
                                + "          }\n"
                                + "        ]\n"
                                + "      }\n"
                                + "    ]\n"
                                + "  }\n"
                                + "]")
                        .build()));
        Mockito.when(bcProductRepository.findAll()).thenReturn(subProductInfo);
        var response = polizaWorldService.getPolizasFuture(DOCUMENT_TYPE, DOCUMENT_ID, "2024-05-13");
        Assert.assertFalse(response.isHasErrors());
    }
    @org.junit.jupiter.api.Test
    void whenGetPolizasFutureThenReturnFailPolizasByCLient() {
        Mockito.when(bcProductRepository.findAll()).thenReturn(subProductInfo);
        Mockito.when(polizaWorldService.getWebClient().get()).thenThrow(RuntimeException.class);
        var responseFailOne = polizaWorldService.getPolizasFuture(DOCUMENT_TYPE, DOCUMENT_ID, "2024-05-13");
        Assert.assertTrue(responseFailOne.isHasErrors());
    }

    @org.junit.jupiter.api.Test
    void whenGetPolizasFutureThenReturnFailWebClientPolizasByCLient() {
        Mockito.when(bcProductRepository.findAll()).thenReturn(subProductInfo);
        Mockito.when(polizaWorldService.getWebClient().get()).thenThrow(new org.springframework.web.reactive.function.client.WebClientResponseException(500, "Server exception", null, null, null));
        var responseFailOne = polizaWorldService.getPolizasFuture(DOCUMENT_TYPE, DOCUMENT_ID, "2024-05-13");
        Assert.assertTrue(responseFailOne.isHasErrors());
    }

    @org.junit.jupiter.api.Test
    void whenGetPolizasFutureThenReturnEmptyWebClientPolizasByCLient() {
        Mockito.when(bcProductRepository.findAll()).thenReturn(subProductInfo);
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        Mockito.when(exchangeFunction.exchange(any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .build()));
        var responseEmpty = polizaWorldService.getPolizasFuture(DOCUMENT_TYPE, DOCUMENT_ID, "2024-05-13");
        Assert.assertTrue(responseEmpty.getBody() != null);
    }

    @org.junit.jupiter.api.Test
    void whenGetPoliciesFutureThenReturnPoliciesAndProductsByClient() {

        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        LinkedHashMap<String, String> header = new LinkedHashMap<>();
        header.put("code", "200");
        header.put("status", "Success");
        LinkedHashMap<String, String> data = new LinkedHashMap<>();
        data.put("placa", "HTU578");
        data.put("marca", "NISSAN");
        data.put("linea", "SENTRA");
        data.put("modelo", "2014");
        LinkedHashMap<String, LinkedHashMap<String, String>> plateInfo = new LinkedHashMap<>();
        plateInfo.put("dataHeader", header);
        plateInfo.put("data", data);

        Mockito.doReturn(plateInfo).when(polizaWorldService).getInfoPlate(PLATE_TEST);
        Mockito.when(exchangeFunction.exchange(any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .body("[\n"
                                + "  {\n"
                                + "    \"nombreMundo\": \"VEHICULOS\",\n"
                                + "    \"subMundos\": [\n"
                                + "      {\n"
                                + "        \"nombreSubMundo\": \"VEHICULOS\",\n"
                                + "        \"riesgos\": [\n"
                                + "          {\n"
                                + "            \"nombreRiesgo\": \"HTU578\",\n"
                                + "            \"identificacionRiesgo\": \"HTU578\",\n"
                                + "            \"aliasRiesgo\": \"MI VEHICULOS BOLIVAR\",\n"
                                + "            \"polizas\": [\n"
                                + "              {\n"
                                + "                \"codCia\": 3,\n"
                                + "                \"codSecc\": \"1\",\n"
                                + "                \"nombreSecc\": \"AUTOMOVILES\"\n"
                                + "              }\n"
                                + "            ]\n"
                                + "          }\n"
                                + "        ]\n"
                                + "      }\n"
                                + "    ]\n"
                                + "  }\n"
                                + "]")
                        .build()));

        Mockito.when(bcProductRepository.findAll()).thenReturn(subProductInfo);

        var response = polizaWorldService.getPolizasFuture(DOCUMENT_TYPE, DOCUMENT_ID, "2024-05-13");
        Assert.assertFalse(response.isHasErrors());
    }
}
