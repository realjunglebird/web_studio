package java_edition.src.ru.webstudio.service;

import java_edition.src.ru.webstudio.model.Estimation;
import java_edition.src.ru.webstudio.model.Order;

public interface IEstimator {
    Estimation estimate(Order order);
}
