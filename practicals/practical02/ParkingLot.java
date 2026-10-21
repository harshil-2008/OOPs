public class ParkingLot {
    private int twoWheelers;
    private int fourWheelers;
    private final int twoCap;
    private final int fourCap;
    private static long revenue = 0;

    public ParkingLot(int twoCap, int fourCap) {
        this.twoCap = twoCap;
        this.fourCap = fourCap;
        this.twoWheelers = 0;
        this.fourWheelers = 0;
    }

    public void park(String type) {
        if (type.equalsIgnoreCase("two")) {
            if (twoWheelers < twoCap) {
                twoWheelers++;
                revenue += 20;
                System.out.println("Two-wheeler parked successfully. Fee: 20");
            } else {
                System.out.println("Full - Two-wheeler section full!");
            }
        } else if (type.equalsIgnoreCase("four")) {
            if (fourWheelers < fourCap) {
                fourWheelers++;
                revenue += 40;
                System.out.println("Four-wheeler parked successfully. Fee: 40");
            } else {
                System.out.println("Full - Four-wheeler section full!");
            }
        } else {
            System.out.println("Invalid vehicle type.");
        }
    }

    public void leave(String type) {
        if (type.equalsIgnoreCase("two")) {
            if (twoWheelers > 0) {
                twoWheelers--;
                System.out.println("Two-wheeler left parking.");
            }
        } else if (type.equalsIgnoreCase("four")) {
            if (fourWheelers > 0) {
                fourWheelers--;
                System.out.println("Four-wheeler left parking.");
            }
        }
    }

    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(2, 2);

        System.out.println("--- Parking Simulation ---");
        lot.park("two");
        lot.park("two");
        lot.park("two"); // Should be full

        lot.park("four");
        lot.park("four");
        lot.park("four"); // Should be full

        lot.leave("two");
        lot.park("two");

        System.out.println("\nFinal Occupancy -> Two-wheelers: " + lot.twoWheelers + "/" + lot.twoCap +
                           ", Four-wheelers: " + lot.fourWheelers + "/" + lot.fourCap);
        System.out.println("Total Revenue: Rs. " + revenue);
    }
}
