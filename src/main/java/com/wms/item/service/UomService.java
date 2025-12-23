package com.wms.item.service;

import java.util.List;

import com.wms.item.dto.CreateUomRequest;
import com.wms.item.dto.UomResponse;
import com.wms.item.entity.Uom;



public interface UomService {

    UomResponse createUom(CreateUomRequest request);

    List<Uom> getAllUoms();
}
