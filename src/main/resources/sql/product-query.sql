SELECT ord.product_name
FROM secondtask.customers cus
         JOIN secondtask.orders ord ON cus.id = ord.customer_id
WHERE LOWER(cus.name) = LOWER(:name)