package com.example.netotask46daojdbc.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "orders", schema = "secondtask")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private LocalDate date;

    @Column(name = "product_name", nullable = false, length = 50)
    private String productName;

    @Column(nullable = false, precision = 10)  // NUMERIC(10)
    private BigDecimal amount;

    // ManyToOne: много заказов → один клиент
    // @JoinColumn указывает, что customer_id — это внешний ключ в таблице orders
    @ManyToOne(fetch = FetchType.LAZY)  // Клиента загружаем лениво
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    // Пустой конструктор (обязателен для JPA)
    public Order() {}

    // Конструктор для удобства
    public Order(LocalDate date, String productName, BigDecimal amount) {
        this.date = date;
        this.productName = productName;
        this.amount = amount;
    }

    // Геттеры и сеттеры
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}
