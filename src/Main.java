import model.CarType;
import radar.QuRadar;

public class Main {

    public static void main(String[] args) {

        QuRadar radar = new QuRadar();

        radar.observe("ABC1234", "2024-05-01", CarType.PRIVATE, 94, true);
        radar.observe("XYZ5678", "2024-05-01", CarType.TRUCK, 50, false);
        radar.observe("CAR9999", "2024-05-01", CarType.BUS, 100, false);
        radar.observe("SAFE111", "2024-05-01", CarType.PRIVATE, 70, true);

        System.out.println("Issued Traffic Fines");
        radar.printAllFines();

        System.out.println("All Fines");
        radar.getAllPossibleFines();

        System.out.println();

        System.out.println("Violation Count");
        radar.printViolationCounts();
    }
}