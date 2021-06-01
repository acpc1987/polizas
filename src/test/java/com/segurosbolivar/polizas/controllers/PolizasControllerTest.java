package com.segurosbolivar.polizas.controllers;

import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import com.segurosbolivar.polizas.domain.dto.base.ResponseDTO;
import com.segurosbolivar.polizas.services.PolizaWorldService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.jupiter.api.Assertions.assertEquals;

@RunWith(SpringRunner.class)
@SpringBootTest
class PolizasControllerTest
{
    private PolizaWorldService polizaWorldService;
    private PolizasController polizasController;

    private static final String DOCUMENT_TYPE = "CC";
    private static final String DOCUMENT_ID = "00001";

    private static final String DOCUMENT_ID_ONE   = "70253162";
    private static final String DOCUMENT_ID_TWO   = "74187593";

    @BeforeEach
    void setUp()
    {
        polizaWorldService = Mockito.mock(PolizaWorldService.class);
        polizasController = new PolizasController(polizaWorldService);
    }
    @Test
    void whenGetPolizas_thenResponseOkReturn() throws Exception
    {
        Mockito.when(polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID)).thenReturn(new ResponseDTO<>());
        ResponseEntity<ResponseDTO<BaseDTO>> responseEntity = polizasController.getPolizas(DOCUMENT_TYPE, DOCUMENT_ID);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
    }

    @Test
    void whenGetPolizasMoc_thenResponseOkReturn() throws Exception
    {
        ResponseEntity<ResponseDTO<BaseDTO>> responseEntityOne = polizasController.getPolizasMock(DOCUMENT_TYPE, DOCUMENT_ID);
        assertEquals(HttpStatus.OK, responseEntityOne.getStatusCode());

        ResponseEntity<ResponseDTO<BaseDTO>> responseEntityTwo = polizasController.getPolizasMock(DOCUMENT_TYPE, DOCUMENT_ID_ONE);
        assertEquals(HttpStatus.OK, responseEntityTwo.getStatusCode());

        ResponseEntity<ResponseDTO<BaseDTO>> responseEntityThree = polizasController.getPolizasMock(DOCUMENT_TYPE, DOCUMENT_ID_TWO);
        assertEquals(HttpStatus.OK, responseEntityThree.getStatusCode());
    }

    @Test
    void whenGetPolizas_thenResponseFailReturn() throws Exception
    {
        Mockito.when(polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID)).thenThrow(RuntimeException.class);
        ResponseEntity<ResponseDTO<BaseDTO>> responseEntityBadRequest = polizasController.getPolizas(DOCUMENT_TYPE, DOCUMENT_ID);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, responseEntityBadRequest.getStatusCode());
    }

}
