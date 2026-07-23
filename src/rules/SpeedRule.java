package rules;

import model.CarType;
import model.Observation;
import model.Violation;

public class SpeedRule implements Rule {

    private final int MAX_SPEED_PRIVATE = 80;
    private final int MAX_SPEED_TRUCK = 60;
    private final int MAX_SPEED_BUS = 70;
    private final int FINE_AMOUNT = 300;

    @Override
    public Violation checkViolation(Observation observation) {

        int maxSpeed = getMaxSpeed(observation.getCarType());

        if (observation.getSpeed() > maxSpeed) {

            String message = "speed of " + observation.getSpeed() + " exceeded max allowed " + maxSpeed;

            return new Violation(
                "Speed Rule",
                message,
                FINE_AMOUNT
            );
        }

        return null;
    }

    private int getMaxSpeed(CarType carType) {

        switch (carType) {
            case PRIVATE:
                return MAX_SPEED_PRIVATE;

            case TRUCK:
                return MAX_SPEED_TRUCK;

            case BUS:
                return MAX_SPEED_BUS;

            default:
                return MAX_SPEED_PRIVATE;
        }
    }
}