package java_edition.src.ru.webstudio.model;

public class Estimation {
    private final double laborHours;
    private final double baseCost;
    private final long totalCost;
    private final int totalDays;
    private final String warning;

    public Estimation(double laborHours, double baseCost, long totalCost,
                      int totalDays, String warning) {
        this.laborHours = laborHours;
        this.baseCost = baseCost;
        this.totalCost = totalCost;
        this.totalDays = totalDays;
        this.warning = warning;
    }

    public double getLaborHours() { return laborHours; }
    public double getBaseCost() { return baseCost; }
    public long getTotalCost() { return totalCost; }
    public int getTotalDays() { return totalDays; }
    public String getWarning() { return warning; }
}
