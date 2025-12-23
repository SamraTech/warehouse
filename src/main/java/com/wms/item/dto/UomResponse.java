package com.wms.item.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UomResponse {
    private Long id;
    private String code;
    private String description;
}
