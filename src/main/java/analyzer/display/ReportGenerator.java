package analyzer.display;
import analyzer.model.Mission;

public interface ReportGenerator {
    String generate(Mission mission);
    String getName();
}
