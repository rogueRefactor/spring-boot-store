package com.project.store.repositories;

import com.project.store.entities.Category;
import com.project.store.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryId(Byte category);

}