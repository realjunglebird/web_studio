import json
from catalog import load_services, load_executors
from validation import validate_order
from estimator import build_estimate
from planning import build_plan


def print_quote(result: dict) -> None:
    """Выводит коммерческое предложение."""
    print("=== Расчёт стоимости и срока ===")
    print(f"{'Услуга':<32}{'Кол-во':>7}{'Часы':>8}{'Стоимость, руб.':>17}")
    for row in result["rows"]:
        print(f"{row['name']:<32}{row['quantity']:>7}"
              f"{row['hours']:>8.1f}{row['cost']:>17.2f}")
    print(f"Итого с коэффициентами: {result['total_cost']} руб.")
    print(f"Ориентировочный срок: {result['days']} рабочих дней.")
    if result["warning"]:
        print("ВНИМАНИЕ:", result["warning"])


def print_plan(plan: dict) -> None:
    """Выводит план работ и загрузку исполнителей."""
    print("\n=== План работ ===")
    print(f"{'Работа':<32}{'Роль':<11}{'Часы':>7}  Исполнитель")
    for a in plan["assignments"]:
        print(f"{a['name']:<32}{a['role']:<11}{a['hours']:>7.1f}  {a['executor_name']}")
    print("Загрузка:", {k: v for k, v in plan["loads"].items() if v > 0})
    print(f"Плановый срок: {plan['days']} рабочих дней.")
    for w in plan["warnings"]:
        print("ВНИМАНИЕ:", w)


def main() -> None:
    services = load_services("services.json")
    executors = load_executors("executors.json")
    with open("order.json", encoding="utf-8") as f:
        order = json.load(f)

    errors = validate_order(order["items"], services, order["complexity"],
                            order["urgency"], order["team_size"],
                            order["hours_per_day"], order["desired_days"])
    if errors:
        print("Ошибки в исходных данных:")
        for e in errors:
            print(" -", e)
        return

    result = build_estimate(order["items"], services, order["complexity"],
                            order["urgency"], order["team_size"],
                            order["hours_per_day"], order["desired_days"])
    plan = build_plan(order["items"], services, executors,
                      order["complexity"], order["desired_days"])
    print_quote(result)
    print_plan(plan)

    with open("estimation.json", "w", encoding="utf-8") as f:
        json.dump({"estimation": result, "plan": plan}, f,
                  ensure_ascii=False, indent=2)


if __name__ == "__main__":
    main()
