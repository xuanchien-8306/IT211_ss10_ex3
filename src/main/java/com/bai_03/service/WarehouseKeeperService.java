package com.bai_03.service;

import com.bai_03.dto.KeeperDTO;
import com.bai_03.entity.WarehouseKeeper;
import com.bai_03.reponsitory.WarehouseKeeperRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class WarehouseKeeperService {

    private final WarehouseKeeperRepository repository;

    public WarehouseKeeper create(KeeperDTO dto) {

        WarehouseKeeper keeper = new WarehouseKeeper();

        keeper.setFullName(dto.getFullName());
        keeper.setStaffCode(dto.getStaffCode());

        log.info("Tạo keeper {}", dto.getStaffCode());

        return repository.save(keeper);
    }
}
