package analyzer.display;
import analyzer.model.Mission;
import analyzer.model.Sorcerer;

public class SummaryReportGenerator implements ReportGenerator {
    @Override
    public String getName() { return "Краткий отчёт"; }

    @Override
    public String generate(Mission mission) {
        StringBuilder sb = new StringBuilder();

        sb.append("--- Краткий отчёт ---\n\n");
        sb.append("  ID:        ").append(mission.getMissionId()).append("\n");
        sb.append("  Дата:      ").append(mission.getDate()).append("\n");
        sb.append("  Локация:   ").append(mission.getLocation()).append("\n");
        sb.append("  Результат: ").append(mission.getOutcome()).append("\n");

        if (mission.getCurse() != null) {
            sb.append("  Проклятие: ").append(mission.getCurse().getName())
              .append(" [").append(mission.getCurse().getThreatLevel()).append("]\n");
        }

        sb.append("  Участники: ");
        for (int i = 0; i < mission.getSorcerers().size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(mission.getSorcerers().get(i).getName());
        }
        sb.append("\n");

        if (mission.getDamageCost() > 0) {
            sb.append("  Ущерб:     ").append(mission.getDamageCost()).append("\n");
        }

        sb.append("\n--------------------------\n");
        return sb.toString();
    }
}
