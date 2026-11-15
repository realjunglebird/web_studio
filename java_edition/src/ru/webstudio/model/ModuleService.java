package java_edition.src.ru.webstudio.model;

import java_edition.src.ru.webstudio.model.enums.Role;

public class ModuleService extends ServiceItem {
    public ModuleService(int id, String code, String name,
                         double baseHours, double hourlyRate) {
        super(id, code, name, baseHours, hourlyRate);
    }
    @Override public Role getRequiredRole() { return Role.BACKEND; }
    @Override public String getUnitName() { return "модуль"; }
}
