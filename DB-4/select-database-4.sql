-- Написать 2-3 запроса, 
-- выполняющих группировку данных при выборке записей из таблиц. 
-- При этом обязательно использовать агрегирующие функци COUNT, SUM и AVG.

SELECT c.name, COUNT(*) AS amount_teachers FROM appointments a 
JOIN chairs c ON c.id = a.chair_id
GROUP BY c.name;

SELECT c.name, ROUND(AVG(a.rate), 2) AS avg_rate FROM appointments a
JOIN chairs c ON c.id = a.chair_id
GROUP BY c.name;

SELECT spec.name, ROUND(AVG(g.start_year), 2) AS avg_start_year FROM groups g
JOIN specializations spec ON spec.id = g.specialization_id
GROUP BY spec.name;

SELECT spec.name, ROUND(SUM(g.start_year)::NUMERIC / COUNT(*), 2) AS avg_start_year FROM groups g
JOIN specializations spec ON spec.id = g.specialization_id
GROUP BY spec.name;