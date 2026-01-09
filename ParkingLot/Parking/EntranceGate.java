package ParkingLot.Parking;

import ParkingLot.Ticket;
import ParkingLot.Entity.Vehicle;

public class EntranceGate {

    public Ticket enter(ParkingBuilding building, Vehicle vehicle) {
        return building.allocate(vehicle);
    }

}
