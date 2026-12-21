package com.myproject.sungjin.product;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.myproject.sungjin.DataNotFoundException;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ProductService {
    private final ProductRepository productRepository;

    public void create(String productName, String price, String description) {
        Product product = new Product();
        product.setProductName(productName);
        product.setPrice(Integer.parseInt(price));
        product.setDescription(description);
        this.productRepository.save(product);
    }

    public void modify(Product product, String productName, String price, String description) {
        product.setProductName(productName);
        product.setPrice(Integer.parseInt(price));
        product.setDescription(description);
        this.productRepository.save(product);
    }

    public List<Product> getList(String kw) {
    if (kw == null || kw.isBlank()) {
        return this.productRepository.findAll();
    }
    return this.productRepository.findByproductNameContainingIgnoreCase(kw);
    }

    public Product getProduct(Integer id) {
        Optional<Product> product = this.productRepository.findById(id);
        if (product.isPresent()) {
            return product.get();
        } else {
            throw new DataNotFoundException("product not found");
        }
    }
}


