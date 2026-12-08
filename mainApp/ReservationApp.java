package mainApp;
import java.util.Scanner;
import roomClasses.*;

public class ReservationApp {

    public static Room[] rooms =
        {
            new StandardRoom(100, "Standard", 2, 1000, "Vacant", null),
            new StandardRoom(101, "Standard", 2, 1000, "Vacant", null),
            new StandardRoom(102, "Standard", 4, 1000, "Vacant", null),
            new DeluxeRoom(200, "Deluxe", 2, 1000, "Vacant", null),
            new DeluxeRoom(201, "Deluxe", 2, 1000, "Vacant", null),
            new DeluxeRoom(202, "Deluxe", 4, 1000, "Vacant", null)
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
        //Enter Room Number
        System.out.println("Enter Room Number: "); 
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
        //Enter Guest Name
        System.out.println("Enter Guest Name: ");  
        String iGuestName = scan.nextLine(); 
        //Enter Number of Guests
        System.out.println("Enter Number of Guests: ");  
        int iGuestCapacity = scan.nextInt();
        scan.nextLine();

        if(iGuestCapacity < 1){
            System.out.println("Number of guest must be atleast 1");
            return;
        }else if(iGuestCapacity > roomChoice.getCapacity()){
            System.out.println("Number of guest does not meet room capacity");
            return;
        }
        //Enter number of Nights Stay
        System.out.println("Enter Number of Night: ");  
        int iNights = scan.nextInt();

        //reserve room
        roomChoice.setGuestName(iGuestName);



    }


}
