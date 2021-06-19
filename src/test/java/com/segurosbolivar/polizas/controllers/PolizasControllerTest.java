package com.segurosbolivar.polizas.controllers;

import com.segurosbolivar.polizas.domain.dto.UserBasicInfoDTO;
import com.segurosbolivar.polizas.domain.dto.base.BaseDTO;
import com.segurosbolivar.polizas.domain.dto.base.ResponseDTO;
import com.segurosbolivar.polizas.services.PolizaWorldService;
import com.segurosbolivar.polizas.services.impl.ProfileServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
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
        ResponseEntity<ResponseDTO<BaseDTO>> responseEntity = polizasController.getPolizas(DOCUMENT_TYPE, DOCUMENT_ID, TOKEN_TEST);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
    }

    @Test
    void whenGetPolizasMoc_thenResponseOkReturn() throws Exception
    {
        ResponseEntity<ResponseDTO<BaseDTO>> responseEntityOne = polizasController.getPolizasMock(DOCUMENT_TYPE, DOCUMENT_ID, TOKEN_TEST);
        assertEquals(HttpStatus.OK, responseEntityOne.getStatusCode());

        ResponseEntity<ResponseDTO<BaseDTO>> responseEntityTwo = polizasController.getPolizasMock(DOCUMENT_TYPE, DOCUMENT_ID_ONE,  TOKEN_TEST);
        assertEquals(HttpStatus.OK, responseEntityTwo.getStatusCode());

        ResponseEntity<ResponseDTO<BaseDTO>> responseEntityThree = polizasController.getPolizasMock(DOCUMENT_TYPE, DOCUMENT_ID_TWO, TOKEN_TEST);
        assertEquals(HttpStatus.OK, responseEntityThree.getStatusCode());
    }

    @Test
    void whenGetPolizas_thenResponseFailReturn() throws Exception
    {
        Mockito.when(polizaWorldService.getPolizasBolivarWorlds(DOCUMENT_TYPE, DOCUMENT_ID)).thenThrow(RuntimeException.class);
        ResponseEntity<ResponseDTO<BaseDTO>> responseEntityBadRequest = polizasController.getPolizas(DOCUMENT_TYPE, DOCUMENT_ID, TOKEN_TEST);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, responseEntityBadRequest.getStatusCode());
    }

}
