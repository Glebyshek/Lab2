package analyzer;

import analyzer.display.DetailedReportGenerator;
import analyzer.display.ReportGenerator;
import analyzer.display.SummaryReportGenerator;
import analyzer.model.Mission;
import analyzer.parser.*;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MissionAnalyzerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ParserRegistry registry = new ParserRegistry();
        registry.register(new JsonMissionParser());
        registry.register(new YamlMissionParser());
        registry.register(new XmlMissionParser());
        registry.register(new TxtMissionParser());
        registry.register(new LogMissionParser());

        List<ReportGenerator> reports = new ArrayList<>();
        reports.add(new SummaryReportGenerator());
        reports.add(new DetailedReportGenerator());

        System.out.println("=== Анализатор миссий магов v2 ===");
        System.out.println();

        String filePath;
        if (args.length > 0) {
            filePath = args[0];
        } else {
            System.out.print("Введите путь к файлу миссии: ");
            filePath = scanner.nextLine().trim();
        }

        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("Ошибка: файл не найден — " + filePath);
            return;
        }

        try {
            String content = new String(
                Files.readAllBytes(file.toPath()),
                StandardCharsets.UTF_8
            );

            MissionParser parser = registry.getParser(file.getName(), content);
            System.out.println("Парсер: " + parser.getClass().getSimpleName());

            Mission mission = parser.parse(content);

            System.out.println();
            System.out.println("Типы отчётов:");
            for (int i = 0; i < reports.size(); i++) {
                System.out.println("  " + (i + 1) + ") " + reports.get(i).getName());
            }
            System.out.print("Выберите (1-" + reports.size() + "): ");

            int choice;
            if (args.length > 1) {
                choice = Integer.parseInt(args[1]);
            } else {
                choice = Integer.parseInt(scanner.nextLine().trim());
            }

            if (choice < 1 || choice > reports.size()) {
                System.out.println("Неверный выбор, используется подробный отчёт.");
                choice = 2;
            }

            ReportGenerator generator = reports.get(choice - 1);
            System.out.println();
            System.out.println(generator.generate(mission));

        } catch (Exception e) {
            System.out.println("Ошибка при обработке файла: " + e.getMessage());
        }
    }
}
