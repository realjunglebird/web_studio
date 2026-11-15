package java_edition.src.ru.webstudio.model;

import java_edition.src.ru.webstudio.model.enums.Role;

public class FrontendDeveloper extends Executor {
    private final String framework;

    public FrontendDeveloper(int id, String code, String fullName, double hoursPerDay,
                             boolean available, String framework) {
        super(id, code, fullName, hoursPerDay, available);
        this.framework = framework;
    }

    @Override public Role getRole() { return Role.FRONTEND; }

    @Override public String describeResponsibilities() {
        return "Адаптивная вёрстка и клиентская логика на " + framework;
    }
}
