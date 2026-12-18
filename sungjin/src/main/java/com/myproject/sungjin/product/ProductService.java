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

    public void create(String pName, String price, String description) {
        Product product = new Product();
        product.setPName(pName);
        product.setPrice(Integer.parseInt(price));
        product.setDescription(description);
        this.productRepository.save(product);
    }

    public List<Product> getList() {
        return this.productRepository.findAll();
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
