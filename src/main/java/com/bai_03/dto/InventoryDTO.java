package com.bai_03.dto;

import lombok.Data;

@Data
public class InventoryDTO {

    private String sku;

    private Long quantity;

    private Long keeperId;
}
