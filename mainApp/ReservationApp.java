package mainApp;
import java.util.Scanner;

import roomClasses.*;

public class ReservationApp {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter Name: ");
        String inputGuestName = scan.nextLine();
        int choice;
        do{ 
            choice = scan.nextInt();
            switch(choice){
            case 1: viewRooms(inputGuestName);
            break;
            case 2: System.out.println("Unavailable");
            break;
            case 0: System.out.println("Exiting");
            break;
            default: System.out.println("Invalid please try again");
            break;
        }

        }while(choice != 0);
        
        
    }

    //viewRooms Method
    public static void viewRooms(String inputGuestName){
        Room[] rooms = 
        {
            new StandardRoom(100, "Standard", 2, 1000, "Reserved", inputGuestName),
            new StandardRoom(101, "Standard", 2, 1000, "Reserved", inputGuestName),
            new StandardRoom(102, "Standard", 4, 1000, "Reserved", inputGuestName),
            new DeluxeRoom(200, "Deluxe", 2, 1000, "Reserved", inputGuestName),
            new DeluxeRoom(201, "Deluxe", 2, 1000, "Reserved", inputGuestName),
            new DeluxeRoom(202, "Deluxe", 4, 1000, "Reserved", inputGuestName)
        };

        for(Room roomClass : rooms){
            roomClass.displayInfo();
        }

    }
}
