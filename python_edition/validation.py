def validate_order(items: list, services: dict, complexity: float,
                   urgency: float, team_size: int, hours_per_day: float,
                   desired_days: int) -> list:
    """Проверяет корректность исходных данных заказа.
    Возвращает список сообщений об ошибках (пустой список — данные верны)."""
    errors = []
    if not items:
        errors.append("Заказ не содержит ни одной позиции.")
    for i, item in enumerate(items, start=1):
        if item.get("service_code") not in services:
            errors.append(f"Позиция {i}: услуга "
                          f"'{item.get('service_code')}' отсутствует в прайс-листе.")
        if item.get("quantity", 0) <= 0:
            errors.append(f"Позиция {i}: количество должно быть положительным.")
    if not 1.0 <= complexity <= 2.0:
        errors.append("Коэффициент сложности должен быть в диапазоне [1.0; 2.0].")
    if not 1.0 <= urgency <= 2.0:
        errors.append("Коэффициент срочности должен быть в диапазоне [1.0; 2.0].")
    if team_size < 1:
        errors.append("Число исполнителей должно быть не меньше 1.")
    if not 0 < hours_per_day <= 12:
        errors.append("Рабочий день должен быть в диапазоне (0; 12] часов.")
    if desired_days < 1:
        errors.append("Желаемый срок должен быть не меньше 1 дня.")
    return errors
