package com.wms.item.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wms.item.dto.CreateUomRequest;
import com.wms.item.dto.UomResponse;
import com.wms.item.entity.Uom;
import com.wms.item.service.UomService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/uoms")
@RequiredArgsConstructor
public class UomController {

    private final UomService uomService;
@PostMapping
public ResponseEntity<UomResponse> createUom(
        @Valid @RequestBody CreateUomRequest request) {

    UomResponse uom = uomService.createUom(request);

    return new ResponseEntity<>(
            new UomResponse(uom.getId(), uom.getCode(), uom.getDescription()),
            HttpStatus.CREATED
    );
}

    @GetMapping
    public ResponseEntity<List<Uom>> getAllUoms() {
        return ResponseEntity.ok(uomService.getAllUoms());
    }
}
