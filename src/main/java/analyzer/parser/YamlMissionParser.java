package analyzer.parser;
import analyzer.model.*;
import org.yaml.snakeyaml.Yaml;
import java.util.List;
import java.util.Map;

public class YamlMissionParser implements MissionParser {
    @Override
    public boolean canParse(String fileName, String content) {
        return fileName.toLowerCase().endsWith(".yaml") || fileName.toLowerCase().endsWith(".yml");
    }
    @Override
    @SuppressWarnings("unchecked")
    public Mission parse(String content) throws Exception {
        Yaml yaml = new Yaml();
        Map<String, Object> root = yaml.load(content);

        MissionBuilder b = new MissionBuilder();
        b.setMissionId(str(root.get("missionId")));
        b.setDate(str(root.get("date")));
        b.setLocation(str(root.get("location")));
        b.setOutcome(str(root.get("outcome")));

        if (root.containsKey("damageCost")) {
            b.setDamageCost(lng(root.get("damageCost")));
        }

        Map<String, Object> curse = (Map<String, Object>) root.get("curse");
        b.setCurse(str(curse.get("name")), str(curse.get("threatLevel")));

        if (root.containsKey("sorcerers")) {
            List<Map<String, Object>> sorcerers = (List<Map<String, Object>>) root.get("sorcerers");
            for (Map<String, Object> s : sorcerers) {
                b.addSorcerer(str(s.get("name")), str(s.get("rank")));
            }
        }

        if (root.containsKey("techniques")) {
            List<Map<String, Object>> techniques = (List<Map<String, Object>>) root.get("techniques");
            for (Map<String, Object> t : techniques) {
                b.addTechnique(str(t.get("name")), str(t.get("type")), str(t.get("owner")),
                    t.containsKey("damage") ? lng(t.get("damage")) : 0);
            }
        }

        if (root.containsKey("economicAssessment")) {
            Map<String, Object> ea = (Map<String, Object>) root.get("economicAssessment");
            EconomicAssessment eco = new EconomicAssessment();
            if (ea.containsKey("totalDamageCost")) eco.setTotalDamageCost(lng(ea.get("totalDamageCost")));
            if (ea.containsKey("infrastructureDamage")) eco.setInfrastructureDamage(lng(ea.get("infrastructureDamage")));
            if (ea.containsKey("commercialDamage")) eco.setCommercialDamage(lng(ea.get("commercialDamage")));
            if (ea.containsKey("transportDamage")) eco.setTransportDamage(lng(ea.get("transportDamage")));
            if (ea.containsKey("recoveryEstimateDays")) eco.setRecoveryEstimateDays(integer(ea.get("recoveryEstimateDays")));
            if (ea.containsKey("insuranceCovered")) eco.setInsuranceCovered((Boolean) ea.get("insuranceCovered"));
            b.setEconomicAssessment(eco);
        }

        if (root.containsKey("civilianImpact")) {
            Map<String, Object> ci = (Map<String, Object>) root.get("civilianImpact");
            CivilianImpact civ = new CivilianImpact();
            if (ci.containsKey("evacuated")) civ.setEvacuated(integer(ci.get("evacuated")));
            if (ci.containsKey("injured")) civ.setInjured(integer(ci.get("injured")));
            if (ci.containsKey("missing")) civ.setMissing(integer(ci.get("missing")));
            if (ci.containsKey("publicExposureRisk")) civ.setPublicExposureRisk(str(ci.get("publicExposureRisk")));
            b.setCivilianImpact(civ);
        }

        if (root.containsKey("enemyActivity")) {
            Map<String, Object> en = (Map<String, Object>) root.get("enemyActivity");
            EnemyActivity enemy = new EnemyActivity();
            if (en.containsKey("behaviorType")) enemy.setBehaviorType(str(en.get("behaviorType")));
            if (en.containsKey("targetPriority")) enemy.setTargetPriority(str(en.get("targetPriority")));
            if (en.containsKey("mobility")) enemy.setMobility(str(en.get("mobility")));
            if (en.containsKey("escalationRisk")) enemy.setEscalationRisk(str(en.get("escalationRisk")));
            b.setEnemyActivity(enemy);
        }

        if (root.containsKey("environmentConditions")) {
            Map<String, Object> env = (Map<String, Object>) root.get("environmentConditions");
            EnvironmentConditions ec = new EnvironmentConditions();
            if (env.containsKey("weather")) ec.setWeather(str(env.get("weather")));
            if (env.containsKey("timeOfDay")) ec.setTimeOfDay(str(env.get("timeOfDay")));
            if (env.containsKey("visibility")) ec.setVisibility(str(env.get("visibility")));
            if (env.containsKey("cursedEnergyDensity")) ec.setCursedEnergyDensity(integer(env.get("cursedEnergyDensity")));
            b.setEnvironmentConditions(ec);
        }

        return b.build();
    }

    private String str(Object o) { return o == null ? "" : o.toString(); }
    private long lng(Object o) { return o instanceof Number ? ((Number) o).longValue() : Long.parseLong(o.toString()); }
    private int integer(Object o) { return o instanceof Number ? ((Number) o).intValue() : Integer.parseInt(o.toString()); }
}
