package com.example.product.service.Impl;

import com.example.product.dto.ProductDTO;
import com.example.product.model.Product;
import com.example.product.repository.ProductRepository;
import com.example.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository repository;

    // Convert DTO → Entity
    private Product mapToEntity(ProductDTO dto) {
        Product product = new Product();
        product.setProductName(dto.getProductName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());
        return product;
    }

    // Convert Entity → DTO
    private ProductDTO mapToDTO(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.setProductName(product.getProductName());
        dto.setCategory(product.getCategory());
        dto.setPrice(product.getPrice());
        dto.setQuantity(product.getQuantity());
        return dto;
    }

    @Override
    public ProductDTO addProduct(ProductDTO productDTO) {
        Product product = mapToEntity(productDTO);
        Product savedProduct = repository.save(product);
        return mapToDTO(savedProduct);
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        return repository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDTO> searchProducts(String name) {
        return repository.findAll().stream()
                .filter(p -> p.getProductName().equalsIgnoreCase(name))
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteProductByName(String name) {
        repository.findByProductNameIgnoreCase(name)
                .ifPresent(repository::delete);
    }
}
