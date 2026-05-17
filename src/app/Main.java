package app;

import model.Driver;
import model.FareReceipt;
import model.Ride;

import repository.DriverRepository;
import repository.RideRepository;
import repository.RiderRepository;

import service.DriverService;
import service.RideService;
import service.RiderService;

import strategy.DefaultFareStrategy;
import strategy.NearestDriverStrategy;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        RiderRepository riderRepository =
                new RiderRepository();

        DriverRepository driverRepository =
                new DriverRepository();

        RideRepository rideRepository =
                new RideRepository();

        RiderService riderService =
                new RiderService(riderRepository);

        DriverService driverService =
                new DriverService(driverRepository);

        RideService rideService =
                new RideService(
                        rideRepository,
                        riderService,
                        driverService,
                        new NearestDriverStrategy(),
                        new DefaultFareStrategy()
                );

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== RIDEWISE =====");
            System.out.println("1. Add Rider");
            System.out.println("2. Add Driver");
            System.out.println("3. View Available Drivers");
            System.out.println("4. Request Ride");
            System.out.println("5. Complete Ride");
            System.out.println("6. View Rides");
            System.out.println("7. Exit");

            System.out.print("Choose option: ");

            int choice;

            try {
                choice =
                        Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input");
                continue;
            }

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Rider ID: ");
                        String riderId =
                                scanner.nextLine();

                        System.out.print("Name: ");
                        String riderName =
                                scanner.nextLine();

                        System.out.print("Location: ");
                        String riderLocation =
                                scanner.nextLine();

                        riderService.registerRider(
                                riderId,
                                riderName,
                                riderLocation
                        );

                        System.out.println(
                                "Rider added successfully"
                        );

                        break;

                    case 2:

                        System.out.print("Driver ID: ");
                        String driverId =
                                scanner.nextLine();

                        System.out.print("Name: ");
                        String driverName =
                                scanner.nextLine();

                        System.out.print("Location: ");
                        String driverLocation =
                                scanner.nextLine();

                        driverService.registerDriver(
                                driverId,
                                driverName,
                                driverLocation
                        );

                        System.out.println(
                                "Driver added successfully"
                        );

                        break;

                    case 3:

                        List<Driver> drivers =
                                driverService
                                        .getAvailableDrivers();

                        if (drivers.isEmpty()) {
                            System.out.println(
                                    "No available drivers"
                            );
                        } else {
                            drivers.forEach(System.out::println);
                        }

                        break;

                    case 4:

                        System.out.print("Rider ID: ");
                        String requestRiderId =
                                scanner.nextLine();

                        System.out.print("Distance: ");
                        double distance =
                                Double.parseDouble(
                                        scanner.nextLine()
                                );

                        Ride ride =
                                rideService.requestRide(
                                        requestRiderId,
                                        distance
                                );

                        System.out.println(
                                "Ride booked successfully"
                        );

                        System.out.println(ride);

                        break;

                    case 5:

                        System.out.print("Ride ID: ");

                        String rideId =
                                scanner.nextLine();

                        FareReceipt receipt =
                                rideService.completeRide(
                                        rideId
                                );

                        System.out.println(
                                "Ride completed"
                        );

                        System.out.println(receipt);

                        break;

                    case 6:

                        List<Ride> rides =
                                rideService.getAllRides();

                        if (rides.isEmpty()) {
                            System.out.println("No rides found");
                        } else {
                            rides.forEach(System.out::println);
                        }

                        break;

                    case 7:

                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid option");
                }

            } catch (Exception e) {

                System.out.println(
                        "Error: " + e.getMessage()
                );
            }
        }
    }
}
