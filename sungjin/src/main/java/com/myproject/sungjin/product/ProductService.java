package com.myproject.sungjin.product;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.myproject.sungjin.DataNotFoundException;
import com.myproject.sungjin.user.SiteUser;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ProductService {
    private final ProductRepository productRepository;

    public void create(String productName, Integer price, String description, SiteUser user) {
        Product product = new Product();
        product.setProductName(productName);
        product.setPrice(price);
        product.setDescription(description);
        product.setCreateDate(LocalDateTime.now());
        product.setAuthor(user);
        this.productRepository.save(product);
    }

    public void modify(Product product, String productName, Integer price, String description) {
        product.setProductName(productName);
        product.setPrice(price);
        product.setDescription(description);
        product.setCreateDate(LocalDateTime.now());
        this.productRepository.save(product);
    }

    public Page<Product> getList(String kw, int page) {
        List<Sort.Order> sorts = new ArrayList<>();
        sorts.add(Sort.Order.desc("price"));
        Pageable pageable = PageRequest.of(page, 10, Sort.by(sorts));

        if (kw == null || kw.isBlank()) {
            return this.productRepository.findAll(pageable);
        }
        return this.productRepository.findByproductNameContainingIgnoreCase(kw, pageable);
        }

    public Product getProduct(Integer id) {
        Optional<Product> product = this.productRepository.findById(id);
        if (product.isPresent()) {
            return product.get();
        } else {
            throw new DataNotFoundException("product not found");
        }
    }

    public void delete(Product product){
        this.productRepository.delete(product);
    }

    public void vote(Product product, SiteUser siteUser) {
        product.getVoter().add(siteUser);
        this.productRepository.save(product);
    }
}


