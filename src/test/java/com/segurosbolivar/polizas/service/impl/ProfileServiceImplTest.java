package com.segurosbolivar.polizas.service.impl;

import com.segurosbolivar.polizas.services.ProfileService;
import com.segurosbolivar.polizas.services.impl.PolizaWorldServiceImpl;
import com.segurosbolivar.polizas.services.impl.ProfileServiceImpl;
import org.junit.Assert;
import org.junit.jupiter.api.BeforeEach;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.ExchangeFunction;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RunWith(SpringRunner.class)
@SpringBootTest
class ProfileServiceImplTest
{
    ProfileServiceImpl profileService;
    private WebClient webClient;
    private static final String CONTENT_TYPE = "content-type";
    private static final String APP_JSON     = "application/json";
    private static final String TOKEN_TEST   = "xxoooo0000";
    @Mock
    private              ExchangeFunction    exchangeFunction;

    @BeforeEach
    void setUp()
    {
        profileService = Mockito.spy(new ProfileServiceImpl());
        webClient      = WebClient.builder().exchangeFunction(exchangeFunction).build();
        ReflectionTestUtils.setField(profileService, "endPointProfile", "/a");
        ReflectionTestUtils.setField(profileService, "endPointProfilePath", "/b");
    }

    @org.junit.jupiter.api.Test
    void whenGetProfileInfoThenReturnUserBasicInfoDTO()
    {
        Mockito.when(profileService.getWebClient()).thenReturn(webClient);
        String responseRawData = "{\n" +
                "    \"body\": {\n" +
                "        \"email\": \"john@doe.com\",\n" +
                "        \"documentType\": \"CC\",\n" +
                "        \"document\": \"0000001\"\n" +
                "    },\n" +
                "    \"rawBody\": null,\n" +
                "    \"hasErrors\": false,\n" +
                "    \"errors\": []\n" +
                "}";
        Mockito.when(exchangeFunction.exchange
                (Mockito.any(ClientRequest.class)))
                .thenReturn(Mono.just(ClientResponse.create(HttpStatus.OK)
                        .header(CONTENT_TYPE, APP_JSON)
                        .body(responseRawData)
                        .build()));
        var response = profileService.getProfileInfoFromToken(TOKEN_TEST);
        Assert.assertEquals(response.getDocument(), "0000001");

    }
}
