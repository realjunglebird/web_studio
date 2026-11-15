package java_edition.src.ru.webstudio.model;

import java_edition.src.ru.webstudio.model.enums.Role;

public class IntegrationService extends ServiceItem {
    public IntegrationService(int id, String code, String name,
                              double baseHours, double hourlyRate) {
        super(id, code, name, baseHours, hourlyRate);
    }
    @Override public Role getRequiredRole() { return Role.BACKEND; }
    @Override public String getUnitName() { return "интеграция"; }
}
