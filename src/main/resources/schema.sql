-- Создаём схему (если не существует)
CREATE SCHEMA IF NOT EXISTS secondtask;

-- Таблица customers
CREATE TABLE IF NOT EXISTS secondtask.customers (
                                                    id SERIAL NOT NULL,
                                                    name VARCHAR(20) NOT NULL,
    surname VARCHAR(20) NOT NULL,
    age INTEGER NOT NULL,
    phone_number VARCHAR(20) NOT NULL,
    PRIMARY KEY (id)
    );

-- Таблица orders
CREATE TABLE IF NOT EXISTS secondtask.orders (
                                                 id SERIAL PRIMARY KEY,
                                                 date DATE NOT NULL,
                                                 customer_id INTEGER NOT NULL,
                                                 product_name VARCHAR(50) NOT NULL,
    amount NUMERIC(10) NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES secondtask.customers(id)
    );

-- Данные в customers
INSERT INTO secondtask.customers (name, surname, age, phone_number) VALUES
                                                                        ('Maria', 'Petrova', 25, '+375291111111'),
                                                                        ('Alexey', 'Ivanov', 33, '+375292222222'),
                                                                        ('Sergey', 'Cherepok', 40, '+375293333333'),
                                                                        ('ALEXEY', 'Nezlobin', 36, '+375294444444');

-- Данные в orders
INSERT INTO secondtask.orders (date, customer_id, product_name, amount) VALUES
                                                                            ('2026-02-25', 1, 'Ноутбук ASUS', 50000),
                                                                            ('2026-02-24', 2, 'iPhone 15', 75000),
                                                                            ('2026-02-23', 3, 'Мышка Logitech', 1500),
                                                                            ('2026-02-22', 4, 'Клавиатура', 3500),
                                                                            ('2026-02-21', 4, 'Монитор', 15000);