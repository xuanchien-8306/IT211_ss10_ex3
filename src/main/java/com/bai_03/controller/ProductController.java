package com.bai_03.controller;

import com.bai_03.dto.ProductDTO;
import com.bai_03.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public Object create(
            @RequestBody ProductDTO dto
    ) {

        return productService.create(dto);
    }
}