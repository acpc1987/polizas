package com.segurosbolivar.polizas.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.segurosbolivar.common.ConstantesProfile;
import com.segurosbolivar.common.enumerations.ResponseType;
import com.segurosbolivar.polizas.integration.ProfileIntegration;
import com.segurosbolivar.polizas.integration.payload.ProfileAPIResponse;
import com.segurosbolivar.polizas.integration.payload.ProfileAPIResponseAdd;
import com.segurosbolivar.polizas.integration.payload.ProfileAPIResponseDelete;

@Service("PolizasService")
public class PolizasService {

    private static final Logger logger = (Logger) LoggerFactory.getLogger(PolizasService.class);

   /*  @Autowired
    private ProfileIntegration shoppingCarIntegration;

    @Value("${paramAwsParametersProfileUrlIntegration}")
    private String urlSoppingCarIntegration;
    @Value("${paramAwsParametersProfileTokenIntegration}")
    private String tokenSoppingCarIntegration;


    public ProfileAPIResponse getAllProducts() {
        ProfileAPIResponse response = null;

        try {
            response = shoppingCarIntegration.getAllProducts(urlSoppingCarIntegration,tokenSoppingCarIntegration);
        } catch (Exception e) {
            response = new ProfileAPIResponse();
            String message = "Ocurrio un error inesperado consultado todos los productos";
            response.setCode(ResponseType.EXCEPTION.getCode());
            String[] messageArray = new String[1];
            response.setStatus(ConstantesProfile.ERROR_RESPONSE);
            messageArray[0] = message;
            response.setMessages(messageArray);
            response.setType(ResponseType.EXCEPTION.getValue());
            logger.error(e.getMessage(), e);
        }
            return response;

    }

    public ProfileAPIResponseAdd addProductsProfile(AddProductAPIRequestDTO requestBody) {
        ProfileAPIResponseAdd response = null;
        try {
            response = shoppingCarIntegration.addProductsProfile(urlSoppingCarIntegration,tokenSoppingCarIntegration,
                    requestBody);
        } catch (Exception e) {
            response = new ProfileAPIResponseAdd();
            String message = e.getMessage();
            response.setCode(ResponseType.EXCEPTION.getCode());
            String[] messageArray = new String[1];
            response.setStatus(ConstantesProfile.ERROR_RESPONSE);
            messageArray[0] = message;
            response.setMessages(messageArray);
            response.setType(ResponseType.EXCEPTION.getValue());
            logger.error(message, e);
        }
        return response;

    }

    public ProfileAPIResponseDelete deleteProductsProfile(DeleteProductAPIRequestDTO requestBody) {
        ProfileAPIResponseDelete response = null;
        try {
                requestBody.setQuantity(0);
                response = shoppingCarIntegration.deleteProductsProfile(urlSoppingCarIntegration,tokenSoppingCarIntegration,
                        requestBody);
        } catch (Exception e) {
            response = new ProfileAPIResponseDelete();
            String message = e.getMessage();
            response.setCode(ResponseType.EXCEPTION.getCode());
            String[] messageArray = new String[1];
            response.setStatus(ConstantesProfile.ERROR_RESPONSE);
            messageArray[0] = message;
            response.setMessages(messageArray);
            response.setType(ResponseType.EXCEPTION.getValue());
            logger.error(message, e);
        }
        return response;

    }

    public ProfileAPIResponseAdd getActualProductsByIdExternalUserId(String idCliente) {
        ProfileAPIResponseAdd response = null;
        try {
            response = shoppingCarIntegration.getActualProductsByIdExternalUserId(urlSoppingCarIntegration,tokenSoppingCarIntegration,
                    idCliente);
        } catch (Exception e) {
            response = new ProfileAPIResponseAdd();
            String message = "Ocurrio un error adicionando los productos";
            response.setCode(ResponseType.EXCEPTION.getCode());
            String[] messageArray = new String[1];
            response.setStatus(ConstantesProfile.ERROR_RESPONSE);
            messageArray[0] = message;
            response.setMessages(messageArray);
            response.setType(ResponseType.EXCEPTION.getValue());
            logger.error(message, e);
        }
        return response;

    } */


}
