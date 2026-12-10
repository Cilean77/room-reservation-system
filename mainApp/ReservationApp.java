
package mainApp;

import java.util.Scanner;
import roomClasses.*;

public class ReservationApp {

    public static Room[] rooms = {
        new StandardRoom(100, "Standard", 2, 1000, "Vacant", null, 0),
        new StandardRoom(101, "Standard", 2, 1000, "Vacant", null, 0),
        new StandardRoom(102, "Standard", 4, 1000, "Vacant", null, 0),
        new DeluxeRoom(200, "Deluxe", 2, 2000, "Vacant", null, 100),
        new DeluxeRoom(201, "Deluxe", 2, 2000, "Vacant", null, 100),
        new DeluxeRoom(202, "Deluxe", 4, 2000, "Vacant", null, 100)
    };

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("WELCOME TO OUR HOTEL!");
        System.out.println("================================");

        int choice;

        do {
            System.out.println("\n=============== OPTION MENU ===============");
            System.out.println("[1] View Rooms");
            System.out.println("[2] Reserve Room");
            System.out.println("[0] Exit");
            System.out.println("Enter choice: ");
            choice = scan.nextInt();

            switch (choice) {
                case 1:
                    viewRooms();
                    break;
                case 2:
                    chooseRoom(scan);
                    break;
                case 0:
                    System.out.println("Exiting");
                    break;
                default:
                    System.out.println("Invalid please try again");
                    break;
            }

        } while (choice != 0);

        scan.close();
    }

    // viewRooms Method
    public static void viewRooms() {
        for (Room roomClass : rooms) {
            roomClass.displayInfo();
        }
    }

    // chooseRoom Method
    public static void chooseRoom(Scanner scan) {

        Room roomChoice = null;
        scan.nextLine();

        // ROOM NUMBER INPUT
        while (roomChoice == null) {

            System.out.println("Enter Room Number: ");

            try {
                int iRoomNumber = Integer.parseInt(scan.nextLine());

                boolean roomFound = false;

                for (Room roomClass : rooms) {

                    if (iRoomNumber == roomClass.getRoomNumber()) {
                        roomFound = true;

                        if (!roomClass.getStatus().equalsIgnoreCase("Vacant")) {
                            System.out.println("Sorry! This room is already reserved.");
                        } else {
                            roomChoice = roomClass;
                        }

                        break;
                    }
                }

                if (!roomFound) {
                    System.out.println("Room not found! Please try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter numbers only.");
            }
        }

        // GUEST NAME INPUT
        String iGuestName = "";

        while (iGuestName.trim().isEmpty()) {
            System.out.println("Enter Guest Name: ");
            iGuestName = scan.nextLine();

            if (iGuestName.trim().isEmpty()) {
                System.out.println("Guest name cannot be empty!");
            }
        }

        // NUMBER OF GUESTS INPUT
        int iGuestCapacity = 0;

        while (iGuestCapacity < 1 || iGuestCapacity > roomChoice.getCapacity()) {

            System.out.println("Enter Number of Guests: ");
            String inputGuests = scan.nextLine();

            try {
                iGuestCapacity = Integer.parseInt(inputGuests);

                if (iGuestCapacity < 1) {
                    System.out.println("Number of guests must be at least 1.");
                } else if (iGuestCapacity > roomChoice.getCapacity()) {
                    System.out.println("Number of guests exceeds room capacity.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter numbers only.");
                iGuestCapacity = 0;
            }
        }

        // NUMBER OF NIGHTS INPUT
        int iNights = 0;

        while (iNights < 1) {

            System.out.println("Enter Number of Nights: ");
            String inputNights = scan.nextLine();

            try {
                iNights = Integer.parseInt(inputNights);

                if (iNights < 1) {
                    System.out.println("Number of nights must be at least 1.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter numbers only.");
                iNights = 0;
            }
        }

        // RESERVE ROOM
        roomChoice.setGuestName(iGuestName);

        Reservable reservableRoom = roomChoice;
        reservableRoom.reserve();

        double mTotalCost = roomChoice.computeCost((double) iNights);

        String summary = String.format(
            """
            Room is now RESERVED to %s
            Guest Name : %s
            Room Number: %d
            Room Type: %s
            Number of Nights: %d
            Rate per Night: %f
            Extra Fees: %d
            Total Cost: %s
            """,
            iGuestName, iGuestName, roomChoice.getRoomNumber(),
            roomChoice.getRoomType(), iNights,
            roomChoice.getRatePerNight(), roomChoice.getAddFee(),
            mTotalCost
        );

        System.out.println(summary);
    }
}
