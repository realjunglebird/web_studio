package java_edition.src.ru.webstudio.model;

import java_edition.src.ru.webstudio.model.enums.Role;

public class Task {
    private final int itemNo;
    private final OrderItem item;
    private final String name;
    private final Role role;
    private final double hours;

    public Task(int itemNo, OrderItem item, String name, Role role, double hours) {
        this.itemNo = itemNo;
        this.item = item;
        this.name = name;
        this.role = role;
        this.hours = hours;
    }

    public int getItemNo() { return itemNo; }
    public OrderItem getItem() { return item; }
    public String getName() { return name; }
    public Role getRole() { return role; }
    public double getHours() { return hours; }
}
