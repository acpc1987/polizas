package com.segurosbolivar.polizas.controllers;

import com.segurosbolivar.polizas.domain.dto.UserBasicInfoDTO;
import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import com.segurosbolivar.polizas.domain.dto.base.ResponseDTO;
import com.segurosbolivar.polizas.services.PolizaWorldService;
import com.segurosbolivar.polizas.services.impl.ProfileServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;

class PolizasControllerTest
{
    private PolizaWorldService polizaWorldService;
    private PolizasController polizasController;
    private ProfileServiceImpl profileService;
    UserBasicInfoDTO userBasicInfoDTO;

    private static final String DOCUMENT_TYPE = "CC";
    private static final String DOCUMENT_ID   = "00001";
    private static final String EMAIL         = "jhon@doe.com";

    private static final String DOCUMENT_ID_ONE   = "70253162";
    private static final String DOCUMENT_ID_TWO   = "74187593";

    private static final String TOKEN_TEST        = "xxoooo0000";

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
        Mockito.when(polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID)).thenReturn(new ResponseDTO<>());
        Mockito.when(profileService.getProfileInfoFromToken(TOKEN_TEST)).thenReturn(userBasicInfoDTO);
        ResponseEntity<ResponseDTO<BaseDTO>> responseEntity = polizasController.getPolizasFuture(TOKEN_TEST, anyString());
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
    }

    @Test
    void whenGetPolizasFuture_thenResponseFailReturn() throws Exception
    {
        Mockito.when(polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID)).thenThrow(RuntimeException.class);
        ResponseEntity<ResponseDTO<BaseDTO>> responseEntityBadRequest = polizasController.getPolizasFuture(TOKEN_TEST, anyString());
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, responseEntityBadRequest.getStatusCode());
    }

}
