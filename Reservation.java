public class Reservation {

    String customerName;
    int roomNumber;
    int days;
    double totalPrice;

    public Reservation(String customerName,
                       int roomNumber,
                       int days,
                       double totalPrice) {

        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.days = days;
        this.totalPrice = totalPrice;
    }

    public void displayReservation() {

        System.out.println("Customer Name: " + customerName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Days Stayed: " + days);
        System.out.println("Total Price: Rs." + totalPrice);
    }
}