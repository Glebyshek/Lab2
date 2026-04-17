package analyzer.model;
import java.util.ArrayList;
import java.util.List;

public class Mission {
    private String missionId;
    private String date;
    private String location;
    private String outcome;
    private long damageCost;
    private Curse curse;
    private List<Sorcerer> sorcerers;
    private List<Technique> techniques;

    private EconomicAssessment economicAssessment;
    private CivilianImpact civilianImpact;
    private EnemyActivity enemyActivity;
    private EnvironmentConditions environmentConditions;
    private List<TimelineEvent> operationTimeline;
    private List<String> operationTags;
    private List<String> supportUnits;
    private List<String> recommendations;
    private String notes;

    public Mission() {
        this.sorcerers = new ArrayList<>();
        this.techniques = new ArrayList<>();
        this.operationTimeline = new ArrayList<>();
        this.operationTags = new ArrayList<>();
        this.supportUnits = new ArrayList<>();
        this.recommendations = new ArrayList<>();
    }

    public String getMissionId() { return missionId; }
    public void setMissionId(String v) { this.missionId = v; }
    public String getDate() { return date; }
    public void setDate(String v) { this.date = v; }
    public String getLocation() { return location; }
    public void setLocation(String v) { this.location = v; }
    public String getOutcome() { return outcome; }
    public void setOutcome(String v) { this.outcome = v; }
    public long getDamageCost() { return damageCost; }
    public void setDamageCost(long v) { this.damageCost = v; }

    public Curse getCurse() { return curse; }
    public void setCurse(Curse v) { this.curse = v; }

    public List<Sorcerer> getSorcerers() { return sorcerers; }
    public void setSorcerers(List<Sorcerer> v) { this.sorcerers = v; }
    public void addSorcerer(Sorcerer s) { this.sorcerers.add(s); }

    public List<Technique> getTechniques() { return techniques; }
    public void setTechniques(List<Technique> v) { this.techniques = v; }
    public void addTechnique(Technique t) { this.techniques.add(t); }

    public EconomicAssessment getEconomicAssessment() { return economicAssessment; }
    public void setEconomicAssessment(EconomicAssessment v) { this.economicAssessment = v; }

    public CivilianImpact getCivilianImpact() { return civilianImpact; }
    public void setCivilianImpact(CivilianImpact v) { this.civilianImpact = v; }

    public EnemyActivity getEnemyActivity() { return enemyActivity; }
    public void setEnemyActivity(EnemyActivity v) { this.enemyActivity = v; }

    public EnvironmentConditions getEnvironmentConditions() { return environmentConditions; }
    public void setEnvironmentConditions(EnvironmentConditions v) { this.environmentConditions = v; }

    public List<TimelineEvent> getOperationTimeline() { return operationTimeline; }
    public void setOperationTimeline(List<TimelineEvent> v) { this.operationTimeline = v; }
    public void addTimelineEvent(TimelineEvent e) { this.operationTimeline.add(e); }

    public List<String> getOperationTags() { return operationTags; }
    public void setOperationTags(List<String> v) { this.operationTags = v; }
    public List<String> getSupportUnits() { return supportUnits; }
    public void setSupportUnits(List<String> v) { this.supportUnits = v; }
    public List<String> getRecommendations() { return recommendations; }
    public void setRecommendations(List<String> v) { this.recommendations = v; }
    public String getNotes() { return notes; }
    public void setNotes(String v) { this.notes = v; }
}
