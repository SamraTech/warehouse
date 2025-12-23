package com.wms.item.service;

import java.util.List;

import com.wms.item.dto.CreateItemRequest;
import com.wms.item.dto.ItemResponse;
import com.wms.item.dto.UpdateItemRequest;
import com.wms.item.entity.Item;



public interface ItemService {

  //  Item createItem(Item item);
  ItemResponse createItem(CreateItemRequest request);


   ItemResponse getItemById(Long id);

    //List<Item> getAllItems();
List<ItemResponse> getAllItems();
   ItemResponse updateItem(Long id, UpdateItemRequest request) ;

    void deleteItem(Long id);

   // Object createItem(CreateItemRequest request);
}
