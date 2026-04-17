package analyzer.model;
import java.util.List;

public class MissionBuilder {
    private final Mission mission;

    public MissionBuilder() {
        this.mission = new Mission();
    }

    public MissionBuilder setMissionId(String v) { mission.setMissionId(v); return this; }
    public MissionBuilder setDate(String v) { mission.setDate(v); return this; }
    public MissionBuilder setLocation(String v) { mission.setLocation(v); return this; }
    public MissionBuilder setOutcome(String v) { mission.setOutcome(v); return this; }
    public MissionBuilder setDamageCost(long v) { mission.setDamageCost(v); return this; }

    public MissionBuilder setCurse(String name, String threatLevel) {
        mission.setCurse(new Curse(name, threatLevel));
        return this;
    }

    public MissionBuilder addSorcerer(String name, String rank) {
        mission.addSorcerer(new Sorcerer(name, rank));
        return this;
    }

    public MissionBuilder addTechnique(String name, String type, String owner, long damage) {
        mission.addTechnique(new Technique(name, type, owner, damage));
        return this;
    }

    public MissionBuilder setEconomicAssessment(EconomicAssessment v) {
        mission.setEconomicAssessment(v);
        return this;
    }

    public MissionBuilder setCivilianImpact(CivilianImpact v) {
        mission.setCivilianImpact(v);
        return this;
    }

    public MissionBuilder setEnemyActivity(EnemyActivity v) {
        mission.setEnemyActivity(v);
        return this;
    }

    public MissionBuilder setEnvironmentConditions(EnvironmentConditions v) {
        mission.setEnvironmentConditions(v);
        return this;
    }

    public MissionBuilder addTimelineEvent(String timestamp, String type, String description) {
        mission.addTimelineEvent(new TimelineEvent(timestamp, type, description));
        return this;
    }

    public MissionBuilder setNotes(String v) { mission.setNotes(v); return this; }

    public Mission build() {
        return mission;
    }
}
