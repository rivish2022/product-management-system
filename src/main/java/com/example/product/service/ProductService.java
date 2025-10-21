package com.example.product.service;

import com.example.product.dto.ProductDTO;
import java.util.List;

public interface ProductService {
    ProductDTO addProduct(ProductDTO productDTO);
    List<ProductDTO> getAllProducts();
    List<ProductDTO> searchProducts(String name);
    void deleteProductByName(String name);
}
