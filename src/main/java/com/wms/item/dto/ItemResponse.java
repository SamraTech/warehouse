package com.wms.item.dto;

import com.wms.item.entity.ItemStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ItemResponse {

    private Long id;
    private String sku;
    private String name;
    private String category;
    private String barcode;
    private ItemStatus status;
    private UomResponse uom;
}
