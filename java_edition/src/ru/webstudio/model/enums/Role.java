package java_edition.src.ru.webstudio.model.enums;

public enum Role {
    DESIGNER("Дизайнер"),
    FRONTEND("Фронтенд-разработчик"),
    BACKEND("Бэкенд-разработчик"),
    CONTENT("Контент-менеджер"),
    QA("Тестировщик");

    private final String displayName;
    Role(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
