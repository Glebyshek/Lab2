package analyzer.display;
import analyzer.model.*;

public class DetailedReportGenerator implements ReportGenerator {
    @Override
    public String getName() { return "Подробный отчёт"; }
    @Override
    public String generate(Mission mission) {
        StringBuilder sb = new StringBuilder();

        sb.append("--- Подробный отчёт о миссии ---\n\n");

        sb.append("  ID:          ").append(mission.getMissionId()).append("\n");
        sb.append("  Дата:        ").append(mission.getDate()).append("\n");
        sb.append("  Локация:     ").append(mission.getLocation()).append("\n");
        sb.append("  Результат:   ").append(mission.getOutcome()).append("\n");
        if (mission.getDamageCost() > 0) {
            sb.append("  Ущерб:       ").append(mission.getDamageCost()).append("\n");
        }

        if (mission.getCurse() != null) {
            sb.append("\n  Проклятие:\n");
            sb.append("    Название:      ").append(mission.getCurse().getName()).append("\n");
            sb.append("    Уровень угрозы: ").append(mission.getCurse().getThreatLevel()).append("\n");
        }

        if (!mission.getSorcerers().isEmpty()) {
            sb.append("\n  Участники:\n");
            int i = 1;
            for (Sorcerer s : mission.getSorcerers()) {
                sb.append("    ").append(i).append(") ").append(s.getName())
                  .append(" — ранг: ").append(s.getRank()).append("\n");
                i++;
            }
        }

        if (!mission.getTechniques().isEmpty()) {
            sb.append("\n  Техники:\n");
            int j = 1;
            for (Technique t : mission.getTechniques()) {
                sb.append("    ").append(j).append(") ").append(t.getName()).append("\n");
                sb.append("       Тип:      ").append(t.getType()).append("\n");
                sb.append("       Владелец: ").append(t.getOwner()).append("\n");
                if (t.getDamage() > 0) {
                    sb.append("       Урон:     ").append(t.getDamage()).append("\n");
                }
                j++;
            }
        }

        if (mission.getEconomicAssessment() != null) {
            EconomicAssessment ea = mission.getEconomicAssessment();
            sb.append("\n  Экономическая оценка:\n");
            if (ea.getTotalDamageCost() > 0) sb.append("    Общий ущерб:        ").append(ea.getTotalDamageCost()).append("\n");
            if (ea.getInfrastructureDamage() > 0) sb.append("    Инфраструктура:     ").append(ea.getInfrastructureDamage()).append("\n");
            if (ea.getCommercialDamage() > 0) sb.append("    Коммерческий:       ").append(ea.getCommercialDamage()).append("\n");
            if (ea.getTransportDamage() > 0) sb.append("    Транспорт:          ").append(ea.getTransportDamage()).append("\n");
            if (ea.getRecoveryEstimateDays() > 0) sb.append("    Восстановление:     ").append(ea.getRecoveryEstimateDays()).append(" дней\n");
            sb.append("    Страховка:          ").append(ea.isInsuranceCovered() ? "да" : "нет").append("\n");
        }

        if (mission.getCivilianImpact() != null) {
            CivilianImpact ci = mission.getCivilianImpact();
            sb.append("\n  Влияние на гражданских:\n");
            sb.append("    Эвакуировано: ").append(ci.getEvacuated()).append("\n");
            sb.append("    Пострадало:   ").append(ci.getInjured()).append("\n");
            sb.append("    Пропало:      ").append(ci.getMissing()).append("\n");
            if (ci.getPublicExposureRisk() != null) {
                sb.append("    Риск раскрытия: ").append(ci.getPublicExposureRisk()).append("\n");
            }
        }

        if (mission.getEnemyActivity() != null) {
            EnemyActivity en = mission.getEnemyActivity();
            sb.append("\n  Активность противника:\n");
            if (en.getBehaviorType() != null) sb.append("    Тип поведения:  ").append(en.getBehaviorType()).append("\n");
            if (en.getTargetPriority() != null) sb.append("    Приоритет цели: ").append(en.getTargetPriority()).append("\n");
            if (en.getMobility() != null) sb.append("    Мобильность:    ").append(en.getMobility()).append("\n");
            if (en.getEscalationRisk() != null) sb.append("    Риск эскалации: ").append(en.getEscalationRisk()).append("\n");
            if (!en.getAttackPatterns().isEmpty()) {
                sb.append("    Паттерны атак:\n");
                for (String p : en.getAttackPatterns()) {
                    sb.append("      - ").append(p).append("\n");
                }
            }
            if (!en.getCountermeasuresUsed().isEmpty()) {
                sb.append("    Контрмеры:\n");
                for (String m : en.getCountermeasuresUsed()) {
                    sb.append("      - ").append(m).append("\n");
                }
            }
        }

        if (mission.getEnvironmentConditions() != null) {
            EnvironmentConditions ec = mission.getEnvironmentConditions();
            sb.append("\n  Условия среды:\n");
            if (ec.getWeather() != null) sb.append("    Погода:     ").append(ec.getWeather()).append("\n");
            if (ec.getTimeOfDay() != null) sb.append("    Время суток: ").append(ec.getTimeOfDay()).append("\n");
            if (ec.getVisibility() != null) sb.append("    Видимость:  ").append(ec.getVisibility()).append("\n");
            if (ec.getCursedEnergyDensity() > 0) sb.append("    Плотность энергии: ").append(ec.getCursedEnergyDensity()).append("\n");
        }

        if (!mission.getOperationTimeline().isEmpty()) {
            sb.append("\n  Хронология:\n");
            for (TimelineEvent ev : mission.getOperationTimeline()) {
                sb.append("    [").append(ev.getTimestamp()).append("] ")
                  .append(ev.getType()).append(" — ")
                  .append(ev.getDescription()).append("\n");
            }
        }

        sb.append("\n--------------------------\n");
        return sb.toString();
    }
}
