package java_edition.src.ru.webstudio.model;

public class OrderItem {
    private final int id;
    private final ServiceItem service;
    private final int quantity;
    private Executor executor;
    private double plannedHours;

    public OrderItem(int id, ServiceItem service, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество должно быть положительным");
        }
        this.id = id;
        this.service = service;
        this.quantity = quantity;
    }

    /** Назначение исполнителя с проверкой соответствия роли. */
    public void assign(Executor executor, double hours) {
        if (executor.getRole() != service.getRequiredRole()) {
            throw new IllegalArgumentException("Исполнитель " + executor.getFullName()
                + " не имеет роли " + service.getRequiredRole().getDisplayName());
        }
        this.executor = executor;
        this.plannedHours = hours;
    }

    public int getId() { return id; }
    public ServiceItem getService() { return service; }
    public int getQuantity() { return quantity; }
    public Executor getExecutor() { return executor; }
    public double getPlannedHours() { return plannedHours; }
}
