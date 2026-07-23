package service;

import java.util.ArrayList;
import model.Fine;
import model.Observation;
import model.Violation;
import rules.Rule;

public class FineService {

    private ArrayList<Rule> rules;

    public FineService(ArrayList<Rule> rules) {
        this.rules = rules;
    }

    public Fine generateFine(Observation observation) {

        ArrayList<Violation> violations = new ArrayList<>();

        for (Rule rule : rules) {

            Violation violation = rule.checkViolation(observation);

            if (violation != null) {
                violations.add(violation);
            }
        }

        if (violations.isEmpty()) {
            return null;
        }

        return new Fine(observation.getPlateNumber(), violations);
    }

}