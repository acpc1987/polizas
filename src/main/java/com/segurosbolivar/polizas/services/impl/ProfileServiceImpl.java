package com.segurosbolivar.polizas.services.impl;

import com.segurosbolivar.polizas.domain.dto.UserBasicInfoDTO;
import com.segurosbolivar.polizas.domain.dto.base.ResponseDTO;
import com.segurosbolivar.polizas.services.ProfileService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * <br>ProfileServiceImpl.<br/>
 *
 * @author DREAMCODE
 * @since 18/06/2021
 * @version 1.0
 * Historia de Modificaciones
 * ---------------------------
 * Autor              Fecha          Modificacion
 * DREAMCODE         18/06/2021      Creaci\u00f3n
 * -----------------  -------------- ----------------------------
 */
@Service
public class ProfileServiceImpl implements ProfileService
{
    private static final String MIME_TYPE            = "application/json";
    private static final String AUTHORIZATION        = "authorization";
    @Value("${endPointProfile}")
    private String endPointProfile;
    @Value("${endPointProfilePath}")
    private String endPointProfilePath;

    private static final Logger LOG                  = LogManager.getLogger(ProfileServiceImpl.class);

    @Override
    public UserBasicInfoDTO getProfileInfoFromToken(String token)
    {
        Map<String, String> body = new HashMap<>();
        body.put("token", token);

        LOG.info("URL {}", endPointProfile.concat(endPointProfilePath));
        LOG.info("TOKEN {}", token);
            var response = getWebClient().post().
                    uri(endPointProfile.concat(endPointProfilePath)).
                    //header(AUTHORIZATION, token).
                    body(BodyInserters.fromValue(token)).
                    retrieve().bodyToMono(ResponseDTO.class).block();

            LinkedHashMap<String, String> userBasicInfoMap = (LinkedHashMap) response.getBody();
            UserBasicInfoDTO userBasicInfoDTO = new UserBasicInfoDTO();
            userBasicInfoDTO.setDocument(userBasicInfoMap.get("document"));
            userBasicInfoDTO.setDocumentType(userBasicInfoMap.get("documentType"));
            userBasicInfoDTO.setEmail(userBasicInfoMap.get("email"));
            return userBasicInfoDTO;
    }

    public WebClient getWebClient()
    {
        return WebClient.builder()
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MIME_TYPE)
                .build();
    }
}
