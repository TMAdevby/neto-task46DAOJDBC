package com.example.netotask46daojdbc.controller;

import com.example.netotask46daojdbc.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    // 🔥 GET-запрос с query-параметром name
    @GetMapping("/fetch-product")
    public ResponseEntity<String> fetchProduct(@RequestParam String name) {

        // Вызываем репозиторий
        String productName = productRepository.getProductName(name);

        // Возвращаем результат
        if (productName != null) {
            return ResponseEntity.ok(productName);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
