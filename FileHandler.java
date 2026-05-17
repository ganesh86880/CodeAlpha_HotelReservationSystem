import java.io.FileWriter;
import java.io.IOException;

public class FileHandler {

    public void saveBooking(String bookingDetails) {

        try {

            FileWriter writer =
                    new FileWriter("bookings.txt", true);

            writer.write(bookingDetails + "\n");

            writer.close();

        } catch (IOException e) {

            System.out.println("Error saving booking.");
        }
    }
}