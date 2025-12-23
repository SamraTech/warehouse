package com.wms.item.dto;

import jakarta.validation.constraints.NotBlank;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateUomRequest {

    @NotBlank(message = "UOM code is required")
    private String code;

    private String description;
}
