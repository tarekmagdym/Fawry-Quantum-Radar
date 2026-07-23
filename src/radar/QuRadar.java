
package radar;

import java.util.ArrayList;
import model.CarType;
import model.Fine;
import model.Observation;
import model.Violation;
import rules.Rule;
import rules.SeatbeltRule;
import rules.SpeedRule;
import service.FineService;

// Checks each car observation and creates a fine if needed.
// New rules can be added without changing this class.

public class QuRadar {

    private FineService fineService;
    private ArrayList<Fine> fines;
    private ArrayList<Violation> allViolations;

    public QuRadar() {
        ArrayList<Rule> rules = new ArrayList<>();

        rules.add(new SeatbeltRule());
        rules.add(new SpeedRule());

        fineService = new FineService(rules);
        fines = new ArrayList<>();
        allViolations = new ArrayList<>();
    }

    public void observe(String plateNumber, String date, CarType carType, int speed, boolean seatbeltFastened) {

        Observation observation = new Observation(
            plateNumber,
            date,
            carType,
            speed,
            seatbeltFastened
        );

        Fine fine = fineService.generateFine(observation);

        if (fine != null) {
            fines.add(fine);

            for (Violation violation : fine.getViolations()) {
                allViolations.add(violation);
            }
        }
    }

    public void printAllFines() {

        for (Fine fine : fines) {

            System.out.println("Traffic for car " + fine.getPlateNumber());
            System.out.println("Total amount: " + fine.getTotalAmount() + " EGP");
            System.out.println("Violations:");

            for (Violation violation : fine.getViolations()) {
                System.out.println("- " + violation.getDescription() + " : " + violation.getFee() + " EGP");
            }

            System.out.println();
        }
    }

    public void getAllPossibleFines() {

        for (Fine fine : fines) {
            System.out.println(fine.getPlateNumber() + " : " + fine.getTotalAmount() + " EGP");
        }
    }

    public void printViolationCounts() {

        ArrayList<String> ruleNames = new ArrayList<>();
        ArrayList<Integer> counts = new ArrayList<>();

        for (Violation violation : allViolations) {

            String ruleName = violation.getRuleName();
            int index = ruleNames.indexOf(ruleName);

            if (index == -1) {
                ruleNames.add(ruleName);
                counts.add(1);
            } else {
                counts.set(index, counts.get(index) + 1);
            }
        }

        for (int i = 0; i < ruleNames.size(); i++) {
            System.out.println(ruleNames.get(i) + " : " + counts.get(i));
        }
    }
}