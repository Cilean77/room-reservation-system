package mainApp;
import java.util.Scanner;
import roomClasses.*;

public class ReservationApp {

    public static Room[] rooms =
        {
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
            System.out.println("Enter choice: ");
            choice = scan.nextInt();

            switch(choice){
            case 1: viewRooms();
                    break;
            case 2: chooseRoom(scan);
                    break;
            case 0: System.out.println("Exiting");
                    break;
            default: System.out.println("Invalid please try again");
                    break;
        }
        }while(choice != 0);

    }

    //viewRooms Method
    public static void viewRooms(){
        for(Room roomClass : rooms){
            roomClass.displayInfo();
        }
    }

    //chooseRoom Method
    public static void chooseRoom(Scanner scan){
        
        System.out.println("Enter Room Number: ");              //Enter Room Number          
        int iRoomNumber = scan.nextInt();
        scan.nextLine();

        Room roomChoice = null;

        //stores the room 
        for(Room roomClass : rooms){
            if(iRoomNumber == roomClass.getRoomNumber()){
                roomChoice = roomClass;
            }
        }
        
         //Checks if room exist
        if(roomChoice == null){
            System.out.println("Room not found!");
            return;
        }

        // Check if room is vacant
        if(!roomChoice.getStatus().equalsIgnoreCase("Vacant")){
            System.out.println("Room is already reserved!");
            return;
        }
        
        System.out.println("Enter Guest Name: ");               //Enter Guest Name            
        String iGuestName = scan.nextLine(); 
        
        System.out.println("Enter Number of Guests: ");         //Enter Number of Guests 
        int iGuestCapacity = scan.nextInt();
        scan.nextLine();

        //checks the guest capacity
        if(iGuestCapacity < 1){
            System.out.println("Number of guest must be atleast 1");
            return;
        }else if(iGuestCapacity > roomChoice.getCapacity()){
            System.out.println("Number of guest does not meet room capacity");
            return;
        }
        
        System.out.println("Enter Number of Night: ");          //Enter number of Nights Stay
        int iNights = scan.nextInt();

        //reserve room
        roomChoice.setGuestName(iGuestName);
        Reservable reservableRoom = roomChoice;
        reservableRoom.reserve();

        double mTotalCost = roomChoice.computeCost((double)iNights);
        
        String summary = String.format
        ("""
            Room is now RESERVED to %s
            Guest Name : %s
            Room Number: %d
            Room Type: %s
            Number of Nights: %d
            Rate per Night: %f
            Extra Fees: %d
            Total Cost: %s
            """, iGuestName, iGuestName, iRoomNumber, roomChoice.getRoomType(), iNights, roomChoice.getRatePerNight(), roomChoice.getAddFee(), mTotalCost
        );
        System.out.println(summary);

    }


}



// The summary shows the guest, room, type, nights, rate, extras and total.
