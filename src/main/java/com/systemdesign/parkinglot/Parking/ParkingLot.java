package com.systemdesign.parkinglot.Parking;

import com.systemdesign.parkinglot.Ticket;
import com.systemdesign.parkinglot.Entity.Vehicle;
import com.systemdesign.parkinglot.Payment.Payment;

public class ParkingLot {
    
    private final ParkingBuilding building;
    private final EntranceGate entranceGate;
    private final ExitGate exitGate;

    public ParkingLot(ParkingBuilding building, EntranceGate entranceGate, ExitGate exitGate) {
        this.building = building;
        this.entranceGate = entranceGate;
        this.exitGate = exitGate;
    }

    public Ticket vehicleArrives(Vehicle vehicle) {
        return entranceGate.enter(building, vehicle);
    }

    public void vehicleExits(Ticket ticket, Payment payment) {
        exitGate.completeExit(building, ticket, payment);
    }
}
