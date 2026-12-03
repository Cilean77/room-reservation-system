package roomClasses;
public abstract class Room {
    int roomNumber;
    String roomType;
    int capacity;
    double ratePerNight;
    String status;
    String guestName;

    public Room(int roomNumber, String roomType, int capacity, double ratePerNight, String status, String guestName) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.capacity = capacity;
        this.ratePerNight = ratePerNight;
        this.status = status;
        this.guestName = guestName;
    
    }

    public abstract void computeCost(int nights);

    public void displayInfo(){
        String displayRoomInfo = String.format("""
            Room Number : %d
            Room Type: %s
            Capacity: %s
            Rate per Night: %f
            Status: %s
            """, roomNumber, roomType, capacity, ratePerNight, status
        );
        System.out.println(displayRoomInfo);
    }
}