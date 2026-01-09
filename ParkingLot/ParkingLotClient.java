package ParkingLot;

import ParkingLot.Entity.ParkingSpot;
import ParkingLot.Entity.Vehicle;
import ParkingLot.LookupStrategy.ParkingSpotLookupStrategy;
import ParkingLot.LookupStrategy.RandomLookupStrategy;
import ParkingLot.Parking.EntranceGate;
import ParkingLot.Parking.ExitGate;
import ParkingLot.Parking.ParkingBuilding;
import ParkingLot.Parking.ParkingLevel;
import ParkingLot.Parking.ParkingLot;
import ParkingLot.Payment.CashPayment;
import ParkingLot.Payment.UPIPayment;
import ParkingLot.Pricing.CostComputation;
import ParkingLot.Pricing.FixedPricingStrategy;
import ParkingLot.enums.VehicleType;
import ParkingLot.spotManagers.FourWheelerSpotManager;
import ParkingLot.spotManagers.ParkingSpotManager;
import ParkingLot.spotManagers.TwoWheelerSpotManager;
import ParkingLot.Ticket;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLotClient {
    public static void main(String[] args) {

        ParkingSpotLookupStrategy strategy = new RandomLookupStrategy();

        Map<VehicleType, ParkingSpotManager> levelOneManagers = new HashMap<>();
        levelOneManagers.put(VehicleType.TWO_WHEELER,
                new TwoWheelerSpotManager(List.of(new ParkingSpot("L1-S1"),
                        new ParkingSpot("L1-S2")), strategy));

        levelOneManagers.put(VehicleType.FOUR_WHEELER,
                new FourWheelerSpotManager(List.of(new ParkingSpot("L1-S3")), strategy));

        ParkingLevel level1 = new ParkingLevel(
                1, levelOneManagers
        );

        Map<VehicleType, ParkingSpotManager> levelTwoManagers = new HashMap<>();
        levelTwoManagers.put(VehicleType.TWO_WHEELER,
                new TwoWheelerSpotManager(List.of(new ParkingSpot("L2-S1")), strategy));

        levelTwoManagers.put(VehicleType.FOUR_WHEELER,
                new FourWheelerSpotManager(List.of(new ParkingSpot("L2-S2"),
                        new ParkingSpot("L2-S3")), strategy));


        ParkingLevel level2 = new ParkingLevel(
                2, levelTwoManagers
        );

        ParkingBuilding parkingBuilding =
                new ParkingBuilding(
                        List.of(level1, level2),
                        new CostComputation(new FixedPricingStrategy())
                );

        ParkingLot parkingLot = new ParkingLot(
                parkingBuilding,
                new EntranceGate(),
                new ExitGate(new CostComputation(new FixedPricingStrategy()))
        );


        Vehicle bike = new Vehicle("BIKE-101", VehicleType.TWO_WHEELER);
        Vehicle car = new Vehicle("CAR-201", VehicleType.FOUR_WHEELER);

        Ticket t1 = parkingLot.vehicleArrives(bike);
        Ticket t2 = parkingLot.vehicleArrives(car);

        parkingLot.vehicleExits(t1, new CashPayment());
        parkingLot.vehicleExits(t2, new UPIPayment());


    }
}