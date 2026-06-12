import java.util.Scanner;

class Bus {
    int busId;
    String route;
    int totalSeats;
    int availableSeats;
    double fare;

    static int busCounter = 1;

    //create constructor
    Bus(String route, int totalSeats, int availableSeats, double fare) {
        this.busId = busCounter++;
        this.route = route;
        this.totalSeats = totalSeats;
        this.availableSeats =availableSeats;
        this.fare = fare;
    }


}

class Ticket {
    int ticketId;
    String passengerName;
    Bus bus;
    int bookedSeats;
    double totalAmount;

    static int ticketCounter = 10001;

    Ticket(String passengerName, Bus bus, int bookedSeats) {
        this.ticketId = ticketCounter++;
        this.passengerName = passengerName;
        this.bus = bus;
        this.bookedSeats = bookedSeats;
        this.totalAmount = bookedSeats * bus.fare;

    }

}
public class BusTicketBookingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bus[] buses = new Bus[10];
        Ticket [] tickets = new Ticket[20];
        int busCount = 0;
        int ticketCount = 0;
        int choice;

        do {
            System.out.println("\n==========Bus Ticket Booking System============");
            System.out.println("1. Add Bus: ");
            System.out.println("2. View Available Buses:");
            System.out.println("3. Book Ticket: ");
            System.out.println("4. View Bookings:");
            System.out.println("5. Exit");
            System.out.println("Enter your choice");
            choice = sc.nextInt();
            switch(choice) {
                case 1:
                        if(busCount > 10) {
                            System.out.println("Bus limited is Reached");
                            break;
        
                        }
                        sc.nextLine();
                        System.out.println("bus routes(from-to):");
                        String route = sc.nextLine();

                        System.out.println("Total seats: ");
                        int seats = sc.nextInt();

                        System.out.println("Fare per Seats:");
                        double fare = sc.nextDouble();

                        buses[busCount++] = new Bus(route, seats, seats, fare);
                        System.out.println("Buses added successfully.");
                        break;

                case 2: 
                        System.out.println("\n------Available Buses--------");
                        for(int i = 0; i < busCount; i++) {
                            Bus b =buses[i] ;
                            System.out.println("Bus ID: " + b.busId + " | route: " + b.route + " | seats left: " + b.availableSeats + " | fare:  " + b.fare);

                        }
                        break;
                case 3 :
                        System.out.println("Enter bus ID:");
                        int bid = sc.nextInt();
                    
                        Bus selectedBus = null;
                        for(int i = 0; i < busCount; i++) {
                            if(buses[i].busId == bid) {
                                selectedBus = buses[i];
                                break;
                            }
                        }
                        if(selectedBus == null) {
                            System.out.println("Bus not found!");
                            break;
                        }
                        System.out.println("Enter passemnger name:");
                        sc.nextLine();
                        String pname = sc.nextLine();

                        System.out.print("Seats to book: ");
                        int bookSeats = sc.nextInt();

                        if (bookSeats > selectedBus.availableSeats ) {
                            System.out.println("Not enough seats available:");
                            break;
                        
                        }
                        selectedBus.availableSeats -=bookSeats;
                        tickets[ticketCount++] = new Ticket(pname, selectedBus, bookSeats);
                        System.out.println("Ticket booked successfully!");
             
                        break;

                case 4: 
                        System.out.println("\n------All Bookings--------");
                        for(int i = 0; i < ticketCount; i++) {
                            Ticket t =tickets[i] ;
                            System.out.println("Ticket ID: " + t.ticketId + "  Name: " + t.passengerName + " route: " + t.bus.route + " Booked Seats :  " + t.bookedSeats + " Total Fare " + t.totalAmount);

                        }
                        break;

                case 5:
                        System.out.println("Thank You, Safe journey");  
                        break;
                
                default:
                        System.out.println("Invalid choice!");




            }

        }
        while(choice != 5);
    
    }
}
