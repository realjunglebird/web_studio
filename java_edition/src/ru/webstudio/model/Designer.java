package java_edition.src.ru.webstudio.model;

import java_edition.src.ru.webstudio.model.enums.Role;

public class Designer extends Executor {
    private final String designTool;

    public Designer(int id, String code, String fullName, double hoursPerDay,
                    boolean available, String designTool) {
        super(id, code, fullName, hoursPerDay, available);
        this.designTool = designTool;
    }

    @Override public Role getRole() { return Role.DESIGNER; }

    @Override public String describeResponsibilities() {
        return "Разработка макетов и прототипов в " + designTool;
    }
}
