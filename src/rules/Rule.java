package rules;

import model.Observation;
import model.Violation;

public interface Rule {

    Violation checkViolation(Observation observation);

}