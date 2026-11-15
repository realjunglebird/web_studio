package java_edition.src.ru.webstudio.model;

import java_edition.src.ru.webstudio.model.enums.Role;

public class ContentManager extends Executor {
    private final String cms;

    public ContentManager(int id, String code, String fullName, double hoursPerDay,
                          boolean available, String cms) {
        super(id, code, fullName, hoursPerDay, available);
        this.cms = cms;
    }

    @Override public Role getRole() { return Role.CONTENT; }

    @Override public String describeResponsibilities() {
        return "Наполнение сайта контентом в CMS " + cms;
    }
}
