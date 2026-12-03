package com.systemdesign.parkinglot.Parking;

import com.systemdesign.parkinglot.Ticket;
import com.systemdesign.parkinglot.Entity.Vehicle;

public class EntranceGate {

    public Ticket enter(ParkingBuilding building, Vehicle vehicle) {
        return building.allocate(vehicle);
    }

}
