package java_edition.src.ru.webstudio.app;

import java.util.List;

import java_edition.src.ru.webstudio.model.*;
import java_edition.src.ru.webstudio.model.enums.OrderStatus;
import java_edition.src.ru.webstudio.model.enums.SiteType;
import java_edition.src.ru.webstudio.service.*;

public class Main {

    public static void main(String[] args) {
        ServiceItem design = new DesignService(1, "design_page",
            "Дизайн уникальной страницы", 6, 1500);
        ServiceItem layout = new LayoutService(2, "layout_page",
            "Адаптивная вёрстка страницы", 8, 1800);
        ServiceItem catalog = new ModuleService(3, "catalog_module",
            "Модуль каталога товаров", 40, 2200);
        ServiceItem payment = new IntegrationService(4, "payment_integration",
            "Интеграция онлайн-оплаты", 16, 2200);

        List<Executor> executors = List.of(
            new Designer(1, "designer_1", "Иванов И.И.", 6, true, "Figma"),
            new FrontendDeveloper(2, "frontend_1", "Петров П.П.", 6, true, "React"),
            new BackendDeveloper(3, "backend_1", "Сидоров С.С.", 6, true, "Spring Boot"),
            new BackendDeveloper(4, "backend_2", "Кузнецов К.К.", 6, true, "Laravel"));

        Client client = new Client(1, "ООО «Ромашка»", "Смирнов А.В.",
            "info@romashka.ru", "+7 495 000-00-00");
        Order order = new Order(1, client, SiteType.SHOP, 1.2, 1.0, 2, 6, 20);
        order.addItem(new OrderItem(1, design, 5));
        order.addItem(new OrderItem(2, layout, 5));
        order.addItem(new OrderItem(3, catalog, 1));
        order.addItem(new OrderItem(4, payment, 1));

        IEstimator estimator = new EstimationService();
        Estimation estimation = estimator.estimate(order);

        System.out.println("=== Расчёт стоимости и срока ===");
        for (OrderItem item : order.getItems()) {
            double hours = item.getService().estimateHours(item.getQuantity());
            System.out.printf("%-32s%7d%8.1f%17.2f%n",
                item.getService().getName(), item.getQuantity(), hours,
                hours * item.getService().getHourlyRate());
        }
        System.out.println("Трудоёмкость: " + estimation.getLaborHours() + " ч.");
        System.out.println("Итого с коэффициентами: " + estimation.getTotalCost() + " руб.");
        System.out.println("Ориентировочный срок: " + estimation.getTotalDays()
            + " рабочих дней.");
        if (!estimation.getWarning().isEmpty()) {
            System.out.println("ВНИМАНИЕ: " + estimation.getWarning());
        }

        IWorkPlanner planner = new WorkPlanningService();
        WorkPlan plan = planner.plan(order, executors);

        System.out.println("\n=== План работ ===");
        for (Assignment a : plan.getAssignments()) {
            System.out.printf("%-32s%-11s%7.1f  %s%n",
                a.getTask().getName(),
                a.getTask().getRole().name().toLowerCase(),
                a.getTask().getHours(),
                a.getExecutor().getFullName());
        }
        System.out.println("Загрузка: " + plan.getLoads());
        System.out.println("Плановый срок: " + plan.getDays() + " рабочих дней.");
        for (String w : plan.getWarnings()) {
            System.out.println("ВНИМАНИЕ: " + w);
        }

        System.out.println("\n=== Полиморфизм: обязанности исполнителей ===");
        for (Executor e : executors) {
            System.out.println(e.getFullName() + " — " + e.describeResponsibilities());
        }

        System.out.println("\n=== Статусная модель заказа ===");
        order.setStatus(OrderStatus.ESTIMATION);
        order.setStatus(OrderStatus.IN_PROGRESS);
        System.out.println("Текущий статус: " + order.getStatus().getDisplayName());
        try {
            order.setStatus(OrderStatus.NEW);
        } catch (IllegalStateException ex) {
            System.out.println("Проверка пройдена: " + ex.getMessage());
        }
    }
}
