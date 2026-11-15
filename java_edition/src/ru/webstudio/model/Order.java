package java_edition.src.ru.webstudio.model;

import java.util.ArrayList;
import java.util.List;

import java_edition.src.ru.webstudio.model.enums.OrderStatus;
import java_edition.src.ru.webstudio.model.enums.SiteType;

public class Order {
    private final int id;
    private final Client client;
    private final SiteType siteType;
    private final double complexityCoef;
    private final double urgencyCoef;
    private final int teamSize;
    private final double hoursPerDay;
    private final int desiredDays;
    private final List<OrderItem> items = new ArrayList<>();
    private OrderStatus status;

    public Order(int id, Client client, SiteType siteType, double complexityCoef,
                 double urgencyCoef, int teamSize, double hoursPerDay, int desiredDays) {
        if (complexityCoef < 1.0 || complexityCoef > 2.0) {
            throw new IllegalArgumentException(
                "Коэффициент сложности должен быть в диапазоне [1.0; 2.0]");
        }
        if (urgencyCoef < 1.0 || urgencyCoef > 2.0) {
            throw new IllegalArgumentException(
                "Коэффициент срочности должен быть в диапазоне [1.0; 2.0]");
        }
        if (teamSize < 1) {
            throw new IllegalArgumentException("Число исполнителей должно быть не меньше 1");
        }
        if (hoursPerDay <= 0 || hoursPerDay > 12) {
            throw new IllegalArgumentException(
                "Рабочий день должен быть в диапазоне (0; 12] часов");
        }
        if (desiredDays < 1) {
            throw new IllegalArgumentException("Желаемый срок должен быть не меньше 1 дня");
        }
        this.id = id;
        this.client = client;
        this.siteType = siteType;
        this.complexityCoef = complexityCoef;
        this.urgencyCoef = urgencyCoef;
        this.teamSize = teamSize;
        this.hoursPerDay = hoursPerDay;
        this.desiredDays = desiredDays;
        this.status = OrderStatus.NEW;
    }

    public void addItem(OrderItem item) { items.add(item); }

    public int getId() { return id; }
    public Client getClient() { return client; }
    public SiteType getSiteType() { return siteType; }
    public double getComplexityCoef() { return complexityCoef; }
    public double getUrgencyCoef() { return urgencyCoef; }
    public int getTeamSize() { return teamSize; }
    public double getHoursPerDay() { return hoursPerDay; }
    public int getDesiredDays() { return desiredDays; }
    public List<OrderItem> getItems() { return List.copyOf(items); }
    public OrderStatus getStatus() { return status; }

    /** Смена статуса с проверкой допустимости перехода. */
    public void setStatus(OrderStatus next) {
        if (!status.canTransitionTo(next)) {
            throw new IllegalStateException("Недопустимый переход статуса: "
                + status.getDisplayName() + " -> " + next.getDisplayName());
        }
        this.status = next;
    }
}
