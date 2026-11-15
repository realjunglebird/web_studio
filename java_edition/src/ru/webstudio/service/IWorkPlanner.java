package java_edition.src.ru.webstudio.service;

import java.util.List;

import java_edition.src.ru.webstudio.model.Executor;
import java_edition.src.ru.webstudio.model.Order;
import java_edition.src.ru.webstudio.model.WorkPlan;

public interface IWorkPlanner {
    WorkPlan plan(Order order, List<Executor> executors);
}
