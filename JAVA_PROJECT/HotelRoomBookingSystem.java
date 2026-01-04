import java.util.Scanner;

class Room {
    int roomNo;
    String type;
    double price;
    boolean isBooked;
    String customerName;
    int days;

    Room(int roomNo, String type, double price) {
        this.roomNo = roomNo;
        this.type = type;
        this.price = price;
        this.isBooked = false;
        this.customerName = "";
        this.days = 0;
    }

    void bookRoom(String name, int days) {
        if (!isBooked) {
            isBooked = true;
            customerName = name;
            this.days = days;
            double total = price * days;
            System.out.println("\nRoom booked successfully!");
            System.out.println("Customer Name: " + customerName);
            System.out.println("Room No: " + roomNo + " (" + type + ")");
            System.out.println("Total Amount: ₹" + total);
        } else {
            System.out.println("Sorry, Room " + roomNo + " is already booked.");
        }
    }

    void checkout() {
        if (isBooked) {
            System.out.println("\nThank you " + customerName + " for staying with us!");
            System.out.println("Room No " + roomNo + " is now available.");
            isBooked = false;
            customerName = "";
            days = 0;
        } else {
            System.out.println("This room is not booked yet.");
        }
    }

    void showStatus() {
        System.out.println("Room " + roomNo + " (" + type + ") - ₹" + price + " per day - " +
                (isBooked ? "Booked by " + customerName : "Available"));
    }
}

public class HotelRoomBookingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Room[] rooms = {
            new Room(101, "AC", 1500),
            new Room(102, "AC", 1500),
            new Room(103, "AC", 1500),
            new Room(104, "Non-AC", 1200),
            new Room(105, "Non-AC", 1200),
            new Room(106, "Non-AC", 1200)
        };

        int choice;
        System.out.println("====================================");
        System.out.println("       WELCOME TO HOTEL VENUS       ");
        System.out.println("====================================");

        do {
            System.out.println("\n1. Book a Room");
            System.out.println("2. View Room Status");
            System.out.println("3. Search Booking by Name");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter Room Number to Book: ");
                    int rno = sc.nextInt();
                    sc.nextLine();
                    boolean found = false;
                    for (Room r : rooms) {
                        if (r.roomNo == rno) {
                            found = true;
                            System.out.print("Enter Customer Name: ");
                            String name = sc.nextLine();
                            System.out.print("Enter Number of Days: ");
                            int days = sc.nextInt();
                            r.bookRoom(name, days);
                            break;
                        }
                    }
                    if (!found)
                        System.out.println("Invalid Room Number!");
                    break;

                case 2:
                    System.out.println("\n----- ROOM STATUS -----");
                    for (Room r : rooms)
                        r.showStatus();
                    break;

                case 3:
                    System.out.print("Enter Customer Name to Search: ");
                    String searchName = sc.nextLine();
                    boolean foundBooking = false;
                    for (Room r : rooms) {
                        if (r.isBooked && r.customerName.equalsIgnoreCase(searchName)) {
                            System.out.println("Booking Found! Room No: " + r.roomNo + " (" + r.type + ")");
                            foundBooking = true;
                        }
                    }
                    if (!foundBooking)
                        System.out.println("No booking found for " + searchName);
                    break;

                case 4:
                    System.out.print("Enter Room Number to Checkout: ");
                    int checkoutNo = sc.nextInt();
                    boolean roomFound = false;
                    for (Room r : rooms) {
                        if (r.roomNo == checkoutNo) {
                            r.checkout();
                            roomFound = true;
                        }
                    }
                    if (!roomFound)
                        System.out.println("Invalid Room Number!");
                    break;

                case 5:
                    System.out.println("\nThank You for Visiting Hotel Venus!");
                    System.out.println("Have a Pleasant Stay!");
                    break;

                default:
                    System.out.println("Invalid Choice! Please try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
