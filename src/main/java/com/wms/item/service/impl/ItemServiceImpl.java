package com.wms.item.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.wms.item.dto.CreateItemRequest;
import com.wms.item.dto.ItemResponse;
import com.wms.item.dto.UomResponse;
import com.wms.item.dto.UpdateItemRequest;
import com.wms.item.entity.Item;
import com.wms.item.entity.ItemStatus;
import com.wms.item.entity.Uom;
import com.wms.item.exception.DuplicateResourceException;
import com.wms.item.exception.ResourceNotFoundException;
import com.wms.item.repository.ItemRepository;
import com.wms.item.repository.UomRepository;
import com.wms.item.service.ItemService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final UomRepository uomRepository;

    
   @Override
public ItemResponse createItem(CreateItemRequest request) {

    if (itemRepository.existsBySku(request.getSku())) {
        throw new DuplicateResourceException("Item with SKU already exists");
    }

    Uom uom = uomRepository.findById(request.getUomId())
            .orElseThrow(() -> new ResourceNotFoundException("UOM not found"));

    Item item = new Item();
    item.setSku(request.getSku());
    item.setName(request.getName());
    item.setCategory(request.getCategory());
    item.setBarcode(request.getBarcode());
    item.setStatus(ItemStatus.ACTIVE);
    item.setUom(uom);

    Item saved = itemRepository.save(item);

    return new ItemResponse(
            saved.getId(),
            saved.getSku(),
            saved.getName(),
            saved.getCategory(),
            saved.getBarcode(),
            saved.getStatus(),
            new UomResponse(
                    uom.getId(),
                    uom.getCode(),
                    uom.getDescription()
            )
    );
}
 
    @Override
public ItemResponse getItemById(Long id) {
    Item item = itemRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Item not found"));
    return mapToResponse(item);
}
    @Override

public List<ItemResponse> getAllItems() {
    return itemRepository.findAll()
            .stream()
            .map(this::mapToResponse)
            .toList();
}

    
   @Override
public ItemResponse updateItem(Long id, UpdateItemRequest request) {

    // 1️⃣ Load ENTITY (not DTO)
    Item item = itemRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Item not found"));

    // 2️⃣ Update fields
    item.setName(request.getName());
    item.setCategory(request.getCategory());
    item.setBarcode(request.getBarcode());
    item.setStatus(ItemStatus.valueOf(request.getStatus()));

    // 3️⃣ Validate & set UOM
    Uom uom = uomRepository.findById(request.getUomId())
            .orElseThrow(() -> new ResourceNotFoundException("UOM not found"));
    item.setUom(uom);

    // 4️⃣ Save ENTITY
    Item updated = itemRepository.save(item);

    // 5️⃣ Return DTO
    return mapToResponse(updated);
}

    @Override
    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }
    private ItemResponse mapToResponse(Item item) {
    return new ItemResponse(
            item.getId(),
            item.getSku(),
            item.getName(),
            item.getCategory(),
            item.getBarcode(),
            item.getStatus(),
            new UomResponse(
                    item.getUom().getId(),
                    item.getUom().getCode(),
                    item.getUom().getDescription()
            )
    );
}

    
}
