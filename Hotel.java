import java.util.ArrayList;
import java.util.Scanner;

public class Hotel {

    ArrayList<Room> rooms = new ArrayList<>();

    Payment payment = new Payment();

    FileHandler fileHandler = new FileHandler();

    public Hotel() {

        rooms.add(new Room(101,
                "Standard", 2000, true));

        rooms.add(new Room(102,
                "Deluxe", 3500, true));

        rooms.add(new Room(103,
                "Suite", 5000, true));
    }

    public void showRooms() {

        for (Room room : rooms) {

            room.displayRoom();
        }
    }

    public void bookRoom(Scanner sc) {

    sc.nextLine();

    System.out.print("Enter Your Name: ");
    String name = sc.nextLine();

    System.out.print("Enter Room Number: ");
    int roomNo = sc.nextInt();

    System.out.print("Enter Number of Days: ");
    int days = sc.nextInt();

    for (Room room : rooms) {

        if (room.roomNumber == roomNo
                && room.isAvailable) {

            room.isAvailable = false;

            double total = room.price * days;

            Reservation reservation =
                    new Reservation(
                            name,
                            roomNo,
                            days,
                            total
                    );

            reservation.displayReservation();

            payment.processPayment(total);

            fileHandler.saveBooking(
                    name + ", Room: "
                            + roomNo
                            + ", Days: "
                            + days
                            + ", Amount: "
                            + total
            );

            System.out.println(
                    "Room Booked Successfully!"
            );

            return;
        }
    }

    System.out.println("Room Not Available!");
}
}