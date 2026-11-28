// Lab 4b: interface ParkingCharge, class VehicleParking, derived TwoWheeler and
// FourWheeler implement the interface. Runtime polymorphism via interface reference.
interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    protected String vehicleNumber;
    protected String vehicleType;
    protected int parkingHours;

    public VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    public TwoWheeler(String number, int hours) {
        super(number, "Two Wheeler", hours);
    }

    @Override
    public double calculateCharge() {
        // Rs. 20/hr for first 2 hours, Rs. 10/hr after that
        if (parkingHours <= 2) return parkingHours * 20;
        return 2 * 20 + (parkingHours - 2) * 10;
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours);
        System.out.println("Total Charge   : Rs. " + calculateCharge());
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    public FourWheeler(String number, int hours) {
        super(number, "Four Wheeler", hours);
    }

    @Override
    public double calculateCharge() {
        // Rs. 50/hr for first 2 hours, Rs. 30/hr after that
        if (parkingHours <= 2) return parkingHours * 50;
        return 2 * 50 + (parkingHours - 2) * 30;
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours);
        System.out.println("Total Charge   : Rs. " + calculateCharge());
    }
}

public class Lab04b_Parking {
    public static void main(String[] args) {
        ParkingCharge[] vehicles = {
            new TwoWheeler("KA01AB1234", 1),
            new TwoWheeler("KA05CD5678", 5),
            new FourWheeler("KA03EF9012", 2),
            new FourWheeler("KA51GH3456", 6)
        };

        System.out.println("===== Parking Details (runtime polymorphism) =====");
        int i = 1;
        for (ParkingCharge v : vehicles) {
            System.out.println("\nVehicle " + (i++) + ":");
            v.displayParkingDetails();   // implementation chosen at run time
        }
    }
}
