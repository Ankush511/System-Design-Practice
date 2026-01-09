package ParkingLot.LookupStrategy;

import java.util.List;

import ParkingLot.Entity.ParkingSpot;

public abstract class ParkingSpotLookupStrategy {

    public abstract ParkingSpot selectSpot(List<ParkingSpot> spots);
}
