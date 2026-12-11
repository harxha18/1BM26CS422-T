class BusReservation {
    private int availableSeats = 1;

    public void bookUnsync(String customerName) {
        if (availableSeats > 0) {
            System.out.println(customerName + " checked availability: Seat available.");
            try { Thread.sleep(100); } catch (InterruptedException e) {}
            availableSeats--;
            System.out.println(customerName + " booked the seat! Remaining: " + availableSeats);
        } else {
            System.out.println(customerName + " failed to book: No seats left.");
        }
    }

    public synchronized void bookSync(String customerName) {
        if (availableSeats > 0) {
            System.out.println(customerName + " checked availability: Seat available.");
            try { Thread.sleep(100); } catch (InterruptedException e) {}
            availableSeats--;
            System.out.println(customerName + " booked the seat! Remaining: " + availableSeats);
        } else {
            System.out.println(customerName + " failed to book: No seats left.");
        }
    }
}

public class P09_BusReservationThreads {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("--- Without Synchronization (Race Condition) ---");
        BusReservation unsyncBus = new BusReservation();
        Thread t1 = new Thread(() -> unsyncBus.bookUnsync("Customer-1"));
        Thread t2 = new Thread(() -> unsyncBus.bookUnsync("Customer-2"));
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("\n--- With Synchronization (Thread-Safe) ---");
        BusReservation syncBus = new BusReservation();
        Thread t3 = new Thread(() -> syncBus.bookSync("Customer-1"));
        Thread t4 = new Thread(() -> syncBus.bookSync("Customer-2"));
        t3.start();
        t4.start();
        t3.join();
        t4.join();
    }
}
