package java_edition.src.ru.webstudio.model;

import java_edition.src.ru.webstudio.model.enums.Role;

public class LayoutService extends ServiceItem {
    public LayoutService(int id, String code, String name,
                         double baseHours, double hourlyRate) {
        super(id, code, name, baseHours, hourlyRate);
    }
    @Override public Role getRequiredRole() { return Role.FRONTEND; }
    @Override public String getUnitName() { return "страница"; }
}
