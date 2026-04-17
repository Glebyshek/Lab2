package analyzer.parser;
import analyzer.model.*;

public class LogMissionParser implements MissionParser {
    @Override
    public boolean canParse(String fileName, String content) {
        // Файл без известного расширения, содержимое начинается с MISSION_CREATED
        if (fileName.toLowerCase().endsWith(".json") || fileName.toLowerCase().endsWith(".xml") ||
            fileName.toLowerCase().endsWith(".txt") || fileName.toLowerCase().endsWith(".yaml") ||
            fileName.toLowerCase().endsWith(".yml")) {
            return false;
        }
        return content.trim().startsWith("MISSION_CREATED|");
    }
    @Override
    public Mission parse(String content) throws Exception {
        MissionBuilder b = new MissionBuilder();
        CivilianImpact civ = null;
        EnemyActivity enemy = null;

        String[] lines = content.split("\\r?\\n");
        for (String line : lines) {
            line = line.trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\|");
            String type = parts[0];

            switch (type) {
                case "MISSION_CREATED":
                    b.setMissionId(parts[1]);
                    b.setDate(parts[2]);
                    b.setLocation(parts[3]);
                    break;

                case "CURSE_DETECTED":
                    b.setCurse(parts[1], parts[2]);
                    break;

                case "SORCERER_ASSIGNED":
                    b.addSorcerer(parts[1], parts[2]);
                    break;

                case "TECHNIQUE_USED":
                    long dmg = parts.length > 4 ? Long.parseLong(parts[4]) : 0;
                    b.addTechnique(parts[1], parts[2], parts[3], dmg);
                    break;

                case "TIMELINE_EVENT":
                    b.addTimelineEvent(parts[1], parts[2], parts[3]);
                    break;

                case "ENEMY_ACTION":
                    if (enemy == null) enemy = new EnemyActivity();
                    enemy.getAttackPatterns().add(parts[2]);
                    if (enemy.getBehaviorType() == null) enemy.setBehaviorType(parts[1]);
                    break;

                case "CIVILIAN_IMPACT":
                    civ = new CivilianImpact();
                    for (int i = 1; i < parts.length; i++) {
                        String[] kv = parts[i].split("=");
                        if (kv.length == 2) {
                            switch (kv[0]) {
                                case "evacuated": civ.setEvacuated(Integer.parseInt(kv[1])); break;
                                case "injured": civ.setInjured(Integer.parseInt(kv[1])); break;
                                case "missing": civ.setMissing(Integer.parseInt(kv[1])); break;
                            }
                        }
                    }
                    break;

                case "MISSION_RESULT":
                    b.setOutcome(parts[1]);
                    if (parts.length > 2) {
                        String costPart = parts[2];
                        if (costPart.startsWith("damageCost=")) {
                            b.setDamageCost(Long.parseLong(costPart.split("=")[1]));
                        }
                    }
                    break;
            }
        }

        if (civ != null) b.setCivilianImpact(civ);
        if (enemy != null) b.setEnemyActivity(enemy);

        return b.build();
    }
}
