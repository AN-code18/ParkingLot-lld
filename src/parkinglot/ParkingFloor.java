package parkinglot;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {
    private List<ParkingSpot>spots;
    private int floorNumber;

    // Constructor to initialize the parking floor with a specific number of spots for cars and bikes
    public ParkingFloor(int floorNumber,int numOfCarSpots,int numOfBikesSpots){
        this.floorNumber = floorNumber;
        this.spots = new ArrayList<>();

        //Add spots of cars
        for (int i = 0; i < numOfCarSpots; i++){
         this.spots.add(new CarParkingSpot(i+1));
        }

        //Add spots of bike
        for (int i = numOfCarSpots; i < numOfCarSpots + numOfBikesSpots; i++){
            this.spots.add(new BikeParkingSpot(i+1));
        }
    }

    // Method to find an available spot based on the vehicle type
    public ParkingSpot findAvailableSpot(String vehicleType){
        for(ParkingSpot spot : spots){
            if(!spot.isOccupied() && spot.getSpotType().equalsIgnoreCase(vehicleType)){
                return spot;
            }
        }
        return null;
    }

    public List<ParkingSpot> getParkingSpots(){
        return spots;
    }
}
