package com.systemdesign.designpatterns.behavioral.strategy;

/**
 * Client that creates different vehicles and asks them to drive.
 *
 * Notice the client never calls a drive strategy directly — each vehicle
 * already knows which one it uses. The last example also shows swapping a
 * strategy at runtime.
 */
public class VehicleClient {

    public static void main(String[] args) {
        Vehicle goods = new GoodsVehicle();
        Vehicle sports = new SportsVehicle();
        Vehicle offRoad = new OffRoadVehicle();

        goods.drive();    // Normal drive capability
        sports.drive();   // Sports drive capability
        offRoad.drive();  // Rain / all-terrain drive capability

        // Strategy can be changed at runtime: the goods vehicle hits rain.
        System.out.println("--- weather changed ---");
        goods.setDriveStrategy(new RainDriveStrategy());
        goods.drive();    // Rain / all-terrain drive capability
    }
}
