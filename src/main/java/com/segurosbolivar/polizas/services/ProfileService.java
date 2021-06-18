package com.segurosbolivar.polizas.services;

import com.segurosbolivar.polizas.domain.dto.UserBasicInfoDTO;

public interface ProfileService
{
    UserBasicInfoDTO getProfileInfoFromToken(String token);
}
