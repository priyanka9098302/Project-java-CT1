public class FlightReservationSystem {

    // Passenger Class
    static class Passenger {
        private String name;
        private int id;

        public Passenger(String name, int id) {
            this.name = name;
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public int getId() {
            return id;
        }
    }

    // Flight Class
    static class Flight {
        private final int MAX_SEATS;
        private Passenger[] seats;

        public Flight(int maxSeats) {
            this.MAX_SEATS = maxSeats;
            seats = new Passenger[MAX_SEATS];
            System.out.println("Flight Created with " + MAX_SEATS + " seats.");
        }

        public boolean bookSeat(Passenger p) {

            // Check duplicate booking
            for (int i = 0; i < MAX_SEATS; i++) {
                if (seats[i] != null && seats[i].getId() == p.getId()) {
                    System.out.println("Passenger already booked: " + p.getName());
                    return false;
                }
            }

            // Find empty seat
            for (int i = 0; i < MAX_SEATS; i++) {
                if (seats[i] == null) {
                    seats[i] = p;
                    System.out.println("Passenger " + p.getName() + " booked successfully.");
                    return true;
                }
            }

            // If full
            System.out.println("Flight Full! Booking failed for Passenger: " + p.getName());
            return false;
        }

        public void displaySeats() {
            System.out.println("\nSeat Status:");
            for (int i = 0; i < MAX_SEATS; i++) {
                if (seats[i] != null) {
                    System.out.println("Seat " + (i + 1) + ": " + seats[i].getName());
                } else {
                    System.out.println("Seat " + (i + 1) + ": Empty");
                }
            }
        }
    }

    // Main Method
    public static void main(String[] args) {

        Flight flight = new Flight(5);

        Passenger p1 = new Passenger("Aman", 1);
        Passenger p2 = new Passenger("Rahul", 2);
        Passenger p3 = new Passenger("Priya", 3);
        Passenger p4 = new Passenger("Riya", 4);
        Passenger p5 = new Passenger("John", 5);
        Passenger p6 = new Passenger("Extra", 6);

        flight.bookSeat(p1);
        flight.bookSeat(p2);
        flight.bookSeat(p3);
        flight.bookSeat(p4);
        flight.bookSeat(p5);

        flight.bookSeat(p6); // extra
        flight.bookSeat(p1); // duplicate

        flight.displaySeats();
    }
}