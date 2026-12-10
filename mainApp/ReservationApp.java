
package mainApp;
import java.util.InputMismatchException;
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
        int choice;

        do{
            greet();
            System.out.println("Enter choice: ");

            try {
                choice = scan.nextInt();

                switch (choice) {
                    case 1:viewRooms();
                            break;
                    case 2:chooseRoom(scan);
                            break;
                    case 0:System.out.println("Come Again!");
                            break;
                    default:System.out.println("Invalid choice! Please select from the menu.");
                            break;
                }
            } catch(InputMismatchException e){
                    System.out.println("Invalid input! Please enter numbers only");
                    scan.nextLine(); //buffer fix
                    choice = -1; //so program wont exit
                }
        } while(choice != 0);

    }

    //viewRooms Method
    public static void viewRooms() {
        System.out.println("""
            ======================================================================
            Room No.||  Room Type   ||  Capacity   ||    Rate     ||   Status
            ======================================================================
            """);

        for (Room roomClass : rooms) {
            roomClass.displayInfo();
        }
    }

    //chooseRoom Method
    public static void chooseRoom(Scanner scan) {

        Room roomChoice = null;
        scan.nextLine(); //buffer fix

        //Enter Room number
        while(roomChoice == null) {
            System.out.println("Enter Room Number: ");

            try {
                int iRoomNumber = Integer.parseInt(scan.nextLine());
                boolean roomFound = false;
                for (Room roomClass : rooms) {
                    if (iRoomNumber == roomClass.getRoomNumber()) {
                        roomFound = true;
                        if (!roomClass.getStatus().equalsIgnoreCase("Vacant")) {
                            System.out.println("Sorry! This room is already reserved.");
                        }else{
                            roomChoice = roomClass;
                        }
                        break;
                    }
                }

                if (!roomFound) {
                    System.out.println("Room not found! Please try again.");
                }

            }catch(NumberFormatException e) {
                System.out.println("Invalid input! Please enter numbers only");
            }
        }

        //Enter guest name
        String iGuestName = "";

        while (iGuestName.trim().isEmpty()) {
            System.out.println("Enter Guest Name: ");
            iGuestName = scan.nextLine();

            if (iGuestName.trim().isEmpty()) {
                System.out.println("Guest name can't be empty!");
            }
        }

        //Enter number of guest
        int iGuestCapacity = 0;

        while (iGuestCapacity < 1 || iGuestCapacity > roomChoice.getCapacity()) {

            System.out.println("Enter Number of Guests: ");
            String inputGuests = scan.nextLine();

            try {
                iGuestCapacity = Integer.parseInt(inputGuests);
                if (iGuestCapacity < 1) {
                    System.out.println("Number of guests must be atleast 1.");
                } else if (iGuestCapacity > roomChoice.getCapacity()) {
                    System.out.println("Number of guests exceeds room capacity.");
                }

            }catch(NumberFormatException e){
                System.out.println("Invalid input! Please enter numbers only.");
                iGuestCapacity = 0;
            }
        }

        //Enter number of Nights
        int iNights = 0;

        while(iNights < 1){

            System.out.println("Enter Number of Nights: ");
            String inputNights = scan.nextLine();

            try{
                iNights = Integer.parseInt(inputNights);

                if(iNights < 1) {
                    System.out.println("Number of nights must be at least 1.");
                }

            }catch (NumberFormatException e){
                System.out.println("Invalid input! Please enter numbers only");
                iNights = 0;
            }
        }

        //Reserve room
        roomChoice.setGuestName(iGuestName);

        Reservable reservableRoom = roomChoice;
        reservableRoom.reserve();

        double mTotalCost = roomChoice.computeCost((double) iNights);

        String summary = String.format(
            """
            ---------------------------------
            Room is now RESERVED to %s !
            ---------------------------------
            Guest Name : %s
            Room Number: %d
            Room Type: %s
            Number of Nights: %d
            Rate per Night: %.2f
            Extra Fees: %d
            Total Cost: %s
            _________________________________
            """,
            iGuestName, iGuestName, roomChoice.getRoomNumber(), roomChoice.getRoomType(), iNights,roomChoice.getRatePerNight(), roomChoice.getAddFee(),mTotalCost
        );

        System.out.println(summary);
    }

    //greet method
    public static void greet(){
        System.out.println("""
            ===========================================
                    "WELCOME TO ALI BABA HOTEL!"
            =============== OPTION MENU ===============
                        [1] View Rooms
                        [2] Reserve Room
                        [0] Exit
            ===========================================
            """);
    }
}
