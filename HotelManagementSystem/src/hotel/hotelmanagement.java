package hotel;

import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class hotelmanagement {

    static List<room> rooms = new ArrayList<>();
    static List<booking> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static DateTimeFormatter format =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public static void main(String[] args) {

        // Create 15 rooms
        for(int i = 101; i <= 115; i++){
            rooms.add(new room(i));
        }

        while(true){

            System.out.println("\n===== HOTEL MANAGEMENT SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. View Bookings");
            System.out.println("4. Checkout Room");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    viewRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    viewBookings();
                    break;

                case 4:
                    checkoutRoom();
                    break;

                case 5:
                    System.out.println("Thank you for using Hotel System");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    // View available rooms
    static void viewRooms(){

        boolean available = false;

        System.out.println("\nAvailable Rooms:");

        for(room r : rooms){
            if(r.isAvailable){
                r.displayroom();
                available = true;
            }
        }

        if(!available){
            System.out.println("No Rooms Available. Wait until checkout.");
        }
    }

    // Book room
    static void bookRoom(){

        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Room Number: ");
        int roomNumber = sc.nextInt();

        System.out.print("Enter Number of Days: ");
        int days = sc.nextInt();
        sc.nextLine();

        room selectedRoom = null;

        for(room r : rooms){
            if(r.roomNumber == roomNumber){
                selectedRoom = r;
                break;
            }
        }

        if(selectedRoom == null){
            System.out.println("Room does not exist.");
            return;
        }

        if(!selectedRoom.isAvailable){
            System.out.println("Room already booked. Choose another room.");
            return;
        }

        try{

            // USER ENTERS CHECK-IN
            System.out.print("Enter Check-in Date & Time (dd-MM-yyyy HH:mm): ");
            String checkinInput = sc.nextLine();

            LocalDateTime checkin = LocalDateTime.parse(checkinInput, format);

            // AUTO CHECKOUT
            LocalDateTime checkout = checkin.plusDays(days);

            customer customer = new customer(id, name, phone);
            booking booking = new booking(customer, selectedRoom, days);

            bookings.add(booking);

            selectedRoom.isAvailable = false;

            System.out.println("\nRoom booked successfully!");
            System.out.println("Check-in Time  : " + checkin.format(format));
            System.out.println("Checkout Time  : " + checkout.format(format));

        }catch(Exception e){
            System.out.println("Invalid date format. Please use dd-MM-yyyy HH:mm");
        }
    }

    // View bookings
    static void viewBookings(){

        if(bookings.isEmpty()){
            System.out.println("No bookings yet.");
            return;
        }

        for(booking b : bookings){
            b.displaybooking();
        }
    }

    // Checkout room
    static void checkoutRoom(){

        System.out.print("Enter Room Number to Checkout: ");
        int roomNumber = sc.nextInt();

        Iterator<booking> it = bookings.iterator();

        while(it.hasNext()){

            booking b = it.next();

            if(b.room.roomNumber == roomNumber){

                b.room.isAvailable = true;
                it.remove();

                System.out.println("Checkout successful. Room available now.");
                return;
            }
        }

        System.out.println("No booking found for this room.");
    }
}