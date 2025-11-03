
    import java.util.*;

    class Room {
        int roomNumber;
        String roomType;
        double pricePerNight;
        boolean isBooked;

        Room(int roomNumber, String roomType, double pricePerNight) {
            this.roomNumber = roomNumber;
            this.roomType = roomType;
            this.pricePerNight = pricePerNight;
            this.isBooked = false;
        }

        void bookRoom() {
            if (!isBooked) {
                isBooked = true;
                System.out.println("Room " + roomNumber + " booked successfully!");
            } else {
                System.out.println("Room " + roomNumber + " is already booked.");
            }
        }

        void checkoutRoom() {
            if (isBooked) {
                isBooked = false;
                System.out.println("Room " + roomNumber + " checked out successfully!");
            } else {
                System.out.println("Room " + roomNumber + " is not currently booked.");
            }
        }

        void displayRoomInfo() {
            System.out.println("Room " + roomNumber + " | Type: " + roomType + " | Price: ₹" + pricePerNight + " | Booked: " + (isBooked ? "Yes" : "No"));
        }
    }

    class Hotel {
        private List<Room> rooms = new ArrayList<>();

        Hotel() {
            // Add some sample rooms
            rooms.add(new Room(101, "Single", 1500));
            rooms.add(new Room(102, "Double", 2500));
            rooms.add(new Room(103, "Suite", 4000));
        }

        void showAvailableRooms() {
            System.out.println("\nAvailable Rooms:");
            for (Room room : rooms) {
                if (!room.isBooked) {
                    room.displayRoomInfo();
                }
            }
        }

        void showAllRooms() {
            System.out.println("\nAll Rooms:");
            for (Room room : rooms) {
                room.displayRoomInfo();
            }
        }

        Room findRoom(int roomNumber) {
            for (Room room : rooms) {
                if (room.roomNumber == roomNumber) {
                    return room;
                }
            }
            return null;
        }
    }

    public class hotelmanagementsystem {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Hotel hotel = new Hotel();
            int choice;

            System.out.println("🏨 Welcome to Hotel Management System!");

            do {
                System.out.println("\n===== MENU =====");
                System.out.println("1. Show Available Rooms");
                System.out.println("2. Show All Rooms");
                System.out.println("3. Book a Room");
                System.out.println("4. Checkout Room");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        hotel.showAvailableRooms();
                        break;

                    case 2:
                        hotel.showAllRooms();
                        break;

                    case 3:
                        System.out.print("Enter room number to book: ");
                        int roomToBook = sc.nextInt();
                        Room room = hotel.findRoom(roomToBook);
                        if (room != null) room.bookRoom();
                        else System.out.println("Invalid Room Number!");
                        break;

                    case 4:
                        System.out.print("Enter room number to checkout: ");
                        int roomToCheckout = sc.nextInt();
                        Room checkoutRoom = hotel.findRoom(roomToCheckout);
                        if (checkoutRoom != null) checkoutRoom.checkoutRoom();
                        else System.out.println("Invalid Room Number!");
                        break;

                    case 5:
                        System.out.println("Thank you for using Hotel Management System!");
                        break;

                    default:
                        System.out.println("Invalid choice! Please try again.");
                }

            } while (choice != 5);

            sc.close();
        }
    }


