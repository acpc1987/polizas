package com.segurosbolivar.blog.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.segurosbolivar.common.APIResponse;
import com.segurosbolivar.common.ConstantesShoppingCar;
import com.segurosbolivar.common.ErrorResponse;
import com.segurosbolivar.common.enumerations.ResponseType;
import com.segurosbolivar.common.enumerations.ShoppingCarTransationStatus;
import com.segurosbolivar.shoppingcar.domain.dto.SendNotificationAPIRequestDTO;
import com.segurosbolivar.shoppingcar.integration.CalculatePriceNotificationIntegration;
import com.segurosbolivar.shoppingcar.integration.NotificationIntegration;

@Service
public class NotificacionesService {
    private static final Logger logger = (Logger) LoggerFactory.getLogger(NotificacionesService.class);
    @Autowired
    private NotificationIntegration notificationIntegration;
    @Value("${paramAwsParametersNoficadorTransversalUrlEndPoint}")
    private String urlNotificadorTransversal;
    @Value("${paramAwsParametersNoficadorTransversalUrlVisitUs}")
    private String urlNotificadorTransversalVisitanos;

    public APIResponse sendNotificationTemplate(SendNotificationAPIRequestDTO requestBody) {
        APIResponse response = new APIResponse();
        try {
            response = notificationIntegration.sendNotificationTemplate(urlNotificadorTransversal, requestBody);
            response.setStatus(ConstantesShoppingCar.OK_RESPONSE);
        } catch (final Exception e) {
            final String message = "Ocurrio un error inesperado enviando la notificación";
            response.setMessages(message);
            response.setError(new ErrorResponse(ResponseType.EXCEPTION.getValue(), ResponseType.EXCEPTION.getCode()));
            response.setStatus(ConstantesShoppingCar.ERROR_RESPONSE);
            logger.error(message, e);
        }
        return response;
    }

    public void sendNotificationActivationPlan(String userMail,String userName ) {
       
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

        sendNotificationTemplate(requestBody);
    }

    public void sendNotificationToCalculatePrice(int estadoTransaccionId,String email, String idAvaluo, String downLoadLink,
                                                 String publishPropertyLink, String homeLink, String homeAppraisal)
    {
        CalculatePriceNotificationIntegration service = new CalculatePriceNotificationIntegration();
        String templateSuccessPayment = "qa-notification-appraisal-download-report";
        String templatePendingPayment = "qa-notification-appraisal-pending-payment";
        String templateDeclinedPayment = "qa-notification-appraisal-declined-payment";

        if( estadoTransaccionId == ShoppingCarTransationStatus.EFECTIVAS.getId() )
        {
            service.sendEmailNotification(email,templateSuccessPayment,
                    "{\"DOWNLOAD_LINK\":\""+downLoadLink+"\"," +
                            "\"PUBLISH_PROPERTY_LINK\":\""+publishPropertyLink+"\", " +
                            "\"HOME_LINK\":\""+homeLink+"\"}");
        }
        else if( estadoTransaccionId == ShoppingCarTransationStatus.PAGO_PENDIENTE.getId() )
        {
            service.sendEmailNotification(email,templatePendingPayment,
                    "{\"HOME_APPRAISAL\":\""+homeAppraisal+"\", " +
                            "\"HOME_LINK\":\""+homeLink+"\"}");
        }
        else if( estadoTransaccionId == ShoppingCarTransationStatus.PAGO_RECHAZADO.getId())
        {
            service.sendEmailNotification(email,templateDeclinedPayment,
                    "{\"RETRY_PAYMENT\":\"Prueba test\", \"HOME_LINK\":\""+homeLink+"\"}");
        }
    }
}
