package com.bai_03.service;
import com.bai_03.dto.InventoryDTO;
import com.bai_03.entity.Product;
import com.bai_03.entity.WarehouseKeeper;
import com.bai_03.reponsitory.ProductRepository;
import com.bai_03.reponsitory.WarehouseKeeperRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {

    private final ProductRepository productRepository;

    private final WarehouseKeeperRepository keeperRepository;

    @Transactional
    public String importProduct(InventoryDTO dto) {

        try {

            WarehouseKeeper keeper =
                    keeperRepository.findById(dto.getKeeperId())
                            .orElse(null);

            if (keeper == null) {

                log.warn("Không tìm thấy keeper");

                return "Không tìm thấy keeper";
            }

            Product product =
                    productRepository.findBySku(dto.getSku())
                            .orElse(null);

            if (product == null) {

                log.warn("Không tìm thấy SKU {}", dto.getSku());

                return "Không tìm thấy sản phẩm";
            }

            productRepository.importProduct(
                    dto.getSku(),
                    dto.getQuantity()
            );

            log.info("Nhập kho thành công {}", dto.getSku());

            return "Import thành công";

        } catch (DataAccessException e) {

            log.error("Lỗi database", e);

            throw e;
        }
    }

    @Transactional
    public String exportProduct(InventoryDTO dto) {

        try {

            WarehouseKeeper keeper =
                    keeperRepository.findById(dto.getKeeperId())
                            .orElse(null);

            if (keeper == null) {

                log.warn("Không tìm thấy keeper");

                return "Không tìm thấy keeper";
            }

            Product product =
                    productRepository.findBySku(dto.getSku())
                            .orElse(null);

            if (product == null) {

                log.warn("Không tìm thấy SKU {}", dto.getSku());

                return "Không tìm thấy sản phẩm";
            }

            if (dto.getQuantity() > product.getQuantity()) {

                throw new IllegalArgumentException(
                        "Số lượng xuất hàng vượt quá tồn kho hiện tại!"
                );
            }

            productRepository.exportProduct(
                    dto.getSku(),
                    dto.getQuantity()
            );

            log.info("Xuất kho thành công {}", dto.getSku());

            return "Export thành công";

        } catch (IllegalArgumentException e) {

            log.warn(e.getMessage());

            return e.getMessage();

        } catch (DataAccessException e) {

            log.error("Lỗi database", e);

            throw e;
        }
    }

    public List<Product> lowStock() {

        return productRepository.findByQuantityLessThan(5L);
    }
}
