package com.wms.item.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.wms.item.dto.CreateUomRequest;
import com.wms.item.dto.UomResponse;
import com.wms.item.entity.Uom;
import com.wms.item.exception.DuplicateResourceException;
import com.wms.item.repository.UomRepository;
import com.wms.item.service.UomService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UomServiceImpl implements UomService {

    private final UomRepository uomRepository;

   

    @Override
    public List<Uom> getAllUoms() {
        return uomRepository.findAll();
    }

   @Override
public UomResponse createUom(CreateUomRequest request) {

    if (uomRepository.existsByCode(request.getCode())) {
        throw new DuplicateResourceException("UOM code already exists");
    }

    Uom uom = new Uom();
    uom.setCode(request.getCode());
    uom.setDescription(request.getDescription());

    // ✅ SAVE to DB (VERY IMPORTANT)
    Uom savedUom = uomRepository.save(uom);

    // ✅ RETURN response using SAVED entity
    return new UomResponse(
            savedUom.getId(),
            savedUom.getCode(),
            savedUom.getDescription()
    );
}

}