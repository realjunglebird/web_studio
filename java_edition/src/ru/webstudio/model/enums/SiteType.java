package java_edition.src.ru.webstudio.model.enums;

public enum SiteType {
    LANDING("Лендинг"),
    CORPORATE("Корпоративный сайт"),
    SHOP("Интернет-магазин"),
    PORTAL("Портал");

    private final String displayName;
    SiteType(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
