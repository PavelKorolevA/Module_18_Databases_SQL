SELECT e.name, c.mark
FROM employee e LEFT JOIN car c ON c.id = e.id_car
ORDER BY e.id;
