import java.util.Scanner;

public class HotelBookingSystem {
    private String[][] hotel;
    private int floors;
    private int roomsPerFloor;

    public HotelBookingSystem(int floors, int roomsPerFloor) {
        this.floors = floors;
        this.roomsPerFloor = roomsPerFloor;
        hotel = new String[floors][roomsPerFloor];

        for (int i = 0; i < floors; i++) {
            for (int j = 0; j < roomsPerFloor; j++) {
                hotel[i][j] = "Available";
            }
        }
    }

    public void displayRooms() {
        System.out.println("Room Status: \n");
        for (int i = 0; i < floors; i++) {
            System.out.print("Floor " + (i + 1) + ": ");
            for (int j = 0; j < roomsPerFloor; j++) {
                System.out.print("Room " + (j + 1) + " (" + hotel[i][j] + ") | ");
            }
            System.out.println();
        }
    }

    public void bookRoom(int floor, int room) {
        if (hotel[floor][room].equals("Available")) {
            hotel[floor][room] = "Booked";
            System.out.println("Room " + (room + 1) + " on Floor " + (floor + 1) + " has been successfully booked!");
        } else {
            System.out.println("Sorry, Room " + (room + 1) + " on Floor " + (floor + 1) + " is already booked!");
        }
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            displayRooms();

            System.out.print("Do you want to (B)ook a room or (Q)uit? ");
            String action = scanner.nextLine().toLowerCase();

            if (action.equals("q")) {
                System.out.println("Thank you for using the Hotel Booking System. Goodbye!");
                break;
            } else if (action.equals("b")) {
                try {
                    System.out.print("Enter the floor number (1-" + floors + "): ");
                    int floor = Integer.parseInt(scanner.nextLine()) - 1;
                    System.out.print("Enter the room number (1-" + roomsPerFloor + "): ");
                    int room = Integer.parseInt(scanner.nextLine()) - 1;

                    if (floor < 0 || floor >= floors || room < 0 || room >= roomsPerFloor) {
                        System.out.println("Invalid floor or room number. Please try again.");
                        continue;
                    }
                    bookRoom(floor, room);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter valid numbers.");
                }
            } else {
                System.out.println("Invalid option. Please choose (B)ook a room or (Q)uit.");
            }
        }

        scanner.close();
    }

    public static void main(String[] args) {
        HotelBookingSystem hotelSystem = new HotelBookingSystem(3, 5);
        hotelSystem.run();
    }
}