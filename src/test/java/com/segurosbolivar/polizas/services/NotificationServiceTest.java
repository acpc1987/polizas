package com.segurosbolivar.polizas.services;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import com.segurosbolivar.common.APIResponse;
import com.segurosbolivar.common.ConstantesShoppingCar;
import com.segurosbolivar.polizas.domain.dto.SendNotificationAPIRequestDTO;
import com.segurosbolivar.polizas.integration.NotificationIntegration;

@RunWith(SpringRunner.class)
@SpringBootTest
public class NotificationServiceTest {
    
    @MockBean()
    private NotificationIntegration notificationIntegrationMock;
    

    @Autowired
    NotificacionesService notificacionesService;


    @Value("${paramAwsParametersNoficadorTransversalUrlEndPoint}")
    private String urlNotificadorTransversal;
    @Value("${paramAwsParametersNoficadorTransversalUrlVisitUs}")
    private String urlNotificadorTransversalVisitanos;


  @Test
  public void sendNotificationTemplate() throws Exception {

    String userName = "Nombre Prueba";
    String userMail = "correo@gmail.com";
    SendNotificationAPIRequestDTO requestBody = new SendNotificationAPIRequestDTO();
    String[] ccEmails = {};
    String[] reaplyTo = {};
    String[] toEmails = { userMail };
    requestBody.setCc_emails(ccEmails);
    requestBody.setFrom("noresponder@ciencuadras.com");
    requestBody.setReaply_to(reaplyTo);
    requestBody.setTemplate_name(ConstantesShoppingCar.TEMPLATE_DEACTIVATION_PLAN);
    String templateVars = "{ \"NAME_CLIENT\":\"" + userName + "\", \"URL_VISIT_US\":\"" + urlNotificadorTransversalVisitanos + "\"}";
    requestBody.setTemplate_vars(templateVars);
    requestBody.setTo_emails(toEmails);

    APIResponse response = new APIResponse();
    response.setMessages("OK");
    response.setStatus(ConstantesShoppingCar.OK_RESPONSE);
    
    Mockito.when(notificationIntegrationMock.sendNotificationTemplate(urlNotificadorTransversal,
    requestBody)).thenReturn(response);
    
    notificacionesService.sendNotificationTemplate(requestBody);
    verify(notificationIntegrationMock, times(1)).sendNotificationTemplate(urlNotificadorTransversal,requestBody);
  }


  @Test
  public void sendNotificationTemplateError() throws Exception {

    String userName = "Nombre Prueba";
    String userMail = "correo@gmail.com";
    SendNotificationAPIRequestDTO requestBody = new SendNotificationAPIRequestDTO();
    String[] ccEmails = {};
    String[] reaplyTo = {};
    String[] toEmails = { userMail };
    requestBody.setCc_emails(ccEmails);
    requestBody.setFrom("noresponder@ciencuadras.com");
    requestBody.setReaply_to(reaplyTo);
    requestBody.setTemplate_name(ConstantesShoppingCar.TEMPLATE_DEACTIVATION_PLAN);
    String templateVars = "{ \"NAME_CLIENT\":\"" + userName + "\", \"URL_VISIT_US\":\"" + urlNotificadorTransversalVisitanos + "\"}";
    requestBody.setTemplate_vars(templateVars);
    requestBody.setTo_emails(toEmails);

    APIResponse response = new APIResponse();
    response.setMessages("OK");
    response.setStatus(ConstantesShoppingCar.OK_RESPONSE);
    
    Mockito.when(notificationIntegrationMock.sendNotificationTemplate(urlNotificadorTransversal,
    requestBody)).thenReturn(response);
    
    notificacionesService.sendNotificationTemplate(requestBody);
    verify(notificationIntegrationMock, times(1)).sendNotificationTemplate(urlNotificadorTransversal,requestBody);
  }
}
