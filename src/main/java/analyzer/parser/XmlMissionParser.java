package analyzer.parser;
import analyzer.model.*;
import org.w3c.dom.*;
import org.xml.sax.InputSource;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

public class XmlMissionParser implements MissionParser {
    @Override
    public boolean canParse(String fileName, String content) {
        return fileName.toLowerCase().endsWith(".xml") || content.trim().startsWith("<");
    }
    @Override
    public Mission parse(String content) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(new InputSource(new StringReader(content)));
        Element root = doc.getDocumentElement();
        root.normalize();

        MissionBuilder b = new MissionBuilder();
        b.setMissionId(text(root, "missionId"));
        b.setDate(text(root, "date"));
        b.setLocation(text(root, "location"));
        b.setOutcome(text(root, "outcome"));

        String dc = text(root, "damageCost");
        if (!dc.isEmpty()) b.setDamageCost(Long.parseLong(dc));

        NodeList curseNodes = root.getElementsByTagName("curse");
        if (curseNodes.getLength() > 0) {
            Element ce = (Element) curseNodes.item(0);
            b.setCurse(text(ce, "name"), text(ce, "threatLevel"));
        }

        NodeList sorcererNodes = root.getElementsByTagName("sorcerer");
        for (int i = 0; i < sorcererNodes.getLength(); i++) {
            Element se = (Element) sorcererNodes.item(i);
            b.addSorcerer(text(se, "name"), text(se, "rank"));
        }

        NodeList techniqueNodes = root.getElementsByTagName("technique");
        for (int i = 0; i < techniqueNodes.getLength(); i++) {
            Element te = (Element) techniqueNodes.item(i);
            String dmg = text(te, "damage");
            b.addTechnique(text(te, "name"), text(te, "type"), text(te, "owner"),
                dmg.isEmpty() ? 0 : Long.parseLong(dmg));
        }

        NodeList enemyNodes = root.getElementsByTagName("enemyActivity");
        if (enemyNodes.getLength() > 0) {
            Element en = (Element) enemyNodes.item(0);
            EnemyActivity enemy = new EnemyActivity();
            String bt = text(en, "behaviorType"); if (!bt.isEmpty()) enemy.setBehaviorType(bt);
            String tp = text(en, "targetPriority"); if (!tp.isEmpty()) enemy.setTargetPriority(tp);
            String mob = text(en, "mobility"); if (!mob.isEmpty()) enemy.setMobility(mob);
            String er = text(en, "escalationRisk"); if (!er.isEmpty()) enemy.setEscalationRisk(er);

            NodeList patterns = en.getElementsByTagName("pattern");
            List<String> patternList = new ArrayList<>();
            for (int i = 0; i < patterns.getLength(); i++) {
                patternList.add(patterns.item(i).getTextContent().trim());
            }
            enemy.setAttackPatterns(patternList);

            NodeList measures = en.getElementsByTagName("measure");
            List<String> measureList = new ArrayList<>();
            for (int i = 0; i < measures.getLength(); i++) {
                measureList.add(measures.item(i).getTextContent().trim());
            }
            enemy.setCountermeasuresUsed(measureList);

            b.setEnemyActivity(enemy);
        }

        NodeList envNodes = root.getElementsByTagName("environmentConditions");
        if (envNodes.getLength() > 0) {
            Element env = (Element) envNodes.item(0);
            EnvironmentConditions ec = new EnvironmentConditions();
            String w = text(env, "weather"); if (!w.isEmpty()) ec.setWeather(w);
            String t = text(env, "timeOfDay"); if (!t.isEmpty()) ec.setTimeOfDay(t);
            String v = text(env, "visibility"); if (!v.isEmpty()) ec.setVisibility(v);
            String ced = text(env, "cursedEnergyDensity");
            if (!ced.isEmpty()) ec.setCursedEnergyDensity(Integer.parseInt(ced));
            b.setEnvironmentConditions(ec);
        }

        return b.build();
    }

    private String text(Element parent, String tagName) {
        NodeList list = parent.getElementsByTagName(tagName);
        if (list.getLength() > 0) return list.item(0).getTextContent().trim();
        return "";
    }
}
