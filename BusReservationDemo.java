/*
 * Program 10: Bus Reservation System (multithreading and synchronization).
 *
 * Two customers (threads) try to book the same seat.
 *  - Scenario 1: no synchronization -> race condition, the seat is double-booked.
 *  - Scenario 2: synchronized method  -> only one customer gets the seat.
 */

// Shared resource WITHOUT synchronization (check-then-act is not atomic).
class BusReservation {
    boolean seatBooked = false;
    int bookingsMade = 0;

    void bookSeat(String customerName) {
        if (!seatBooked) {
            System.out.println(customerName + " found the seat available.");

            try {
                Thread.sleep(100);   // delay makes the race condition visible
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seatBooked = true;
            bookingsMade++;
            System.out.println(customerName + " successfully booked the seat.");
        } else {
            System.out.println(customerName + " failed to book. Seat already booked.");
        }
    }
}

// Same logic, but only one thread at a time may enter bookSeat().
class SynchronizedBusReservation extends BusReservation {
    @Override
    synchronized void bookSeat(String customerName) {
        super.bookSeat(customerName);
    }
}

class Customer extends Thread {
    BusReservation bus;

    Customer(BusReservation bus, String name) {
        super(name);
        this.bus = bus;
    }

    @Override
    public void run() {
        bus.bookSeat(Thread.currentThread().getName());
    }
}

public class BusReservationDemo {
    static void runScenario(String title, BusReservation bus) throws InterruptedException {
        System.out.println("=== " + title + " ===");

        Customer c1 = new Customer(bus, "Customer 1");
        Customer c2 = new Customer(bus, "Customer 2");

        c1.start();
        c2.start();

        c1.join();   // wait for both threads before printing the summary
        c2.join();

        System.out.println("Bookings made for the single seat: " + bus.bookingsMade
                + (bus.bookingsMade > 1 ? "  <-- RACE CONDITION (double booking)"
                                        : "  <-- correct"));
        System.out.println();
    }

    public static void main(String[] args) throws InterruptedException {
        runScenario("Without synchronization", new BusReservation());
        runScenario("With synchronization", new SynchronizedBusReservation());
    }
}
