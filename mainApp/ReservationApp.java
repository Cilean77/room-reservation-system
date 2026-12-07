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

        System.out.println("Enter choice: ");
        int choice;
        do{ 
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

        System.out.println("Enter Room Number: "); //Enter Room Number
        int iRoomNumber = scan.nextInt();
        scan.nextLine(); //bufferfix

        Room roomChoice = null; //selection

        for(Room roomClass : rooms){
            if(roomClass.getRoomNumber() == iRoomNumber){
                roomChoice = roomClass;
                break;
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

        System.out.println("Enter Guest Name: ");  //Enter Guest Name
        String iGuestName = scan.nextLine(); 
        

        System.out.println("Enter Number of Guests: ");  //Enter Number of Guests
        int iGuestCapacity = scan.nextInt();
        scan.nextLine();

        if(iGuestCapacity < 1){
            System.out.println("Number of guest must be atleast 1");
        }else if(iGuestCapacity > roomChoice.getCapacity()){
            System.out.println("Number of guest does not meet room capacity");
        }

        System.out.println("Enter Number of Night: ");  //Enter number of Nights Stay
        int iNights = scan.nextInt();

        //resrve room
        roomChoice.setGuestName(iGuestName);



    }


}
