package roomClasses;

public class StandardRoom extends Room{
    public StandardRoom(int roomNumber, String roomType, int capacity, double ratePerNight, String status, String guestName) {
        super(roomNumber, roomType, capacity, ratePerNight, status, guestName);
    }
    @Override 
    public void computeCost(int nights) {
        Double TotalCost = nights * getRatePerNight();
    }
    
    
}
