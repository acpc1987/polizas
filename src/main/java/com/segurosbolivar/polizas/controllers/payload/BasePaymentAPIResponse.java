package com.segurosbolivar.polizas.controllers.payload;

import com.segurosbolivar.common.APIResponse;
import com.segurosbolivar.common.Constantesprofile;
import com.segurosbolivar.polizas.domain.Payload.BasePaymentResponse;
import com.segurosbolivar.polizas.domain.dto.BasePaymentDTO;

import java.util.Optional;

public class BasePaymentAPIResponse extends APIResponse
{
    private BasePaymentDTO result;

    public static Optional<BasePaymentResponse> getBasePaymentResponse(
        BasePaymentResponse basePaymentResponse)
    {
        BasePaymentAPIResponse basePaymentAPIResponse = new BasePaymentAPIResponse();
        basePaymentAPIResponse.setStatus(basePaymentResponse.getStatus());

        if (basePaymentResponse.getStatus().equals(Constantesprofile.OK_RESPONSE))
        {
            basePaymentAPIResponse.setResult(basePaymentResponse.getBasePaymentDTO());
        }
        else
        {
            basePaymentAPIResponse.setError(basePaymentResponse.getError());
        }

        return Optional.of(basePaymentResponse);
    }

    public BasePaymentDTO getResult() {
        return result;
    }

    public void setResult(BasePaymentDTO result) {
        this.result = result;
    }
}
