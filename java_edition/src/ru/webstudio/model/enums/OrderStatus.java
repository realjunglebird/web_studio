package java_edition.src.ru.webstudio.model.enums;

public enum OrderStatus {
    NEW("Новый"),
    ESTIMATION("Оценка"),
    IN_PROGRESS("В работе"),
    TESTING("Тестирование"),
    DONE("Завершён");

    private final String displayName;
    OrderStatus(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }

    /** Допустимые переходы жизненного цикла заказа. */
    public boolean canTransitionTo(OrderStatus next) {
        return switch (this) {
            case NEW -> next == ESTIMATION;
            case ESTIMATION -> next == IN_PROGRESS;
            case IN_PROGRESS -> next == TESTING;
            case TESTING -> next == IN_PROGRESS || next == DONE;
            case DONE -> false;
        };
    }
}
