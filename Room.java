public class Room {

    int roomNumber;
    String roomType;
    double price;
    boolean isAvailable;

    public Room(int roomNumber, String roomType,
                double price, boolean isAvailable) {

        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    public void displayRoom() {

        System.out.println("Room Number: " + roomNumber);
        System.out.println("Room Type: " + roomType);
        System.out.println("Price: Rs." + price);
        System.out.println("Available: " + isAvailable);
        System.out.println("----------------------");
    }
}