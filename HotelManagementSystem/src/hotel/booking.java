package hotel;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class booking {
    customer customer;
    room room;
    int days;
    LocalDateTime checkInTime;
    LocalDateTime checkOutTime;
    public booking(customer customer, room room, int days) {
        this.customer = customer;
        this.room = room;
        this.days = days;
        room.isAvailable = false;
        checkInTime = LocalDateTime.now();
        checkOutTime = checkInTime.plusDays(days);
    }
    public void displaybooking() {
        DateTimeFormatter format =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        System.out.println("Customer Details");
        customer.displaycustomer();
        System.out.println("Room Number: " + room.roomNumber);
        System.out.println("Days Stayed: " + days);
        System.out.println("Check-in Time: " + checkInTime.format(format));
        System.out.println("Check-out Time: " + checkOutTime.format(format));
        System.out.println("--------------------------");
    }
}