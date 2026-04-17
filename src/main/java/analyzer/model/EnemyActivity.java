package analyzer.model;
import java.util.ArrayList;
import java.util.List;

public class EnemyActivity {
    private String behaviorType;
    private String targetPriority;
    private String mobility;
    private String escalationRisk;
    private List<String> attackPatterns;
    private List<String> countermeasuresUsed;

    public EnemyActivity() {
        this.attackPatterns = new ArrayList<>();
        this.countermeasuresUsed = new ArrayList<>();
    }

    public String getBehaviorType() { return behaviorType; }
    public void setBehaviorType(String v) { this.behaviorType = v; }
    public String getTargetPriority() { return targetPriority; }
    public void setTargetPriority(String v) { this.targetPriority = v; }
    public String getMobility() { return mobility; }
    public void setMobility(String v) { this.mobility = v; }
    public String getEscalationRisk() { return escalationRisk; }
    public void setEscalationRisk(String v) { this.escalationRisk = v; }
    public List<String> getAttackPatterns() { return attackPatterns; }
    public void setAttackPatterns(List<String> v) { this.attackPatterns = v; }
    public List<String> getCountermeasuresUsed() { return countermeasuresUsed; }
    public void setCountermeasuresUsed(List<String> v) { this.countermeasuresUsed = v; }
}
