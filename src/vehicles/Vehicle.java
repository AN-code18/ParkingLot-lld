package vehicles;

public abstract class Vehicle {
    public String licensePlate;
    public String vehicleType;

    //constructor to initialize vehicle
    public Vehicle (String licensePlate , String vehicleType){
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
    }

    public String getVehicleType(){
        return vehicleType;
    }
    public String getLicensePlate(){
        return licensePlate;
    }

    public abstract double calculateFee(int hoursStayed);
}