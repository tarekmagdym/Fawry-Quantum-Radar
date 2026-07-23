package rules;

import model.Observation;
import model.Violation;

public class SeatbeltRule implements Rule {

    private final int FINE_AMOUNT = 100;

    @Override
    public Violation checkViolation(Observation observation) {

        if (!observation.isSeatbeltFastened()) {
            return new Violation(
                "Seatbelt Rule",
                "Seatbelt not fastened",
                FINE_AMOUNT
            );
        }

        return null;
    }
}