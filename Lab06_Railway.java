import java.util.Scanner;

// Lab 6: Railway Reservation with custom exception, multiple catch blocks and finally.

// Custom (checked) exception
class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    private final boolean[] booked;
    private final int totalSeats;

    public Reservation(int totalSeats) {
        this.totalSeats = totalSeats;
        this.booked = new boolean[totalSeats + 1];   // seats are 1..totalSeats
    }

    public void reserveSeat(int seatNo)
            throws SeatAlreadyBookedException {
        if (seatNo < 1 || seatNo > totalSeats) {
            throw new IllegalArgumentException(
                "Invalid seat number " + seatNo + ". Valid range is 1 to " + totalSeats + ".");
        }
        if (booked[seatNo]) {
            throw new SeatAlreadyBookedException("Seat " + seatNo + " is already booked.");
        }
        booked[seatNo] = true;
        System.out.println("Seat " + seatNo + " reserved successfully.");
    }
}

public class Lab06_Railway {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation(10);

        System.out.println("=== Railway Reservation System (10 seats) ===");
        System.out.println("Enter a seat number to reserve, or 'q' to quit.");

        while (true) {
            System.out.print("\nSeat number: ");
            String input = sc.nextLine().trim();
            if (input.equalsIgnoreCase("q")) break;

            try {
                int seat = Integer.parseInt(input);   // may throw NumberFormatException
                r.reserveSeat(seat);                  // may throw the other two
            } catch (NumberFormatException e) {
                System.out.println("Incorrect input: '" + input + "' is not a valid number.");
            } catch (SeatAlreadyBookedException e) {
                System.out.println("Booking failed: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Booking failed: " + e.getMessage());
            } finally {
                System.out.println("[Transaction completed]");
            }
        }
        System.out.println("\nThank you for using the Railway Reservation System.");
        sc.close();
    }
}
