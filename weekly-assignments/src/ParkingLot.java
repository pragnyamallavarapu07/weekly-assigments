import java.util.*;

class ParkingSpot {

    String license;
    long entryTime;
    boolean occupied;

    ParkingSpot() {
        occupied = false;
    }
}

class ParkingLot {

    ParkingSpot[] table;
    int size = 500;

    public ParkingLot() {
        table = new ParkingSpot[size];
        for (int i = 0; i < size; i++)
            table[i] = new ParkingSpot();
    }

    private int hash(String license) {
        return Math.abs(license.hashCode()) % size;
    }

    public int parkVehicle(String license) {

        int index = hash(license);
        int probes = 0;

        while (table[index].occupied) {
            index = (index + 1) % size;
            probes++;
        }

        table[index].license = license;
        table[index].entryTime = System.currentTimeMillis();
        table[index].occupied = true;

        System.out.println("Assigned spot " + index + " (" + probes + " probes)");

        return index;
    }

    public void exitVehicle(String license) {

        int index = hash(license);

        while (table[index].occupied) {

            if (license.equals(table[index].license)) {

                long duration = System.currentTimeMillis() - table[index].entryTime;

                table[index].occupied = false;

                System.out.println("Spot freed. Duration " + duration / 1000 + " seconds");
                return;
            }

            index = (index + 1) % size;
        }
    }

    public static void main(String[] args) {

        ParkingLot lot = new ParkingLot();

        lot.parkVehicle("ABC1234");
        lot.parkVehicle("ABC1235");

        lot.exitVehicle("ABC1234");
    }
}