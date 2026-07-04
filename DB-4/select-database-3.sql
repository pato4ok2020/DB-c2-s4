-- Написать 3-4 запроса, 
-- выбирающих записи из нескольких связанных таблиц. 
-- Часть этих запросов должна использовать соединение таблиц 
-- с помощью оператора INNER JOIN, 
-- а часть — с помощью операторов LEFT JOIN или RIGHT JOIN. 
-- Можно модифицировать/расширить запросы предыдущего задания.

SELECT g.number, spec.name FROM groups g 
JOIN specializations spec ON g.specialization_id = spec.id;   

SELECT t.last_name, t.first_name, t.middle_name, p.phone FROM phones p
RIGHT JOIN teachers t ON t.id = p.teacher_id;

SELECT u.teacher_id, t.last_name, t.first_name, t.middle_name, u.login, r.name FROM teachers t
LEFT JOIN users u ON t.id = u.teacher_id
LEFT JOIN roles r ON r.id = u.role_id;