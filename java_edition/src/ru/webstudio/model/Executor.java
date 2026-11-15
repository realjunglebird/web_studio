package java_edition.src.ru.webstudio.model;

import java_edition.src.ru.webstudio.model.enums.Role;

public abstract class Executor {
    private final int id;
    private final String code;
    private final String fullName;
    private final double hoursPerDay;
    private boolean available;

    protected Executor(int id, String code, String fullName,
                       double hoursPerDay, boolean available) {
        if (hoursPerDay <= 0 || hoursPerDay > 12) {
            throw new IllegalArgumentException(
                "Рабочий день должен быть в диапазоне (0; 12] часов");
        }
        this.id = id;
        this.code = code;
        this.fullName = fullName;
        this.hoursPerDay = hoursPerDay;
        this.available = available;
    }

    public int getId() { return id; }
    public String getCode() { return code; }
    public String getFullName() { return fullName; }
    public double getHoursPerDay() { return hoursPerDay; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public abstract Role getRole();
    public abstract String describeResponsibilities();
}
