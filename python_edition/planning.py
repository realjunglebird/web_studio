import math


def prepare_tasks(items: list, services: dict, complexity: float) -> list:
    """Формирует список работ с указанием роли и трудоёмкости."""
    tasks = []
    for index, item in enumerate(items, start=1):
        service = services[item["service_code"]]
        tasks.append({
            "item_no": index,
            "service_code": item["service_code"],
            "name": service["name"],
            "role": service["role"],
            "hours": round(service["base_hours"] * item["quantity"] * complexity, 2),
        })
    return tasks


def assign_tasks(tasks: list, executors: list) -> dict:
    """Распределяет работы между исполнителями (жадная стратегия LPT)."""
    available = [e for e in executors if e.get("is_available", True)]
    loads = {e["code"]: 0.0 for e in available}
    assignments = []
    warnings = []

    for task in sorted(tasks, key=lambda t: (-t["hours"], t["item_no"])):
        candidates = [e for e in available if e["role"] == task["role"]]
        if not candidates:
            warnings.append(f"Работа «{task['name']}»: нет доступного "
                            f"исполнителя роли «{task['role']}».")
            continue
        chosen = min(candidates, key=lambda e: (loads[e["code"]], e["code"]))
        loads[chosen["code"]] = round(loads[chosen["code"]] + task["hours"], 2)
        assignments.append({**task, "executor": chosen["code"],
                            "executor_name": chosen["full_name"]})

    return {"assignments": assignments, "loads": loads, "warnings": warnings}


def calculate_plan_days(loads: dict, executors: list) -> int:
    """Определяет срок проекта по наиболее загруженному исполнителю."""
    days = 0
    for executor in executors:
        hours = loads.get(executor["code"], 0.0)
        if hours > 0:
            days = max(days, math.ceil(hours / executor["hours_per_day"]))
    return days


def build_plan(items: list, services: dict, executors: list,
               complexity: float, desired_days: int) -> dict:
    """Формирует план работ: назначения, загрузка, срок, предупреждения."""
    tasks = prepare_tasks(items, services, complexity)
    plan = assign_tasks(tasks, executors)
    plan["days"] = calculate_plan_days(plan["loads"], executors)
    if plan["days"] > desired_days:
        plan["warnings"].append(
            f"Плановый срок {plan['days']} дн. превышает желаемый "
            f"({desired_days} дн.): привлеките дополнительных исполнителей "
            "или пересогласуйте срок."
        )
    return plan
