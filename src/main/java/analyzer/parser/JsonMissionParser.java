package analyzer.parser;
import analyzer.model.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonMissionParser implements MissionParser {
    @Override
    public boolean canParse(String fileName, String content) {
        return fileName.toLowerCase().endsWith(".json") || content.trim().startsWith("{");
    }
    @Override
    public Mission parse(String content) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(content);

        MissionBuilder b = new MissionBuilder();
        b.setMissionId(root.get("missionId").asText());
        b.setDate(root.get("date").asText());
        b.setLocation(root.get("location").asText());
        b.setOutcome(root.get("outcome").asText());

        if (root.has("damageCost")) {
            b.setDamageCost(root.get("damageCost").asLong());
        }

        JsonNode curseNode = root.get("curse");
        b.setCurse(curseNode.get("name").asText(), curseNode.get("threatLevel").asText());

        if (root.has("sorcerers")) {
            for (JsonNode s : root.get("sorcerers")) {
                b.addSorcerer(s.get("name").asText(), s.get("rank").asText());
            }
        }

        if (root.has("techniques")) {
            for (JsonNode t : root.get("techniques")) {
                b.addTechnique(
                    t.get("name").asText(),
                    t.get("type").asText(),
                    t.get("owner").asText(),
                    t.has("damage") ? t.get("damage").asLong() : 0
                );
            }
        }

        if (root.has("economicAssessment")) {
            JsonNode ea = root.get("economicAssessment");
            EconomicAssessment eco = new EconomicAssessment();
            if (ea.has("totalDamageCost")) eco.setTotalDamageCost(ea.get("totalDamageCost").asLong());
            if (ea.has("infrastructureDamage")) eco.setInfrastructureDamage(ea.get("infrastructureDamage").asLong());
            if (ea.has("commercialDamage")) eco.setCommercialDamage(ea.get("commercialDamage").asLong());
            if (ea.has("transportDamage")) eco.setTransportDamage(ea.get("transportDamage").asLong());
            if (ea.has("recoveryEstimateDays")) eco.setRecoveryEstimateDays(ea.get("recoveryEstimateDays").asInt());
            if (ea.has("insuranceCovered")) eco.setInsuranceCovered(ea.get("insuranceCovered").asBoolean());
            b.setEconomicAssessment(eco);
        }

        if (root.has("civilianImpact")) {
            JsonNode ci = root.get("civilianImpact");
            CivilianImpact civ = new CivilianImpact();
            if (ci.has("evacuated")) civ.setEvacuated(ci.get("evacuated").asInt());
            if (ci.has("injured")) civ.setInjured(ci.get("injured").asInt());
            if (ci.has("missing")) civ.setMissing(ci.get("missing").asInt());
            if (ci.has("publicExposureRisk")) civ.setPublicExposureRisk(ci.get("publicExposureRisk").asText());
            b.setCivilianImpact(civ);
        }

        if (root.has("enemyActivity")) {
            JsonNode en = root.get("enemyActivity");
            EnemyActivity enemy = new EnemyActivity();
            if (en.has("behaviorType")) enemy.setBehaviorType(en.get("behaviorType").asText());
            if (en.has("targetPriority")) enemy.setTargetPriority(en.get("targetPriority").asText());
            if (en.has("mobility")) enemy.setMobility(en.get("mobility").asText());
            if (en.has("escalationRisk")) enemy.setEscalationRisk(en.get("escalationRisk").asText());
            b.setEnemyActivity(enemy);
        }

        if (root.has("environmentConditions")) {
            JsonNode env = root.get("environmentConditions");
            EnvironmentConditions ec = new EnvironmentConditions();
            if (env.has("weather")) ec.setWeather(env.get("weather").asText());
            if (env.has("timeOfDay")) ec.setTimeOfDay(env.get("timeOfDay").asText());
            if (env.has("visibility")) ec.setVisibility(env.get("visibility").asText());
            if (env.has("cursedEnergyDensity")) ec.setCursedEnergyDensity(env.get("cursedEnergyDensity").asInt());
            b.setEnvironmentConditions(ec);
        }

        if (root.has("operationTimeline")) {
            for (JsonNode ev : root.get("operationTimeline")) {
                b.addTimelineEvent(
                    ev.get("timestamp").asText(),
                    ev.get("type").asText(),
                    ev.get("description").asText()
                );
            }
        }

        return b.build();
    }
}
