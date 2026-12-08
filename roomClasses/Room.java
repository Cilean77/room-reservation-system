package roomClasses;
public abstract class Room implements Reservable{
    private int roomNumber;
    private String roomType;
    private int capacity;
    private double ratePerNight;
    private String status;
    private String guestName;
    private int addFee;

    public Room(int roomNumber, String roomType, int capacity, double ratePerNight, String status, String guestName, int addFee) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.capacity = capacity;
        this.ratePerNight = ratePerNight;
        this.status = status;
        this.guestName = guestName;
        this.addFee = addFee;
    }

    public abstract double computeCost(double nights);

    //Methods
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

    @Override public void reserve(){
        status = "Reserved";
    }

    @Override public void checkout(){
        status = "Vacant";
    }

    //Setters & Getters
    public void setRoomNumber(int roomNumber){
        this.roomNumber = roomNumber;
    }
    public void getRoomType(String roomType){
        this.roomType = roomType;
    }
    public void setCapacity(int capacity){
        this.capacity = capacity;
    }
    public void setratePerNightr(double ratePerNight){
        this.ratePerNight = ratePerNight;
    }
    public void setStatus(String status){
        this.status = status;
    }
    public void setGuestName(String guestName){
        this.guestName = guestName;
    }

    //------------------------------//
    public int getRoomNumber(){
        return roomNumber;
    }
    public String getRoomType(){
        return roomType;
    }
    public int getCapacity(){
        return capacity;
    }
    public double getRatePerNight(){
        return ratePerNight;
    }
    public String getStatus(){
        return status;
    }
    public String getGuestName(){
        return guestName;
    }
    public int getAddFee(){
        return addFee;
    }
    
}