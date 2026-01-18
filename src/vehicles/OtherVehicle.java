package vehicles;

public class OtherVehicle extends Vehicle {
    private static final double RATE = 15.0;

    public OtherVehicle(String licensePlate) {
        super(licensePlate , "Other");
    }

    @Override
    public double calculateFee(int hoursStayed){
        return hoursStayed * RATE;
    }
}