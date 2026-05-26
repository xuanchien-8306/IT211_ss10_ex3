package com.bai_03.controller;

import com.bai_03.dto.InventoryDTO;
import com.bai_03.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/import")
    public Object importProduct(
            @RequestBody InventoryDTO dto
    ) {

        return inventoryService.importProduct(dto);
    }

    @PostMapping("/export")
    public Object exportProduct(
            @RequestBody InventoryDTO dto
    ) {

        return inventoryService.exportProduct(dto);
    }

    @GetMapping("/low-stock")
    public Object lowStock() {

        return inventoryService.lowStock();
    }
}
