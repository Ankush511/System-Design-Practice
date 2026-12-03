package com.systemdesign.parkinglot.LookupStrategy;

import java.util.List;

import com.systemdesign.parkinglot.Entity.ParkingSpot;

public class RandomLookupStrategy extends ParkingSpotLookupStrategy {
    
    @Override
    public ParkingSpot selectSpot(List<ParkingSpot> spots){
        for(ParkingSpot spot : spots){
            if(spot.isSpotFree()){
                return spot;
            }
        }
        return null;
    }
}
