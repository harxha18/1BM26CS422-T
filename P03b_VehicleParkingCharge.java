interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two Wheeler", parkingHours);
    }

    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 20.0;
        }
        return (2 * 20.0) + ((parkingHours - 2) * 10.0);
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle No: " + vehicleNumber + " | Type: " + vehicleType + " | Hours: " + parkingHours);
        System.out.println("Total Parking Charge: Rs. " + calculateCharge());
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    FourWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Four Wheeler", parkingHours);
    }

    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 50.0;
        }
        return (2 * 50.0) + ((parkingHours - 2) * 30.0);
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle No: " + vehicleNumber + " | Type: " + vehicleType + " | Hours: " + parkingHours);
        System.out.println("Total Parking Charge: Rs. " + calculateCharge());
    }
}

public class P03b_VehicleParkingCharge {
    public static void main(String[] args) {
        ParkingCharge pc;

        pc = new TwoWheeler("KA-01-AB-1234", 5);
        pc.displayParkingDetails();

        System.out.println();

        pc = new FourWheeler("KA-05-XY-9876", 4);
        pc.displayParkingDetails();
    }
}
