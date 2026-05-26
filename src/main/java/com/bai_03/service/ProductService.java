package com.bai_03.service;

import com.bai_03.dto.ProductDTO;
import com.bai_03.entity.Product;
import com.bai_03.reponsitory.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;

    public Product create(ProductDTO dto) {

        Product product = new Product();

        product.setName(dto.getName());
        product.setQuantity(dto.getQuantity());
        product.setSku(dto.getSku());

        log.info("Tạo sản phẩm {}", dto.getSku());

        return productRepository.save(product);
    }
}
