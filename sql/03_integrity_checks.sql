-- TC-4.1: ссылка на несуществующую услугу
INSERT INTO order_item (order_id, service_id, quantity) VALUES (1, 999, 1);
-- ERROR: violates foreign key constraint "fk_item_service"

-- TC-4.2: коэффициент сложности вне диапазона
INSERT INTO client_order (client_id, site_type, complexity_coef, team_size,
                          hours_per_day, desired_days)
VALUES (1, 'landing', 2.50, 1, 6.00, 10);
-- ERROR: new row violates check constraint "chk_order_complexity"

-- TC-4.3: нулевой норматив трудоёмкости
INSERT INTO service (code, name, unit, role, base_hours, hourly_rate)
VALUES ('zero_service', 'Услуга с нулевым нормативом', 'модуль', 'backend', 0, 2000);
-- ERROR: new row violates check constraint "chk_service_hours"

-- TC-4.4: дублирование услуги в заказе
INSERT INTO order_item (order_id, service_id, quantity) VALUES (1, 1, 2);
-- ERROR: duplicate key value violates unique constraint "uq_order_service"

-- Подготовка вспомогательного заказа
INSERT INTO client_order (order_id, client_id, site_type, team_size, hours_per_day, desired_days)
VALUES (100, 1, 'landing', 1, 6.00, 5);

-- TC-4.5: исполнитель с несовпадающей ролью (услуга designer, исполнитель backend)
INSERT INTO order_item (order_id, service_id, quantity, executor_id)
VALUES (100, 1, 1, 3);
-- ERROR: Исполнитель 3 имеет роль backend, а услуга 1 требует роли designer

-- TC-4.6: удаление исполнителя, назначенного на работы
DELETE FROM executor WHERE executor_id = 3;
-- ERROR: violates foreign key constraint "fk_item_executor" (RESTRICT)

-- TC-4.7: удаление заказчика, имеющего заказы
DELETE FROM client WHERE client_id = 1;
-- ERROR: violates foreign key constraint "fk_order_client" (RESTRICT)

-- TC-4.8: позиция без назначенного исполнителя (до планирования)
INSERT INTO order_item (order_id, service_id, quantity) VALUES (100, 1, 2);
-- INSERT 0 1

-- TC-4.9: каскадное удаление заказа
INSERT INTO estimation (order_id, labor_hours, base_cost, total_cost, total_days)
VALUES (100, 12.00, 18000.00, 18000.00, 2);
DELETE FROM client_order WHERE order_id = 100;
SELECT COUNT(*) FROM order_item WHERE order_id = 100;   -- 0
SELECT COUNT(*) FROM estimation WHERE order_id = 100;   -- 0

-- Контрольный запрос загрузки исполнителей (TC-4.10)
SELECT e.code,
       e.full_name,
       e.role,
       SUM(oi.planned_hours)                          AS load_hours,
       CEIL(SUM(oi.planned_hours) / e.hours_per_day)   AS load_days
FROM executor e
JOIN order_item oi ON oi.executor_id = e.executor_id
WHERE oi.order_id = 1
GROUP BY e.executor_id, e.code, e.full_name, e.role, e.hours_per_day
ORDER BY load_hours DESC, e.code;

SELECT SUM(planned_hours) AS total_hours FROM order_item WHERE order_id = 1;
