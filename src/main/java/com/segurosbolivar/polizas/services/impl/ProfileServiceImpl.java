package com.segurosbolivar.polizas.services.impl;

import com.segurosbolivar.polizas.domain.dto.UserBasicInfoDTO;
import com.segurosbolivar.polizas.domain.dto.base.ResponseDTO;
import com.segurosbolivar.polizas.services.ProfileService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class ProfileServiceImpl implements ProfileService
{
    private static final String MIME_TYPE            = "application/json";
    private static final String AUTHORIZATION        = "Authorization";
    @Value("${endPointProfile}")
    private String endPointProfile;

    private static final Logger LOG                  = LoggerFactory.getLogger(ProfileServiceImpl.class);

    @Override
    public UserBasicInfoDTO getProfileInfoFromToken(String token)
    {
        Map<String, String> body = new HashMap<>();
        body.put("token", token);

            var response = getWebClient().post().
                    uri(endPointProfile).
                    header(AUTHORIZATION, token).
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
