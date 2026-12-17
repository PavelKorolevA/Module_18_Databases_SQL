SELECT e.name
FROM employee e JOIN car c ON c.id = e.id_car
WHERE c.mark = 'BMW'
ORDER BY e.id;
