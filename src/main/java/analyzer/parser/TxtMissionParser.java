package analyzer.parser;
import analyzer.model.*;
import java.util.HashMap;
import java.util.Map;

public class TxtMissionParser implements MissionParser {
    @Override
    public boolean canParse(String fileName, String content) {
        return fileName.toLowerCase().endsWith(".txt") ||
               (content.contains("[MISSION]") && content.contains("="));
    }
    @Override
    public Mission parse(String content) throws Exception {
        MissionBuilder b = new MissionBuilder();
        String[] lines = content.split("\\r?\\n");
        String currentSection = "";

        String curseName = "";
        String curseThreat = "";
        Sorcerer currentSorcerer = null;
        Technique currentTechnique = null;
        EnvironmentConditions env = null;

        for (String line : lines) {
            line = line.trim();
            if (line.isEmpty()) continue;

            if (line.startsWith("[") && line.endsWith("]")) {
                if (currentSorcerer != null) { b.addSorcerer(currentSorcerer.getName(), currentSorcerer.getRank()); currentSorcerer = null; }
                if (currentTechnique != null) { b.addTechnique(currentTechnique.getName(), currentTechnique.getType(), currentTechnique.getOwner(), currentTechnique.getDamage()); currentTechnique = null; }

                currentSection = line.substring(1, line.length() - 1);

                if (currentSection.equals("SORCERER")) currentSorcerer = new Sorcerer();
                if (currentSection.equals("TECHNIQUE")) currentTechnique = new Technique();
                if (currentSection.equals("ENVIRONMENT")) env = new EnvironmentConditions();
                continue;
            }

            int eq = line.indexOf('=');
            if (eq == -1) continue;
            String key = line.substring(0, eq).trim();
            String value = line.substring(eq + 1).trim();

            switch (currentSection) {
                case "MISSION":
                    switch (key) {
                        case "missionId": b.setMissionId(value); break;
                        case "date": b.setDate(value); break;
                        case "location": b.setLocation(value); break;
                        case "outcome": b.setOutcome(value); break;
                        case "damageCost": b.setDamageCost(Long.parseLong(value)); break;
                    }
                    break;
                case "CURSE":
                    switch (key) {
                        case "name": curseName = value; break;
                        case "threatLevel": curseThreat = value; break;
                    }
                    break;
                case "SORCERER":
                    if (currentSorcerer != null) {
                        if (key.equals("name")) currentSorcerer.setName(value);
                        if (key.equals("rank")) currentSorcerer.setRank(value);
                    }
                    break;
                case "TECHNIQUE":
                    if (currentTechnique != null) {
                        switch (key) {
                            case "name": currentTechnique.setName(value); break;
                            case "type": currentTechnique.setType(value); break;
                            case "owner": currentTechnique.setOwner(value); break;
                            case "damage": currentTechnique.setDamage(Long.parseLong(value)); break;
                        }
                    }
                    break;
                case "ENVIRONMENT":
                    if (env != null) {
                        switch (key) {
                            case "weather": env.setWeather(value); break;
                            case "timeOfDay": env.setTimeOfDay(value); break;
                            case "visibility": env.setVisibility(value); break;
                            case "cursedEnergyDensity": env.setCursedEnergyDensity(Integer.parseInt(value)); break;
                        }
                    }
                    break;
            }
        }

        if (currentSorcerer != null) b.addSorcerer(currentSorcerer.getName(), currentSorcerer.getRank());
        if (currentTechnique != null) b.addTechnique(currentTechnique.getName(), currentTechnique.getType(), currentTechnique.getOwner(), currentTechnique.getDamage());
        if (env != null) b.setEnvironmentConditions(env);
        if (!curseName.isEmpty()) b.setCurse(curseName, curseThreat);

        return b.build();
    }
}
