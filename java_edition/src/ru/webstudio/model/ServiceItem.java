package java_edition.src.ru.webstudio.model;

import java_edition.src.ru.webstudio.model.enums.Role;

public abstract class ServiceItem {
    private final int id;
    private final String code;
    private final String name;
    private final double baseHours;
    private final double hourlyRate;

    protected ServiceItem(int id, String code, String name,
                          double baseHours, double hourlyRate) {
        if (baseHours < 0 || hourlyRate < 0) {
            throw new IllegalArgumentException(
                "Норматив трудоёмкости и ставка не могут быть отрицательными");
        }
        this.id = id;
        this.code = code;
        this.name = name;
        this.baseHours = baseHours;
        this.hourlyRate = hourlyRate;
    }

    public int getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public double getBaseHours() { return baseHours; }
    public double getHourlyRate() { return hourlyRate; }

    /** Трудоёмкость позиции; может переопределяться в наследниках. */
    public double estimateHours(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество должно быть положительным");
        }
        return baseHours * quantity;
    }

    public abstract Role getRequiredRole();
    public abstract String getUnitName();
}
