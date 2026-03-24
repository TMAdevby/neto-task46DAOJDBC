package com.example.netotask46daojdbc.repository;

import com.example.netotask46daojdbc.entity.Customer;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional(readOnly = true)
public class CustomerRepository {

    // Правильная инъекция EntityManager для JPA
    @PersistenceContext
    private EntityManager entityManager;

    /**
     * Найти продукт по имени клиента (как в исходном задании)
     * @param name имя клиента
     * @return название продукта или null
     */
    public String getProductNameByCustomerName(String name) {
        // 🔥 JPQL-запрос: работаем с сущностями, а не таблицами
        String jpql = """
            SELECT o.productName 
            FROM Customer c 
            JOIN c.orders o 
            WHERE LOWER(c.name) = LOWER(:name)
            """;

        TypedQuery<String> query = entityManager.createQuery(jpql, String.class);
        query.setParameter("name", name);

        List<String> results = query.getResultList();
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Найти клиента по имени (регистронезависимо)
     */
    public Customer findCustomerByName(String name) {
        String jpql = "SELECT c FROM Customer c WHERE LOWER(c.name) = LOWER(:name)";
        TypedQuery<Customer> query = entityManager.createQuery(jpql, Customer.class);
        query.setParameter("name", name);

        List<Customer> results = query.getResultList();
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Найти все заказы клиента по имени
     */
    @Transactional
    public List<Customer> findCustomersWithOrdersByName(String name) {
        String jpql = """
            SELECT DISTINCT c FROM Customer c 
            JOIN FETCH c.orders 
            WHERE LOWER(c.name) = LOWER(:name)
            """;
        // JOIN FETCH → загружает заказы сразу, чтобы избежать N+1 проблемы

        TypedQuery<Customer> query = entityManager.createQuery(jpql, Customer.class);
        query.setParameter("name", name);
        return query.getResultList();
    }

    /**
     * Сохранить клиента (и его заказы, благодаря cascade = ALL)
     */
    @Transactional
    public Customer save(Customer customer) {
        if (customer.getId() == null) {
            entityManager.persist(customer);  // INSERT
        } else {
            entityManager.merge(customer);    // UPDATE
        }
        return customer;
    }

    /**
     * Найти клиента по ID
     */
    public Customer findById(Long id) {
        return entityManager.find(Customer.class, id);
    }
}
