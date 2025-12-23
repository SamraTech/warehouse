package com.wms.item.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateItemRequest {

    @NotBlank(message = "Item name is required")
    private String name;

    private String category;
    private String barcode;

    @NotNull(message = "Item status is required")
    private String status; // ACTIVE / INACTIVE

    @NotNull(message = "UOM id is required")
    private Long uomId;
}
