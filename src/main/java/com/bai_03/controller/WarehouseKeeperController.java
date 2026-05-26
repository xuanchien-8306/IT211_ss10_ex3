package com.bai_03.controller;

import com.bai_03.dto.KeeperDTO;
import com.bai_03.service.WarehouseKeeperService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/keepers")
@RequiredArgsConstructor
public class WarehouseKeeperController {

    private final WarehouseKeeperService service;

    @PostMapping
    public Object create(
            @RequestBody KeeperDTO dto
    ) {

        return service.create(dto);
    }
}
