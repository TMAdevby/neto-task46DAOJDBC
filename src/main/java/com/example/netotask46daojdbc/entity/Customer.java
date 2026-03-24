package com.example.netotask46daojdbc.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "customers", schema = "secondtask")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 20)
    private String name;

    @Column(nullable = false, length = 20)
    private String surname;

    @Column(nullable = false)
    private Integer age;

    @Column(name = "phone_number", nullable = false, length = 20)
    private String phoneNumber;

    // OneToMany: один клиент → много заказов
    // mappedBy = "customer" → ссылается на поле customer в классе Order
    // cascade = CascadeType.ALL → при сохранении клиента сохраняются и заказы
    // orphanRemoval = true → при удалении заказа из списка он удаляется из БД
    @OneToMany(
            mappedBy = "customer",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY  // Загружать заказы только по запросу (оптимизация)
    )
    private List<Order> orders = new ArrayList<>();

    // Пустой конструктор (обязателен для JPA)
    public Customer() {}

    // Конструктор для удобства
    public Customer(String name, String surname, Integer age, String phoneNumber) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.phoneNumber = phoneNumber;
    }

    //  Вспомогательные методы для управления двусторонней связью
    public void addOrder(Order order) {
        orders.add(order);
        order.setCustomer(this);  // Устанавливаем обратную ссылку
    }

    public void removeOrder(Order order) {
        orders.remove(order);
        order.setCustomer(null);  // Очищаем обратную ссылку
    }

    // Геттеры и сеттеры
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public List<Order> getOrders() { return orders; }
    public void setOrders(List<Order> orders) { this.orders = orders; }
}