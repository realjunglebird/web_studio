package java_edition.src.ru.webstudio.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import java_edition.src.ru.webstudio.model.Assignment;
import java_edition.src.ru.webstudio.model.Executor;
import java_edition.src.ru.webstudio.model.Order;
import java_edition.src.ru.webstudio.model.OrderItem;
import java_edition.src.ru.webstudio.model.ServiceItem;
import java_edition.src.ru.webstudio.model.Task;
import java_edition.src.ru.webstudio.model.WorkPlan;

public class WorkPlanningService implements IWorkPlanner {

    @Override
    public WorkPlan plan(Order order, List<Executor> executors) {
        List<Task> tasks = buildTasks(order);
        tasks.sort(Comparator.comparingDouble(Task::getHours).reversed()
                             .thenComparingInt(Task::getItemNo));

        List<Executor> available = new ArrayList<>();
        Map<String, Double> loads = new LinkedHashMap<>();
        for (Executor e : executors) {
            if (e.isAvailable()) {
                available.add(e);
                loads.put(e.getCode(), 0.0);
            }
        }

        List<Assignment> assignments = new ArrayList<>();
        List<String> warnings = new ArrayList<>();

        for (Task task : tasks) {
            Executor chosen = available.stream()
                .filter(e -> e.getRole() == task.getRole())
                .min(Comparator.comparingDouble((Executor e) -> loads.get(e.getCode()))
                               .thenComparing(Executor::getCode))
                .orElse(null);

            if (chosen == null) {
                warnings.add("Работа «" + task.getName() + "»: нет доступного "
                    + "исполнителя роли «" + task.getRole().getDisplayName() + "».");
                continue;
            }

            loads.put(chosen.getCode(), round2(loads.get(chosen.getCode()) + task.getHours()));
            task.getItem().assign(chosen, task.getHours());
            assignments.add(new Assignment(task, chosen));
        }

        int days = 0;
        for (Executor e : executors) {
            double hours = loads.getOrDefault(e.getCode(), 0.0);
            if (hours > 0) {
                days = Math.max(days, (int) Math.ceil(hours / e.getHoursPerDay()));
            }
        }

        if (days > order.getDesiredDays()) {
            warnings.add("Плановый срок " + days + " дн. превышает желаемый ("
                + order.getDesiredDays() + " дн.): привлеките дополнительных "
                + "исполнителей или пересогласуйте срок.");
        }

        return new WorkPlan(assignments, loads, days, warnings);
    }

    private List<Task> buildTasks(Order order) {
        List<Task> tasks = new ArrayList<>();
        int itemNo = 1;
        for (OrderItem item : order.getItems()) {
            ServiceItem service = item.getService();
            double hours = round2(service.estimateHours(item.getQuantity())
                                  * order.getComplexityCoef());
            tasks.add(new Task(itemNo++, item, service.getName(),
                               service.getRequiredRole(), hours));
        }
        return tasks;
    }

    private static double round2(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
