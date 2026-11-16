INSERT INTO client (name, contact_person, email, phone) VALUES
    ('ООО «Ромашка»', 'Смирнов А.В.', 'info@romashka.ru', '+7 495 000-00-00');

INSERT INTO service (code, name, unit, role, base_hours, hourly_rate) VALUES
    ('design_page',         'Дизайн уникальной страницы',  'страница',   'designer',  6.00, 1500.00),
    ('layout_page',         'Адаптивная вёрстка страницы', 'страница',   'frontend',  8.00, 1800.00),
    ('catalog_module',      'Модуль каталога товаров',     'модуль',     'backend',  40.00, 2200.00),
    ('payment_integration', 'Интеграция онлайн-оплаты',    'интеграция', 'backend',  16.00, 2200.00);

INSERT INTO executor (code, full_name, role, hours_per_day, is_available) VALUES
    ('designer_1', 'Иванов И.И.',   'designer', 6.00, TRUE),
    ('frontend_1', 'Петров П.П.',   'frontend', 6.00, TRUE),
    ('backend_1',  'Сидоров С.С.',  'backend',  6.00, TRUE),
    ('backend_2',  'Кузнецов К.К.', 'backend',  6.00, TRUE);

INSERT INTO client_order (client_id, site_type, status, complexity_coef, urgency_coef,
                          team_size, hours_per_day, desired_days) VALUES
    (1, 'shop', 'estimation', 1.20, 1.00, 2, 6.00, 20);

INSERT INTO order_item (order_id, service_id, quantity, executor_id, planned_hours) VALUES
    (1, 1, 5, 1, 36.00),
    (1, 2, 5, 2, 48.00),
    (1, 3, 1, 3, 48.00),
    (1, 4, 1, 4, 19.20);

INSERT INTO estimation (order_id, labor_hours, base_cost, total_cost, total_days, warning) VALUES
    (1, 151.20, 240200.00, 288240.00, 13, '');
