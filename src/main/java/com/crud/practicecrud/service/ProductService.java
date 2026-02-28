package com.crud.practicecrud.service;

import com.crud.practicecrud.dto.ProductDto;
import com.crud.practicecrud.model.Product;
import com.crud.practicecrud.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createProduct(ProductDto productDto) {
        Product product = new Product();
        applyDto(product, productDto);
        productRepository.save(product);
        return product;
    }

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public Product getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Not found" + id));
    }

    public void deleteById(Long id){
        productRepository.deleteById(id);
    }

    public Product updateProduct(Long id, ProductDto productDto) {
        Product existing = getById(id);
        applyDto(existing, productDto);
        productRepository.save(existing);
        return existing;
    }

    private void applyDto(Product product, ProductDto productDto) {
        product.setTitle(productDto.getTitle());
        product.setPrice(productDto.getPrice());
    }
}
