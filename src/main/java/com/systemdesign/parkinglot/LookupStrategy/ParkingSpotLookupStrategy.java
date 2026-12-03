package com.systemdesign.parkinglot.LookupStrategy;

import java.util.List;

import com.systemdesign.parkinglot.Entity.ParkingSpot;

public abstract class ParkingSpotLookupStrategy {

    public abstract ParkingSpot selectSpot(List<ParkingSpot> spots);
}
