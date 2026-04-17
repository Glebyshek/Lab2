package analyzer.model;

public class EnvironmentConditions {
    private String weather;
    private String timeOfDay;
    private String visibility;
    private int cursedEnergyDensity;

    public EnvironmentConditions() {}

    public String getWeather() { return weather; }
    public void setWeather(String v) { this.weather = v; }
    public String getTimeOfDay() { return timeOfDay; }
    public void setTimeOfDay(String v) { this.timeOfDay = v; }
    public String getVisibility() { return visibility; }
    public void setVisibility(String v) { this.visibility = v; }
    public int getCursedEnergyDensity() { return cursedEnergyDensity; }
    public void setCursedEnergyDensity(int v) { this.cursedEnergyDensity = v; }
}
