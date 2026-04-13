INSERT INTO employers (name, address) VALUES
('EPAM Systems', 'Kyiv, Ukraine'),
('SoftServe', 'Lviv, Ukraine'),
('Global Bank Tech', 'Warsaw, Poland');

INSERT INTO customers (name, email, age) VALUES
('Anna Kovalenko', 'anna@example.com', 27),
('Ivan Petrenko', 'ivan@example.com', 33),
('Olena Shevchenko', 'olena@example.com', 29);

INSERT INTO accounts (number, currency, balance, customer_id) VALUES
('ACC-1001', 'USD', 1500.00, 1),
('ACC-1002', 'UAH', 25000.00, 1),
('ACC-2001', 'EUR', 900.00, 2),
('ACC-3001', 'GBP', 450.00, 3);

INSERT INTO customer_employer (customer_id, employer_id) VALUES
(1, 1),
(1, 2),
(2, 2),
(3, 3);
