package com.systemdesign.carRental;

import com.systemdesign.carRental.billing.Bill;
import com.systemdesign.carRental.billing.DailyBillingStrategy;
import com.systemdesign.carRental.enums.ReservationType;
import com.systemdesign.carRental.enums.VehicleType;
import com.systemdesign.carRental.payment.Payment;
import com.systemdesign.carRental.payment.UPIPaymentStrategy;
import com.systemdesign.carRental.product.Vehicle;
import com.systemdesign.carRental.reservation.Reservation;

import java.time.LocalDate;

public class CarRentalClient {

    public static void main(String[] args) throws Exception {

        System.out.println("\n===== LLD: Car Rental System Demo =====");

        VehicleRentalSystem rentalSystem = new VehicleRentalSystem();

        // ---------------------------------------------------------
        // 1. Create Stores in System
        // ---------------------------------------------------------

        // Create a store1
        Location store1Location = new Location(
                45,
                "Downtown",
                "Vice City",
                "Leonida",
                "GTA",
                12345
        );
        Store store1 = new Store(1001, store1Location);
        rentalSystem.addStore(store1);

        // ---------------------------------------------------------
        // 2. Create Users in System
        // ---------------------------------------------------------

        // Create 2 users
        User user1 = new User(801, "AK", "JH2019GDG5567563310");
        User user2 = new User(802, "DJ", "DL2018DHW9090735231");
        rentalSystem.addUser(user1);
        rentalSystem.addUser(user2);


        // ---------------------------------------------------------
        // 3. Add vehicles to store inventory
        // ---------------------------------------------------------
        Vehicle v1 = new Vehicle(1, "VC1234", VehicleType.FOUR_WHEELER);
        v1.setDailyRentalCost(1100);

        Vehicle v2 = new Vehicle(2, "VC5678", VehicleType.FOUR_WHEELER);
        v2.setDailyRentalCost(1400);

        store1.getInventory().addVehicle(v1);
        store1.getInventory().addVehicle(v2);


        // ---------------------------------------------------------
        // 4. User selects store and searches vehicles
        // ---------------------------------------------------------
        Store selectedStore = rentalSystem.getStore(1001);

        LocalDate fromDate = LocalDate.of(2026, 11, 19);
        LocalDate toDate   = LocalDate.of(2026, 11, 28);

        System.out.println("\nAvailable vehicles from " + fromDate + " to " + toDate + ":");

        for (Vehicle v : selectedStore.getVehicles(VehicleType.FOUR_WHEELER, fromDate, toDate)) {
            System.out.printf(" - [id=%d] %s | %s | Rs.%.0f/day%n",
                    v.getVehicleId(),
                    v.getVehicleNumber(),
                    v.getVehicleType(),
                    v.getDailyRentalCost());
        }


        // ---------------------------------------------------------
        // 5. User creates reservation
        // ---------------------------------------------------------
        System.out.println("\nCreating reservation...");

        Reservation reservation =
                selectedStore.createReservation(
                        1,                // vehicle ID
                        user1,
                        fromDate,
                        toDate,
                        ReservationType.DAILY
                );

        System.out.println("Reservation created with ID: " + reservation.getReservationId());


        // ---------------------------------------------------------
        // 6. User starts the trip
        // ---------------------------------------------------------
        System.out.println("\nStarting trip...");
        selectedStore.startTrip(reservation.getReservationId());


        // ---------------------------------------------------------
        // 7. User submits the vehicle
        // ---------------------------------------------------------
        System.out.println("Submitting vehicle...");
        selectedStore.submitVehicle(reservation.getReservationId());


        // ---------------------------------------------------------
        // 8. System generates the bill
        // ---------------------------------------------------------
        System.out.println("\nGenerating bill...");
        Bill bill = selectedStore.generateBill(reservation.getReservationId(),
                new DailyBillingStrategy(selectedStore.getInventory()));

        System.out.println("Bill ID: " + bill.getBillId());
        System.out.println("Bill Amount: " + bill.getTotalBillAmount());


        // ---------------------------------------------------------
        // 8. User makes payment
        // ---------------------------------------------------------
        System.out.println("\nProcessing Payment...");

        Payment payment = selectedStore.makePayment(bill, new UPIPaymentStrategy(), bill.getTotalBillAmount());

        System.out.println("\n===== PAYMENT RECEIPT =====");
        System.out.println("Payment ID: " + payment.getPaymentId());
        System.out.println("Paid Amount: " + payment.getAmountPaid());
        System.out.println("Payment Mode: " + payment.getPaymentMode());
        System.out.println("Payment Date: " + payment.getPaymentDate());
        System.out.println("============================");
    }
}

