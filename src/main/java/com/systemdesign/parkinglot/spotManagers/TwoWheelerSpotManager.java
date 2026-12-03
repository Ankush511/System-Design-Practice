package com.systemdesign.parkinglot.spotManagers;

import com.systemdesign.parkinglot.Entity.ParkingSpot;

import java.util.List;

import com.systemdesign.parkinglot.LookupStrategy.ParkingSpotLookupStrategy;

public class TwoWheelerSpotManager extends ParkingSpotManager {

    /*
     1. Maintains a list of Two Wheeler Spots only
     2. Has its own lookup strategy
     3. Has its own lock, to avoid conflicts with other spot managers
     */

    public TwoWheelerSpotManager(List<ParkingSpot> spots, ParkingSpotLookupStrategy strategy) {
        super(spots, strategy);
    }
}
