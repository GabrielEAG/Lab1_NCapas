package com.example.ejemplog6.services;

import com.example.ejemplog6.domain.entities.Producto;
import com.example.ejemplog6.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public List<Producto> getAllProducts() {
        return productRepository.getProducts();
    }
}
