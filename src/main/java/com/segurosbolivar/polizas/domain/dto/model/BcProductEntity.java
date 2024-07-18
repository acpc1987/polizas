package com.segurosbolivar.polizas.domain.dto.model;

import java.io.Serializable;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 *
 * @author dreamcode
 */
@Data
@Document("bc_products_filter_for_access")
@Schema(name = "BcProductEntity")
public class BcProductEntity implements Serializable {

    @Field("codSecc")
    String codSecc;

    @Field("productCode")
    String productCode;

    @Field("productName")
    String productName;

    @Field("subProductCode")
    String subProductCode;

    @Field("subProductName")
    String subProductName;

    @Field("mcaOfiVirtualProd")
    boolean mcaOfiVirtualProd;

    @Field("mcaOfiVirtualSubProd")
    boolean mcaOfiVirtualSubProd;

    @Field("carousel")
    boolean carousel;

    @Field("myInsurance")
    boolean myInsurance;

    @Field("greenButton")
    boolean greenButton;

    @Field("scheduledServices")
    boolean scheduledServices;

    @Field("futureValidity")
    boolean futureValidity;
}
