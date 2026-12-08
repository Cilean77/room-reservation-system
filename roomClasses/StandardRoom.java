package roomClasses;

public class StandardRoom extends Room{
    public StandardRoom(int roomNumber, String roomType, int capacity, double ratePerNight, String status, String guestName, int addFee) {
        super(roomNumber, roomType, capacity, ratePerNight, status, guestName, addFee);
    }
    @Override 
    public double computeCost(double nights) {
        double TotalCost = nights * getRatePerNight();
        return TotalCost;
    }
    
    
}
