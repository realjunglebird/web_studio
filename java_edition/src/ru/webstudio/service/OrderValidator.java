package java_edition.src.ru.webstudio.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import java_edition.src.ru.webstudio.model.Order;
import java_edition.src.ru.webstudio.model.OrderItem;

public final class OrderValidator {

    private OrderValidator() { }

    public static List<String> validate(Order order) {
        List<String> errors = new ArrayList<>();
        if (order.getItems().isEmpty()) {
            errors.add("Заказ не содержит ни одной позиции.");
        }
        Set<String> codes = new HashSet<>();
        for (OrderItem item : order.getItems()) {
            if (!codes.add(item.getService().getCode())) {
                errors.add("Услуга '" + item.getService().getCode()
                    + "' входит в заказ более одного раза.");
            }
        }
        return errors;
    }
}
