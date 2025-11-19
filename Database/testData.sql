select * from users ;
SELECT * FROM roles;


INSERT INTO roles (name) VALUES
('CUSTOMER'),
('CONTENT_CREATOR'),
('WAREHOUSE_MANAGER'),
('SHIPPER'),
('ADMIN');

-- Xem tất cả user + role của họ
SELECT u.id AS user_id, u.email, r.name AS role
FROM users u
LEFT JOIN user_roles ur ON u.id = ur.user_id
LEFT JOIN roles r ON ur.role_id = r.id
ORDER BY u.id;

