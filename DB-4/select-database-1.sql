-- Для всех таблиц в базе данных написать запросы, возвращающие все поля одной записи по первичному ключу.

SELECT * FROM specializations;
SELECT * FROM groups;
SELECT * FROM teachers;
SELECT * FROM chairs;
SELECT * FROM appointments;
SELECT * FROM users;
SELECT * FROM roles;
SELECT * FROM phones;

SELECT * FROM specializations WHERE id = 1;
SELECT * FROM groups WHERE id = 1;
SELECT * FROM teachers WHERE id = 1;
SELECT * FROM chairs WHERE id = 1;
SELECT * FROM appointments WHERE (chair_id, teacher_id) = (1, 1);
SELECT * FROM users WHERE id = 1;
SELECT * FROM roles WHERE id = 1;
SELECT * FROM phones WHERE teacher_id = 1;