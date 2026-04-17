package analyzer.model;

public class EconomicAssessment {
    private long totalDamageCost;
    private long infrastructureDamage;
    private long commercialDamage;
    private long transportDamage;
    private int recoveryEstimateDays;
    private boolean insuranceCovered;

    public EconomicAssessment() {}

    public long getTotalDamageCost() { return totalDamageCost; }
    public void setTotalDamageCost(long v) { this.totalDamageCost = v; }
    public long getInfrastructureDamage() { return infrastructureDamage; }
    public void setInfrastructureDamage(long v) { this.infrastructureDamage = v; }
    public long getCommercialDamage() { return commercialDamage; }
    public void setCommercialDamage(long v) { this.commercialDamage = v; }
    public long getTransportDamage() { return transportDamage; }
    public void setTransportDamage(long v) { this.transportDamage = v; }
    public int getRecoveryEstimateDays() { return recoveryEstimateDays; }
    public void setRecoveryEstimateDays(int v) { this.recoveryEstimateDays = v; }
    public boolean isInsuranceCovered() { return insuranceCovered; }
    public void setInsuranceCovered(boolean v) { this.insuranceCovered = v; }
}
