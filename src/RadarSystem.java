import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class RadarSystem {
    private List<Rule> rules;
    private Map<String, Double> fines;
    private Map<String, Integer> violationCounts;
    public RadarSystem() {
        rules = new ArrayList<>();
        fines = new HashMap<>();
        violationCounts = new HashMap<>();
    }
    public void addRule(Rule rule) {
        rules.add(rule);
    }
    public void processObservation(Observation observation) {
        List<Violation> violations = new ArrayList<>();
        for (Rule rule : rules) {
            Violation v = rule.checkConditions(observation);
            if (v != null) {violations.add(v);}

            }
        if (violations.isEmpty()) {
            return;
        }
        double total = 0;
        for (Violation v : violations) {
            total = total + v.getFee();
        }
        System.out.println("Traffic fine for car " + observation.getPlate());
        System.out.println("Total amount: " + total + " EGP");
        System.out.println("Violations:");
        for (Violation v : violations) {
            System.out.println(" - " + v.getRuleName() + " : " + v.getFee() + " EGP");
        }
        if (fines.containsKey(observation.getPlate())) {
            fines.put(observation.getPlate(),fines.get(observation.getPlate())+total);
        }
        else
        {fines.put(observation.getPlate(),total);}
        for (Violation v : violations) {
            if (violationCounts.containsKey(v.getRuleName())) {
                violationCounts.put(v.getRuleName(), violationCounts.get(v.getRuleName()) + 1);
            } else {
                violationCounts.put(v.getRuleName(), 1);
            }
        }


    }
    public Map<String, Double> getFines() {
        return fines;
    }
    public Map<String, Integer> getViolationCounts() {
        return violationCounts;
    }


}
