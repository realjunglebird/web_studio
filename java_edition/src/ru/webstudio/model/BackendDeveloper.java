package java_edition.src.ru.webstudio.model;

import java_edition.src.ru.webstudio.model.enums.Role;

public class BackendDeveloper extends Executor {
    private final String stack;

    public BackendDeveloper(int id, String code, String fullName, double hoursPerDay,
                            boolean available, String stack) {
        super(id, code, fullName, hoursPerDay, available);
        this.stack = stack;
    }

    @Override public Role getRole() { return Role.BACKEND; }

    @Override public String describeResponsibilities() {
        return "Серверная логика, база данных и интеграции на " + stack;
    }
}
