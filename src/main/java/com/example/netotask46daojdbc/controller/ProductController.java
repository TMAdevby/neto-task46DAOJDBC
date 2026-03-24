package com.example.netotask46daojdbc.controller;

import com.example.netotask46daojdbc.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private CustomerRepository customerRepository;

    /**
     * GET /products/fetch-product?name=Alexey
     * Возвращает название продукта по имени клиента
     */
    @GetMapping("/fetch-product")
    public ResponseEntity<String> fetchProduct(@RequestParam String name) {
        String productName = customerRepository.getProductNameByCustomerName(name);

        if (productName != null) {
            return ResponseEntity.ok(productName);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
