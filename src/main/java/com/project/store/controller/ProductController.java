package com.project.store.controller;

import com.project.store.dtos.ProductDto;
import com.project.store.dtos.UserDto;
import com.project.store.utils.Mapper;
import com.project.store.repositories.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    @GetMapping
    public List<ProductDto> getAllProducts(
            @RequestParam(name = "category", required = false) Byte category
    ){
        if(category != null){
            return productRepository.findByCategoryId(category).stream().map(Mapper::mapProductToDto).toList();
        }
        return productRepository.findAll().stream().map(Mapper::mapProductToDto).toList();
    }

}
