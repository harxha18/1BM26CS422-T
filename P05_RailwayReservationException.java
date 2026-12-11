import java.util.InputMismatchException;
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    private boolean[] seats = new boolean[6]; // Seats 1 to 5

    public void reserveSeat(int seatNo) throws SeatAlreadyBookedException {
        if (seatNo < 1 || seatNo > 5) {
            throw new IllegalArgumentException("Invalid seat number! Choose between 1 and 5.");
        }
        if (seats[seatNo]) {
            throw new SeatAlreadyBookedException("Seat " + seatNo + " is already booked!");
        }
        seats[seatNo] = true;
        System.out.println("Seat " + seatNo + " reserved successfully.");
    }
}

public class P05_RailwayReservationException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation res = new Reservation();

        for (int i = 1; i <= 3; i++) {
            try {
                System.out.print("\nEnter seat number to book (1-5): ");
                int seat = sc.nextInt();
                res.reserveSeat(seat);
            } catch (SeatAlreadyBookedException e) {
                System.out.println("Custom Exception: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Input Error: Please enter a valid integer.");
                sc.next();
            } finally {
                System.out.println("Transaction attempt " + i + " completed.");
            }
        }
        sc.close();
    }
}
