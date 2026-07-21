package com.swapnil.ecommerce.dto;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
public class OrderRequest {
    @JsonProperty("shipping_details")
    private String shippingDetails;
}
