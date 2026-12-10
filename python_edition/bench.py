import json
import time
from catalog import load_services, load_executors
from estimator import build_estimate
from planning import build_plan

services = load_services("services.json")
executors = load_executors("executors.json")
with open("order.json", encoding="utf-8") as f:
    order = json.load(f)

for multiplier in (1, 100, 1000, 2500):
    items = order["items"] * multiplier

    t0 = time.perf_counter()
    build_estimate(items, services, order["complexity"], order["urgency"],
                   order["team_size"], order["hours_per_day"], order["desired_days"])
    t1 = time.perf_counter()
    build_plan(items, services, executors, order["complexity"], order["desired_days"])
    t2 = time.perf_counter()

    print(f"{len(items):>6} позиций | расчёт: {(t1 - t0) * 1000:8.3f} мс "
          f"| план: {(t2 - t1) * 1000:8.3f} мс")
