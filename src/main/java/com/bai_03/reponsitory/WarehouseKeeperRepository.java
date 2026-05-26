package com.bai_03.reponsitory;

import com.bai_03.entity.WarehouseKeeper;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WarehouseKeeperRepository
        extends JpaRepository<WarehouseKeeper, Long> {
}
