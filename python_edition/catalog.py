import json


def load_services(filepath: str) -> dict:
    """Загружает прайс-лист услуг в словарь для поиска за O(1)."""
    with open(filepath, "r", encoding="utf-8") as f:
        data = json.load(f)
    return {
        s["code"]: {
            "name": s["name"],
            "role": s["role"],
            "base_hours": float(s["base_hours"]),
            "hourly_rate": float(s["hourly_rate"]),
        }
        for s in data
    }


def load_executors(filepath: str) -> list:
    """Загружает список исполнителей студии."""
    with open(filepath, "r", encoding="utf-8") as f:
        return json.load(f)
