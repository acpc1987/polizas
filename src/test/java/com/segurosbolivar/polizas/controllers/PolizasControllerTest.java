package com.segurosbolivar.polizas.controllers;

import com.bolivar.error.handling.constants.TipoErrorEnum;
import com.bolivar.error.handling.exception.BolivarBusinessException;
import com.bolivar.error.handling.model.ExceptionDetailModel;
import com.segurosbolivar.polizas.domain.dto.UserBasicInfoDTO;
import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import com.segurosbolivar.polizas.domain.dto.base.ResponseDTO;
import com.segurosbolivar.polizas.domain.dto.model.SoatRequest;
import com.segurosbolivar.polizas.services.PolizaWorldService;
import com.segurosbolivar.polizas.services.impl.ProfileServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PolizasControllerTest
{
    private PolizaWorldService polizaWorldService;
    private PolizasController polizasController;
    private ProfileServiceImpl profileService;
    UserBasicInfoDTO userBasicInfoDTO;

    private static final String DOCUMENT_TYPE = "CC";
    private static final String DOCUMENT_ID   = "00001";
    private static final String EMAIL         = "jhon@doe.com";
    private static final String TOKEN_TEST = "xxoooo0000";
    private static final String TOKEN = "token-test";

    @BeforeEach
    void setUp()
    {
        userBasicInfoDTO = new UserBasicInfoDTO();
        userBasicInfoDTO.setEmail(EMAIL);
        userBasicInfoDTO.setDocument(DOCUMENT_ID);
        userBasicInfoDTO.setDocumentType(DOCUMENT_TYPE);
        polizaWorldService = Mockito.mock(PolizaWorldService.class);
        profileService     = Mockito.mock(ProfileServiceImpl.class);
        polizasController  = new PolizasController(polizaWorldService, profileService);
        Mockito.when(profileService.getProfileInfoFromToken(TOKEN)).thenReturn(new UserBasicInfoDTO());
    }
    @Test
    void whenGetPolizas_thenResponseOkReturn() throws Exception
    {
        Mockito.when(polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID)).thenReturn(new ResponseDTO<>());
        Mockito.when(profileService.getProfileInfoFromToken(TOKEN_TEST)).thenReturn(userBasicInfoDTO);
        ResponseEntity<ResponseDTO<BaseDTO>> responseEntity = polizasController.getPolizas(TOKEN_TEST);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
    }

    @Test
    void whenGetPolizas_thenResponseFailReturn() throws Exception
    {
        Mockito.when(polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID)).thenThrow(RuntimeException.class);
        ResponseEntity<ResponseDTO<BaseDTO>> responseEntityBadRequest = polizasController.getPolizas(TOKEN_TEST);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, responseEntityBadRequest.getStatusCode());
    }
    @Test
    void whenGetPolizasFuture_thenResponseOkReturn() throws Exception
    {
        Mockito.when(polizaWorldService.getPolizasFuture(anyString(), anyString(), anyString())).thenReturn(new ResponseDTO<>());
        Mockito.when(profileService.getProfileInfoFromToken(TOKEN_TEST)).thenReturn(userBasicInfoDTO);
        ResponseEntity<ResponseDTO<BaseDTO>> responseEntity = polizasController.getPolizasFuture(TOKEN_TEST, "2024-01-01");
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
    }

    @Test
    void whenGetPolizasFuture_thenResponseFailReturn() throws Exception
    {
        Mockito.when(polizaWorldService.getPolizasFuture(anyString(), anyString(), anyString())).thenThrow(RuntimeException.class);
        ResponseEntity<ResponseDTO<BaseDTO>> responseEntityBadRequest = polizasController.getPolizasFuture(TOKEN_TEST, "2024-01-01");
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, responseEntityBadRequest.getStatusCode());
    }

    @Test
    void whenGetPolizasClienteV3_thenResponseOkReturn() throws Exception
    {
        Mockito.when(polizaWorldService.getPolizasClienteV3(anyString(), anyString(), anyString())).thenReturn(new ResponseDTO<>());
        Mockito.when(profileService.getProfileInfoFromToken(TOKEN_TEST)).thenReturn(userBasicInfoDTO);
        ResponseEntity<ResponseDTO<BaseDTO>> responseEntity = polizasController.getPolizasClienteV3(TOKEN_TEST, "2024-01-01");
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
    }

    @Test
    void whenGetPolizasClienteV3_thenResponseFailReturn() throws Exception
    {
        Mockito.when(polizaWorldService.getPolizasClienteV3(anyString(), anyString(), anyString())).thenThrow(RuntimeException.class);
        ResponseEntity<ResponseDTO<BaseDTO>> responseEntityBadRequest = polizasController.getPolizasClienteV3(TOKEN_TEST, "2024-01-01");
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, responseEntityBadRequest.getStatusCode());
    }

    @Test
    void whenGetPolizasClienteV3WithoutFechaCorte_thenResponseOkReturn() throws Exception
    {
        Mockito.when(polizaWorldService.getPolizasClienteV3(anyString(), anyString(), anyString())).thenReturn(new ResponseDTO<>());
        Mockito.when(profileService.getProfileInfoFromToken(TOKEN_TEST)).thenReturn(userBasicInfoDTO);
        ResponseEntity<ResponseDTO<BaseDTO>> responseEntity = polizasController.getPolizasClienteV3(TOKEN_TEST, null);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
    }

    @Test
    void whenGetPolizasClienteV3WithEmptyFechaCorte_thenResponseOkReturn() throws Exception
    {
        Mockito.when(polizaWorldService.getPolizasClienteV3(anyString(), anyString(), anyString())).thenReturn(new ResponseDTO<>());
        Mockito.when(profileService.getProfileInfoFromToken(TOKEN_TEST)).thenReturn(userBasicInfoDTO);
        ResponseEntity<ResponseDTO<BaseDTO>> responseEntity = polizasController.getPolizasClienteV3(TOKEN_TEST, "");
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
    }

    @Test
    public void whenGetPolizaBase64ToPDF_OK() {
        SoatRequest body = new SoatRequest();
        body.setCompania("3");
        body.setEndoso("0");
        body.setNumeroPoliza("1004100067703");
        body.setRamo("315");
        body.setRiesgo("1");
        body.setSeccion("310");
        body.setSecuPoliza("29744807723");
        body.setTipoPoliza("0");
        body.setUsuario("87911230");
        Mockito.when(polizaWorldService.getPolizasBase64ToPDF(body)).thenReturn("ghsgdhsdghsdghsdg");
        ResponseEntity<String> aBytesOfPDFResponse = polizasController.getPolizaBase64ToPDF(body, TOKEN);
        assertEquals(HttpStatus.OK, aBytesOfPDFResponse.getStatusCode());
    }

    @Test
    void whenGetPolizaBase64ToPDF_Exception() {

        BolivarBusinessException ex = BolivarBusinessException
                .builder()
                .categoria(TipoErrorEnum.NEGOCIO)
                .codigo("EN01")
                .mensaje("ERROR")
                .errores(Arrays.asList(ExceptionDetailModel.builder().descripcion("ERROR").build())).build();

        Mockito.when(polizaWorldService.getPolizasBase64ToPDF(Mockito.any())).thenThrow(ex);

        BolivarBusinessException exception = assertThrows(BolivarBusinessException.class, ()
                -> polizasController.getPolizaBase64ToPDF(new SoatRequest(), TOKEN));
        assertEquals("ERROR", exception.getMensaje());
    }
    @Test
    public void whenGetDebtService_OK() {
        Mockito.when(polizaWorldService.getDeudaSimon(Mockito.any(), Mockito.any())).thenReturn(new ResponseDTO<>());
        ResponseEntity<ResponseDTO<BaseDTO>> aBytesOfPDFResponse = polizasController.getDeudaSimon(Mockito.any(), TOKEN);
        assertEquals(HttpStatus.OK, aBytesOfPDFResponse.getStatusCode());
    }

    @Test
    void whenGetDebtService_Exception() {
        Mockito.when(polizaWorldService.getDeudaSimon(Mockito.any(), Mockito.any())).thenThrow(RuntimeException.class);
        ResponseEntity<ResponseDTO<BaseDTO>> responseEntityBadRequest = polizasController.getDeudaSimon(Mockito.any(), TOKEN_TEST);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, responseEntityBadRequest.getStatusCode());
    }
}
