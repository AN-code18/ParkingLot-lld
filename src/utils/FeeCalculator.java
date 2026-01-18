package utils;

import vehicles.Vehicle;
public class FeeCalculator {

    public static double calculateFee(int hoursStayed , Vehicle vehicle){
        return vehicle.calculateFee(hoursStayed);
    }
}
