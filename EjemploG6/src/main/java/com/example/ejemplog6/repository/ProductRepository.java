package com.example.ejemplog6.repository;

import com.example.ejemplog6.common.ProductList;
import com.example.ejemplog6.domain.entities.Producto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ProductRepository {
    private final ProductList productList;

    public List<Producto> getProducts() {
        return productList.getProducts();
    }
}
