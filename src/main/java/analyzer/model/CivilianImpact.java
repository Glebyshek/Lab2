package analyzer.model;

public class CivilianImpact {
    private int evacuated;
    private int injured;
    private int missing;
    private String publicExposureRisk;

    public CivilianImpact() {}

    public int getEvacuated() { return evacuated; }
    public void setEvacuated(int v) { this.evacuated = v; }
    public int getInjured() { return injured; }
    public void setInjured(int v) { this.injured = v; }
    public int getMissing() { return missing; }
    public void setMissing(int v) { this.missing = v; }
    public String getPublicExposureRisk() { return publicExposureRisk; }
    public void setPublicExposureRisk(String v) { this.publicExposureRisk = v; }
}
