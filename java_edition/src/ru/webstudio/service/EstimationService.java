package java_edition.src.ru.webstudio.service;

import java.util.List;

import java_edition.src.ru.webstudio.model.Estimation;
import java_edition.src.ru.webstudio.model.Order;
import java_edition.src.ru.webstudio.model.OrderItem;

public class EstimationService implements IEstimator {

    @Override
    public Estimation estimate(Order order) {
        List<String> errors = OrderValidator.validate(order);
        if (!errors.isEmpty()) {
            throw new IllegalArgumentException(String.join("; ", errors));
        }

        double totalHours = 0.0;
        double baseCost = 0.0;
        for (OrderItem item : order.getItems()) {
            double hours = item.getService().estimateHours(item.getQuantity());
            totalHours += hours;
            baseCost += hours * item.getService().getHourlyRate();
        }

        double laborHours = round2(totalHours * order.getComplexityCoef());
        long totalCost = Math.round(baseCost * order.getComplexityCoef()
                                             * order.getUrgencyCoef());
        int days = (int) Math.ceil(laborHours
                     / (order.getTeamSize() * order.getHoursPerDay()));

        String warning = days > order.getDesiredDays()
            ? "Срок " + days + " дн. превышает желаемый (" + order.getDesiredDays()
              + " дн.): увеличьте состав команды или пересогласуйте срок."
            : "";

        return new Estimation(laborHours, baseCost, totalCost, days, warning);
    }

    private static double round2(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
