package com.example.netotask46daojdbc.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Repository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class ProductRepository {

    @Autowired
    private NamedParameterJdbcTemplate jdbcTemplate;

    private String sqlScript;

    public ProductRepository() {
        this.sqlScript = read("sql/product-query.sql");
    }

    private static String read(String scriptFileName) {
        try (InputStream is = new ClassPathResource(scriptFileName).getInputStream();
             BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is))) {
            return bufferedReader.lines().collect(Collectors.joining("\n"));
        } catch (IOException e) {
            throw new RuntimeException("Не удалось прочитать SQL-скрипт: " + scriptFileName, e);
        }
    }

    public String getProductName(String name) {
        List<String> result = jdbcTemplate.queryForList(
                sqlScript,
                Map.of("name", name),
                String.class
        );
        // Возвращаем первый результат или null
        return result.isEmpty() ? null : result.get(0);
    }
}
