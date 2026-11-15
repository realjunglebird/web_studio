package java_edition.src.ru.webstudio.model;

import java.util.List;
import java.util.Map;

public class WorkPlan {
    private final List<Assignment> assignments;
    private final Map<String, Double> loads;
    private final int days;
    private final List<String> warnings;

    public WorkPlan(List<Assignment> assignments, Map<String, Double> loads,
                    int days, List<String> warnings) {
        this.assignments = List.copyOf(assignments);
        this.loads = Map.copyOf(loads);
        this.days = days;
        this.warnings = List.copyOf(warnings);
    }

    public List<Assignment> getAssignments() { return assignments; }
    public Map<String, Double> getLoads() { return loads; }
    public int getDays() { return days; }
    public List<String> getWarnings() { return warnings; }
}
