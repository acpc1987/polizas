package com.segurosbolivar.polizas.domain.dto.base;

import org.junit.Assert;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertTrue;

@RunWith(SpringRunner.class)
@SpringBootTest
class ResponseDTOTest
{


    @BeforeEach
    void setUp()
    {

    }

    @Test
    void whenAddError_thenReturnHasError()
    {
        ErrorDTO errorDTO = new ErrorDTO("error.code.test.one","test description");
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.addError(errorDTO);
        assertTrue(responseDTO.isHasErrors());
    }

    @Test
    void whenGetError_thenReturnNotNull()
    {
        ErrorDTO errorDTO = new ErrorDTO("error.code.test.two","test description two");
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.addError(errorDTO);
        List<ErrorDTO> errorsList = new ArrayList<>();
        errorsList.add(new ErrorDTO("error.code.test.three","test description three"));
        responseDTO.setErrors(errorsList);
        responseDTO.addErrors(errorsList);
        Assert.assertNotNull(responseDTO.getErrors());
    }

    @Test
    void whenGetBody_thenReturnNotNull()
    {
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setBody(new ArrayList<>());
        Assert.assertNotNull(responseDTO.getBody());
    }

    @Test
    void whenGetRawBody_thenReturnNotNull()
    {
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setRawBody("{rawbody:test}");
        Assert.assertNotNull(responseDTO.getRawBody());
    }

}
