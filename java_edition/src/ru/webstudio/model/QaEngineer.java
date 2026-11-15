package java_edition.src.ru.webstudio.model;

import java_edition.src.ru.webstudio.model.enums.Role;

public class QaEngineer extends Executor {
    private final String automationTool;

    public QaEngineer(int id, String code, String fullName, double hoursPerDay,
                      boolean available, String automationTool) {
        super(id, code, fullName, hoursPerDay, available);
        this.automationTool = automationTool;
    }

    @Override public Role getRole() { return Role.QA; }

    @Override public String describeResponsibilities() {
        return "Функциональное и регрессионное тестирование, автотесты на "
             + automationTool;
    }
}
