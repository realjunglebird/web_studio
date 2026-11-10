import math


def estimate_order(items: list, services: dict,
                   complexity: float, urgency: float) -> dict:
    """Рассчитывает трудоёмкость и стоимость заказа по позициям."""
    total_hours = 0.0
    base_cost = 0.0
    rows = []
    for item in items:
        service = services[item["service_code"]]
        hours = service["base_hours"] * item["quantity"]
        cost = hours * service["hourly_rate"]
        total_hours += hours
        base_cost += cost
        rows.append({"name": service["name"], "quantity": item["quantity"],
                     "hours": hours, "cost": cost})
    return {"rows": rows,
            "hours": round(total_hours * complexity),
            "base_cost": base_cost,
            "total_cost": round(base_cost * complexity * urgency)}


def calculate_duration(hours: float, team_size: int,
                       hours_per_day: float) -> int:
    """Определяет длительность проекта в рабочих днях (округление вверх)."""
    return math.ceil(hours / (team_size * hours_per_day))


def build_estimate(items: list, services: dict, complexity: float,
                   urgency: float, team_size: int, hours_per_day: float,
                   desired_days: int) -> dict:
    """Формирует итоговый расчёт: стоимость, срок, предупреждение."""
    result = estimate_order(items, services, complexity, urgency)
    days = calculate_duration(result["hours"], team_size, hours_per_day)
    result["days"] = days
    result["warning"] = (
        f"Срок {days} дн. превышает желаемый ({desired_days} дн.): "
        "увеличьте состав команды или пересогласуйте срок."
        if days > desired_days else ""
    )
    return result
