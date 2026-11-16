CREATE TABLE client (
    client_id      SERIAL PRIMARY KEY,
    name           VARCHAR(200) NOT NULL,
    contact_person VARCHAR(100),
    email          VARCHAR(100) NOT NULL UNIQUE,
    phone          VARCHAR(20),
    created_at     TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_client_email CHECK (position('@' in email) > 1)
);

CREATE TABLE service (
    service_id  SERIAL PRIMARY KEY,
    code        VARCHAR(30)  NOT NULL UNIQUE,
    name        VARCHAR(150) NOT NULL,
    unit        VARCHAR(20)  NOT NULL,
    role        VARCHAR(20)  NOT NULL,
    base_hours  NUMERIC(6,2)  NOT NULL,
    hourly_rate NUMERIC(10,2) NOT NULL,
    CONSTRAINT chk_service_role  CHECK (role IN ('designer','frontend','backend','content','qa')),
    CONSTRAINT chk_service_hours CHECK (base_hours > 0),
    CONSTRAINT chk_service_rate  CHECK (hourly_rate >= 0)
);

CREATE TABLE executor (
    executor_id   SERIAL PRIMARY KEY,
    code          VARCHAR(30)  NOT NULL UNIQUE,
    full_name     VARCHAR(100) NOT NULL,
    role          VARCHAR(20)  NOT NULL,
    hours_per_day NUMERIC(4,2) NOT NULL,
    is_available  BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT chk_executor_role  CHECK (role IN ('designer','frontend','backend','content','qa')),
    CONSTRAINT chk_executor_hours CHECK (hours_per_day > 0 AND hours_per_day <= 12)
);

COMMENT ON TABLE  service IS 'Прайс-лист услуг студии с нормативами трудоёмкости';
COMMENT ON COLUMN service.role IS 'Роль исполнителя, требуемая для выполнения услуги';
COMMENT ON COLUMN service.base_hours IS 'Норматив трудоёмкости на единицу услуги, ч';

CREATE TABLE client_order (
    order_id        SERIAL PRIMARY KEY,
    client_id       INTEGER NOT NULL,
    site_type       VARCHAR(30) NOT NULL,
    status          VARCHAR(20) NOT NULL DEFAULT 'new',
    complexity_coef NUMERIC(3,2) NOT NULL DEFAULT 1.00,
    urgency_coef    NUMERIC(3,2) NOT NULL DEFAULT 1.00,
    team_size       INTEGER NOT NULL,
    hours_per_day   NUMERIC(4,2) NOT NULL,
    desired_days    INTEGER NOT NULL,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_order_client FOREIGN KEY (client_id)
        REFERENCES client (client_id) ON DELETE RESTRICT,
    CONSTRAINT chk_order_site_type  CHECK (site_type IN ('landing','corporate','shop','portal')),
    CONSTRAINT chk_order_status     CHECK (status IN ('new','estimation','in_progress','testing','done')),
    CONSTRAINT chk_order_complexity CHECK (complexity_coef BETWEEN 1.00 AND 2.00),
    CONSTRAINT chk_order_urgency    CHECK (urgency_coef BETWEEN 1.00 AND 2.00),
    CONSTRAINT chk_order_team       CHECK (team_size >= 1),
    CONSTRAINT chk_order_hours      CHECK (hours_per_day > 0 AND hours_per_day <= 12),
    CONSTRAINT chk_order_deadline   CHECK (desired_days >= 1)
);

COMMENT ON COLUMN client_order.team_size IS 'Плановое число исполнителей на этапе оценки';
COMMENT ON COLUMN client_order.status IS 'Статус жизненного цикла заказа';

CREATE TABLE order_item (
    item_id       SERIAL PRIMARY KEY,
    order_id      INTEGER NOT NULL,
    service_id    INTEGER NOT NULL,
    quantity      INTEGER NOT NULL,
    executor_id   INTEGER,
    planned_hours NUMERIC(8,2),
    CONSTRAINT fk_item_order FOREIGN KEY (order_id)
        REFERENCES client_order (order_id) ON DELETE CASCADE,
    CONSTRAINT fk_item_service FOREIGN KEY (service_id)
        REFERENCES service (service_id) ON DELETE RESTRICT,
    CONSTRAINT fk_item_executor FOREIGN KEY (executor_id)
        REFERENCES executor (executor_id) ON DELETE RESTRICT,
    CONSTRAINT uq_order_service UNIQUE (order_id, service_id),
    CONSTRAINT chk_item_quantity CHECK (quantity > 0),
    CONSTRAINT chk_item_hours    CHECK (planned_hours IS NULL OR planned_hours >= 0)
);

COMMENT ON COLUMN order_item.executor_id IS 'Назначенный исполнитель; NULL до планирования';
COMMENT ON COLUMN order_item.planned_hours IS 'Снимок трудоёмкости на момент назначения, ч';

CREATE TABLE estimation (
    estimation_id SERIAL PRIMARY KEY,
    order_id      INTEGER NOT NULL,
    calc_date     TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    labor_hours   NUMERIC(8,2)  NOT NULL,
    base_cost     NUMERIC(12,2) NOT NULL,
    total_cost    NUMERIC(12,2) NOT NULL,
    total_days    INTEGER NOT NULL,
    warning       TEXT NOT NULL DEFAULT '',
    CONSTRAINT fk_estimation_order FOREIGN KEY (order_id)
        REFERENCES client_order (order_id) ON DELETE CASCADE,
    CONSTRAINT chk_est_hours CHECK (labor_hours > 0),
    CONSTRAINT chk_est_base  CHECK (base_cost >= 0),
    CONSTRAINT chk_est_total CHECK (total_cost >= 0),
    CONSTRAINT chk_est_days  CHECK (total_days >= 1)
);

CREATE INDEX idx_order_client     ON client_order (client_id);
CREATE INDEX idx_item_order       ON order_item (order_id);
CREATE INDEX idx_item_service     ON order_item (service_id);
CREATE INDEX idx_estimation_order ON estimation (order_id);
CREATE INDEX idx_service_role     ON service (role);

CREATE INDEX idx_item_executor ON order_item (executor_id)
    WHERE executor_id IS NOT NULL;

CREATE INDEX idx_executor_role_available ON executor (role)
    WHERE is_available = TRUE;

CREATE OR REPLACE FUNCTION check_order_item_role() RETURNS TRIGGER AS $$
DECLARE
    v_service_role  VARCHAR(20);
    v_executor_role VARCHAR(20);
BEGIN
    IF NEW.executor_id IS NULL THEN
        RETURN NEW;
    END IF;

    SELECT role INTO v_service_role
    FROM service WHERE service_id = NEW.service_id;

    SELECT role INTO v_executor_role
    FROM executor WHERE executor_id = NEW.executor_id;

    IF v_service_role <> v_executor_role THEN
        RAISE EXCEPTION 'Исполнитель % имеет роль %, а услуга % требует роли %',
            NEW.executor_id, v_executor_role, NEW.service_id, v_service_role;
    END IF;

    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_order_item_role
    BEFORE INSERT OR UPDATE ON order_item
    FOR EACH ROW EXECUTE FUNCTION check_order_item_role();
