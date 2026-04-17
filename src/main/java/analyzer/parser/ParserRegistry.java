package analyzer.parser;
import java.util.ArrayList;
import java.util.List;

public class ParserRegistry {
    private final List<MissionParser> parsers = new ArrayList<>();

    public void register(MissionParser parser) {
        parsers.add(parser);
    }

    public MissionParser getParser(String fileName, String content) {
        for (MissionParser parser : parsers) {
            if (parser.canParse(fileName, content)) {
                return parser;
            }
        }
        throw new IllegalArgumentException("Не найден парсер для файла: " + fileName);
    }
}
