package com.segurosbolivar.polizas.service.impl;

import com.bolivar.error.handling.exception.BolivarBusinessException;
import com.segurosbolivar.config.ErrorsCodeEnum;
import com.segurosbolivar.polizas.domain.dto.UserBasicInfoDTO;
import com.segurosbolivar.polizas.domain.dto.base.ErrorDTO;
import com.segurosbolivar.polizas.domain.dto.model.BcProductEntity;
import com.segurosbolivar.polizas.domain.dto.SimonDebtDTO;
import com.segurosbolivar.polizas.domain.dto.model.ConsultarDeudaSimonResponse;
import com.segurosbolivar.polizas.domain.dto.model.SoatRequest;
import com.segurosbolivar.polizas.repository.BcProductRepository;
import com.segurosbolivar.polizas.services.impl.PolizaWorldServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DefaultDataBuffer;
import org.springframework.core.io.buffer.DefaultDataBufferFactory;
import org.springframework.http.HttpStatus;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.ExchangeFunction;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import static org.junit.Assert.assertThrows;

import static org.mockito.ArgumentMatchers.any;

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
        ReflectionTestUtils.setField(polizaWorldService, "endPointPolizasv3", "/polizasEndPointV3");
        ReflectionTestUtils.setField(polizaWorldService, "paramXOP", "ac");
        ReflectionTestUtils.setField(polizaWorldService, "endPointPolizasTransversal", "/deuda_simon");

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
        bcProductEntity.setFutureValidity(true);
        subProductInfo.add(bcProductEntity);
        BcProductEntity bcProductEntity1 = new BcProductEntity();
        bcProductEntity1.setCodSecc("310");
        bcProductEntity1.setProductCode("250");
        bcProductEntity1.setProductName("NUEVO PRODUCTO AUTOMOVILES");
        bcProductEntity1.setSubProductCode("251");
        bcProductEntity1.setSubProductName("VEHICULOS");
        bcProductEntity1.setMcaOfiVirtualProd(true);
        bcProductEntity1.setMcaOfiVirtualSubProd(true);
        bcProductEntity1.setCarousel(true);
        bcProductEntity1.setMyInsurance(true);
        bcProductEntity1.setGreenButton(false);
        bcProductEntity1.setScheduledServices(false);
        bcProductEntity1.setFutureValidity(false);
        subProductInfo.add(bcProductEntity1);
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
        Assertions.assertFalse(response.isHasErrors());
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
        Assertions.assertFalse(response.isHasErrors());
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
        Assertions.assertTrue(response.containsKey("linea"));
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
        Assertions.assertNull(response);
    }

    @org.junit.jupiter.api.Test
    void whenGetPolizasThenReturnFailPolizasByCLient() {
        Mockito.when(bcProductRepository.findAll()).thenReturn(subProductInfo);
        Mockito.when(polizaWorldService.getWebClient().get()).thenThrow(RuntimeException.class);
        var responseFailOne = polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID);
        Assertions.assertTrue(responseFailOne.isHasErrors());
    }

    @org.junit.jupiter.api.Test
    void whenGetPolizasThenReturnFailWebClientPolizasByCLient() {
        Mockito.when(bcProductRepository.findAll()).thenReturn(subProductInfo);
        Mockito.when(polizaWorldService.getWebClient().get()).thenThrow(new org.springframework.web.reactive.function.client.WebClientResponseException(500, "Server exception", null, null, null));
        var responseFailOne = polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID);
        Assertions.assertTrue(responseFailOne.isHasErrors());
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
        Assertions.assertTrue(responseEmpty.getBody() != null);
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
        Assertions.assertFalse(response.isHasErrors());
    }

    @org.junit.jupiter.api.Test
    void validateSubProductTest() {
        LinkedHashMap<String, Boolean> worldMap = new LinkedHashMap<>();
        polizaWorldService.validateProductsAndSubProducts(subProductInfo, "null", "251", worldMap, true);
        Assertions.assertFalse(worldMap.isEmpty());
    }
    @org.junit.jupiter.api.Test
    void validateSubProductTestfalse() {
        LinkedHashMap<String, Boolean> worldMap = new LinkedHashMap<>();
        polizaWorldService.validateProductsAndSubProducts(subProductInfo, "null", "251", worldMap, false);
        Assertions.assertFalse(worldMap.isEmpty());
    }

    @org.junit.jupiter.api.Test
    void validateSubProductTest2() {
        LinkedHashMap<String, Boolean> worldMap = new LinkedHashMap<>();
        polizaWorldService.validateProductsAndSubProducts(subProductInfo, "null", "400", worldMap, true);
        Assertions.assertTrue(worldMap.isEmpty());
    }
    @org.junit.jupiter.api.Test
    void validateSubProductTest2false() {
        LinkedHashMap<String, Boolean> worldMap = new LinkedHashMap<>();
        polizaWorldService.validateProductsAndSubProducts(subProductInfo, "null", "400", worldMap, false);
        Assertions.assertTrue(worldMap.isEmpty());
    }

    @org.junit.jupiter.api.Test
    void validateSubProductTest3() {
        LinkedHashMap<String, Boolean> worldMap = new LinkedHashMap<>();
        polizaWorldService.validateProductsAndSubProducts(subProductInfo, "310", "251", worldMap, true);
        Assertions.assertFalse(worldMap.isEmpty());
    }
    @org.junit.jupiter.api.Test
    void validateSubProductTest3false() {
        LinkedHashMap<String, Boolean> worldMap = new LinkedHashMap<>();
        polizaWorldService.validateProductsAndSubProducts(subProductInfo, "310", "251", worldMap, false);
        Assertions.assertFalse(worldMap.isEmpty());
    }
    @org.junit.jupiter.api.Test
    void validateSubProductTest4false() {
        LinkedHashMap<String, Boolean> worldMap = new LinkedHashMap<>();
        polizaWorldService.validateProductsAndSubProducts(subProductInfo, "null", "null", worldMap, false);
        Assertions.assertTrue(worldMap.isEmpty());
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
        LocalDate futureDate = LocalDate.now().plusDays(5);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String futureDateString = futureDate.format(formatter);

        var response = polizaWorldService.getPolizasFuture(DOCUMENT_TYPE, DOCUMENT_ID, futureDateString);
        Assertions.assertFalse(response.isHasErrors());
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
        LocalDate futureDate = LocalDate.now().plusDays(5);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String futureDateString = futureDate.format(formatter);
        var response = polizaWorldService.getPolizasFuture(DOCUMENT_TYPE, DOCUMENT_ID, futureDateString);
        Assertions.assertFalse(response.isHasErrors());
    }
    @org.junit.jupiter.api.Test
    void whenGetPolizasFutureThenReturnFailPolizasByCLient() {
        Mockito.when(bcProductRepository.findAll()).thenReturn(subProductInfo);
        Mockito.when(polizaWorldService.getWebClient().get()).thenThrow(RuntimeException.class);
        LocalDate futureDate = LocalDate.now().plusDays(5);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String futureDateString = futureDate.format(formatter);
        var responseFailOne = polizaWorldService.getPolizasFuture(DOCUMENT_TYPE, DOCUMENT_ID, futureDateString);
        Assertions.assertTrue(responseFailOne.isHasErrors());
    }

    @org.junit.jupiter.api.Test
    void whenGetPolizasFutureThenReturnFailWebClientPolizasByCLient() {
        Mockito.when(bcProductRepository.findAll()).thenReturn(subProductInfo);
        Mockito.when(polizaWorldService.getWebClient().get()).thenThrow(new org.springframework.web.reactive.function.client.WebClientResponseException(500, "Server exception", null, null, null));
        LocalDate futureDate = LocalDate.now().plusDays(5);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String futureDateString = futureDate.format(formatter);
        var responseFailOne = polizaWorldService.getPolizasFuture(DOCUMENT_TYPE, DOCUMENT_ID, futureDateString);
        Assertions.assertTrue(responseFailOne.isHasErrors());
    }

    @org.junit.jupiter.api.Test
    void whenGetPolizasFutureThenReturnEmptyWebClientPolizasByCLient() {
        Mockito.when(bcProductRepository.findAll()).thenReturn(subProductInfo);
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        Mockito.when(exchangeFunction.exchange(any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .build()));
        LocalDate futureDate = LocalDate.now().plusDays(5);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String futureDateString = futureDate.format(formatter);
        var responseEmpty = polizaWorldService.getPolizasFuture(DOCUMENT_TYPE, DOCUMENT_ID, futureDateString);
        Assertions.assertTrue(responseEmpty.getBody() != null);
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
            LocalDate futureDate = LocalDate.now().plusDays(5);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            String futureDateString = futureDate.format(formatter);
            var response = polizaWorldService.getPolizasFuture(DOCUMENT_TYPE, DOCUMENT_ID, futureDateString);
            Assertions.assertFalse(response.isHasErrors());
    }

    @Test
    void whenGetPolizasClienteV3ThenReturnPolizasByCLient() {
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
        LocalDate futureDate = LocalDate.now().plusDays(5);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String futureDateString = futureDate.format(formatter);

        var response = polizaWorldService.getPolizasClienteV3(DOCUMENT_TYPE, DOCUMENT_ID, futureDateString);
        Assertions.assertFalse(response.isHasErrors());
    }

    @Test
    void whenGetPolizasClienteV3ThenReturnFailPolizasByCLient() {
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        LocalDate futureDate = LocalDate.now().plusDays(5);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String futureDateString = futureDate.format(formatter);
        var responseFailOne = polizaWorldService.getPolizasClienteV3(DOCUMENT_TYPE, DOCUMENT_ID, futureDateString);
        Assertions.assertTrue(responseFailOne.isHasErrors());
    }

    @Test
    public void getSoatBase64ToPDF_OK() throws Exception {
        File path = new File("src/test/java/com/segurosbolivar/polizas/SOAT.pdf");
        byte[] bytes = this.getByteFromFile(path);
        DefaultDataBuffer dataBuffer = DefaultDataBufferFactory.sharedInstance.wrap(ByteBuffer.wrap(bytes));
        Flux<DataBuffer> body = Flux.just(dataBuffer);
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        ReflectionTestUtils.setField(polizaWorldService, "endPointPolizas", "/base");
        Mockito.when(exchangeFunction.exchange(Mockito.any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .body(body).build()));
        SoatRequest soatRequest = new SoatRequest();
        soatRequest.setCompania("3");
        soatRequest.setEndoso("0");
        soatRequest.setNumeroPoliza("1004100067703");
        soatRequest.setRamo("315");
        soatRequest.setRiesgo("1");
        soatRequest.setSeccion("310");
        soatRequest.setSecuPoliza("29744807723");
        soatRequest.setTipoPoliza("0");
        soatRequest.setUsuario("79417851");
        String response = polizaWorldService.getPolizasBase64ToPDF(soatRequest);
        Assertions.assertNotNull(response);
    }
    @Test
    public void getSoatBase64ToPDF_exception() throws IOException {
        byte[] bytes = "foo".getBytes(StandardCharsets.UTF_8);
        DefaultDataBuffer dataBuffer = DefaultDataBufferFactory.sharedInstance.wrap(ByteBuffer.wrap(bytes));
        Flux<DataBuffer> body = Flux.just(dataBuffer);
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        ReflectionTestUtils.setField(polizaWorldService, "endPointPolizas", "/base");
        Mockito.when(exchangeFunction.exchange(Mockito.any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .body(body).build()));
        SoatRequest soatRequest = new SoatRequest();
        soatRequest.setCompania("3");
        soatRequest.setEndoso("0");
        soatRequest.setNumeroPoliza("1004100067703");
        soatRequest.setRamo("315");
        soatRequest.setRiesgo("1");;
        soatRequest.setSeccion("310");
        soatRequest.setSecuPoliza("29744807723");
        soatRequest.setTipoPoliza("0");
        soatRequest.setUsuario("79417851");
        BolivarBusinessException exception = assertThrows(BolivarBusinessException.class, () -> polizaWorldService.getPolizasBase64ToPDF(soatRequest));
        Assertions.assertEquals("El servicio consumido generarpolizaspdf del repositorio comunes-poliza-ms retornó error", exception.getMensaje());
    }
    private static byte[] getByteFromFile(File file) throws IOException {
        byte[] arr;
        try ( FileInputStream fl = new FileInputStream(file)) {
            arr = new byte[(int) file.length()];
            fl.read(arr);
        }
        return arr;
    }
    @Test
    void whenGetDebtServiceThenReturn_Catch() {
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        Mockito.when(exchangeFunction.exchange(any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.BAD_GATEWAY)
                        .header(CONTENT_TYPE, APP_JSON)
                        .body("{}")
                        .build()));

        SimonDebtDTO simonDebtDTO = new SimonDebtDTO();
        simonDebtDTO.setReference("3");
        simonDebtDTO.setOperationType(1);
        simonDebtDTO.setChannel(1);
        simonDebtDTO.setInvoice(0);
        UserBasicInfoDTO userBasicInfoDTO = new UserBasicInfoDTO();
        userBasicInfoDTO.setDocument("12312");
        userBasicInfoDTO.setDocumentType("CC");
        userBasicInfoDTO.setEmail("wqewqdsa");
        var response = polizaWorldService.getDeudaSimon(userBasicInfoDTO, simonDebtDTO);
        Assertions.assertNotNull(response);
    }
    @Test
    void whenGetDebtServiceThenReturn_OK() {
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        String mockResponseJson = "{"
                + "  \"debts\": ["
                + "    {"
                + "      \"branchCode\": 66,"
                + "      \"reference\": \"1522524308801\","
                + "      \"policySequenceNumber\": \"29861415248\","
                + "      \"productDescription\": \"Poliza - GLOBAL SELECT HEALTH PLAN\","
                + "      \"paymentType\": \"D\","
                + "      \"quotationMark\": \"N\","
                + "      \"lifeSavingsMark\": \"N\","
                + "      \"invoiceDetailType\": ["
                + "        {"
                + "          \"reference\": \"29861415248\","
                + "          \"branchCode\": 66,"
                + "          \"invoice\": 1,"
                + "          \"policySequenceNumber\": \"29861415248\","
                + "          \"documentType\": \"CC\","
                + "          \"identificationNumber\": \"1023931865\","
                + "          \"productCode\": 72198,"
                + "          \"collectionCode\": \"CC\","
                + "          \"keyManager\": 1522,"
                + "          \"installmentNumber\": 1,"
                + "          \"year\": 1,"
                + "          \"sectionCode\": 34,"
                + "          \"policyNumber\": \"1522524308801\","
                + "          \"debtValue\": 18513842,"
                + "          \"premiumAmount\": 17541190,"
                + "          \"companyCode\": 2,"
                + "          \"companyName\": \"COMPANIA SEGUROS BOLIVAR S.A.\","
                + "          \"validityDate\": \"2023-07-31\","
                + "          \"dueDate\": \"2025-01-25\""
                + "        }"
                + "      ]"
                + "    }"
                + "  ]"
                + "}";

        Mockito.when(exchangeFunction.exchange(any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .body(mockResponseJson)
                        .build()));

        SimonDebtDTO simonDebtDTO = new SimonDebtDTO();
        simonDebtDTO.setReference("1522524308801");
        simonDebtDTO.setOperationType(0);
        simonDebtDTO.setChannel(0);
        simonDebtDTO.setInvoice(1);

        UserBasicInfoDTO userBasicInfoDTO = new UserBasicInfoDTO();
        userBasicInfoDTO.setDocument("1023931865");
        userBasicInfoDTO.setDocumentType("CC");
        userBasicInfoDTO.setEmail("test@example.com");

        var response = polizaWorldService.getDeudaSimon(userBasicInfoDTO, simonDebtDTO);
        System.out.println(response);

        Assertions.assertNotNull(response, "La respuesta no debería ser nula.");
        Assertions.assertNotNull(response.getBody(), "El cuerpo de la respuesta no debería ser nulo.");
        ConsultarDeudaSimonResponse body = (ConsultarDeudaSimonResponse) response.getBody();
        Assertions.assertFalse(body.getDebts().isEmpty(), "La lista de deudas no debería estar vacía.");
        Assertions.assertEquals("1522524308801", body.getDebts().get(0).getReference(), "La referencia no coincide.");
    }
    @Test
    void whenGetDeudaSimonThrowsUnexpectedExceptionThenReturnErrorResponse() {
        Mockito.when(polizaWorldService.getWebClient()).thenReturn(webClient);
        Mockito.when(exchangeFunction.exchange(any(ClientRequest.class)))
                .thenThrow(new RuntimeException("Unexpected error occurred"));

        SimonDebtDTO simonDebtDTO = new SimonDebtDTO();
        simonDebtDTO.setReference("3");
        simonDebtDTO.setOperationType(1);
        simonDebtDTO.setChannel(1);
        simonDebtDTO.setInvoice(0);

        UserBasicInfoDTO userBasicInfoDTO = new UserBasicInfoDTO();
        userBasicInfoDTO.setDocument("12312");
        userBasicInfoDTO.setDocumentType("CC");
        userBasicInfoDTO.setEmail("wqewqdsa");

        var response = polizaWorldService.getDeudaSimon(userBasicInfoDTO, simonDebtDTO);

        Assertions.assertNotNull(response);

        Assertions.assertFalse(response.getErrors().isEmpty());
    }

    @Test
    void whenGetPolizasThenReturnSaludPolizasByCLient() {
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
                        .body("[\n" +
                                "   {\n" +
                                "      \"nombreMundo\":\"SALUD-VIDA\",\n" +
                                "      \"subMundos\":[\n" +
                                "         {\n" +
                                "            \"nombreSubMundo\":\"SALUD\",\n" +
                                "            \"riesgos\":[\n" +
                                "               {\n" +
                                "                  \"nombreRiesgo\":\"GUILLERMO ALBERTO CRUZ ALEMAN\",\n" +
                                "                  \"aliasRiesgo\":\"Mi seguro de salud\",\n" +
                                "                  \"identificacionRiesgo\":\"79782673\",\n" +
                                "                  \"polizas\":[\n" +
                                "                     {\n" +
                                "                        \"codCia\":2,\n" +
                                "                        \"codSecc\":\"34\",\n" +
                                "                        \"nombreSecc\":\"SALUD\",\n" +
                                "                        \"codRamo\":87,\n" +
                                "                        \"nombreProducto\":\"BIENESTAR Y SALUD PARA DISFRUTAR\",\n" +
                                "                        \"codSubProducto\":null,\n" +
                                "                        \"nombreSubProducto\":null,\n" +
                                "                        \"rol\":\"1\",\n" +
                                "                        \"poliza\":1004696199104,\n" +
                                "                        \"polizaFlotante\":null,\n" +
                                "                        \"numeroSecuenciaPoliza\":29812835541,\n" +
                                "                        \"polizaAnterior\":\"1004696199103\",\n" +
                                "                        \"fechaVencimiento\":\"2025-11-01T00:00:00.000-05:00\",\n" +
                                "                        \"indicadorColorDiasVigencia\":true,\n" +
                                "                        \"porcentageVigencia\":82.46575342465754,\n" +
                                "                        \"fechaVigencia\":\"2024-11-01T00:00:00.000-05:00\",\n" +
                                "                        \"valorTotalAsegurado\":1000000000,\n" +
                                "                        \"tipoCarnet\":\"S\",\n" +
                                "                        \"endoso\":\"0\",\n" +
                                "                        \"numeroRiesgo\":\"1\",\n" +
                                "                        \"polizaFinanciada\":false,\n" +
                                "                        \"renovacionAutomatica\":true,\n" +
                                "                        \"ciudadInmueble\":null,\n" +
                                "                        \"desCiudadInmueble\":null,\n" +
                                "                        \"tomador\":null,\n" +
                                "                        \"tipoPlanAuto\":null,\n" +
                                "                        \"tipoCobroPoliza\":\"CC-CAJA DE LA COMPANIA\",\n" +
                                "                        \"canalDesctoPoliza\":null\n" +
                                "                     }\n" +
                                "                  ]\n" +
                                "               },\n" +
                                "               {\n" +
                                "                  \"nombreRiesgo\":\"LAURA MERCEDES MOGOLLON ECHEVERRY\",\n" +
                                "                  \"aliasRiesgo\":\"Mi seguro de salud\",\n" +
                                "                  \"identificacionRiesgo\":\"52698280\",\n" +
                                "                  \"polizas\":[\n" +
                                "                     {\n" +
                                "                        \"codCia\":2,\n" +
                                "                        \"codSecc\":\"34\",\n" +
                                "                        \"nombreSecc\":\"SALUD\",\n" +
                                "                        \"codRamo\":90,\n" +
                                "                        \"nombreProducto\":\"SALUD A SU MEDIDA\",\n" +
                                "                        \"codSubProducto\":null,\n" +
                                "                        \"nombreSubProducto\":null,\n" +
                                "                        \"rol\":\"1\",\n" +
                                "                        \"poliza\":1141000000201,\n" +
                                "                        \"polizaFlotante\":null,\n" +
                                "                        \"numeroSecuenciaPoliza\":29816675880,\n" +
                                "                        \"polizaAnterior\":null,\n" +
                                "                        \"fechaVencimiento\":\"2025-12-05T00:00:00.000-05:00\",\n" +
                                "                        \"indicadorColorDiasVigencia\":true,\n" +
                                "                        \"porcentageVigencia\":73.15068493150685,\n" +
                                "                        \"fechaVigencia\":\"2024-12-04T00:00:00.000-05:00\",\n" +
                                "                        \"valorTotalAsegurado\":0,\n" +
                                "                        \"tipoCarnet\":\"S\",\n" +
                                "                        \"endoso\":\"1\",\n" +
                                "                        \"numeroRiesgo\":\"1\",\n" +
                                "                        \"polizaFinanciada\":false,\n" +
                                "                        \"renovacionAutomatica\":true,\n" +
                                "                        \"ciudadInmueble\":null,\n" +
                                "                        \"desCiudadInmueble\":null,\n" +
                                "                        \"tomador\":null,\n" +
                                "                        \"tipoPlanAuto\":null,\n" +
                                "                        \"tipoCobroPoliza\":\"DB-DEBITO AUTOMATICO\",\n" +
                                "                        \"canalDesctoPoliza\":{\n" +
                                "                           \"codigo\":\"3\",\n" +
                                "                           \"valor\":\"CUENTA DE AHORROS\"\n" +
                                "                        }\n" +
                                "                     }\n" +
                                "                  ]\n" +
                                "               }\n" +
                                "            ]\n" +
                                "         }\n" +
                                "      ]\n" +
                                "   }\n" +
                                "]")
                        .build()));
        Mockito.when(bcProductRepository.findAll()).thenReturn(subProductInfo);
        var response = polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID);
        Assertions.assertFalse(response.isHasErrors());
    }

}
