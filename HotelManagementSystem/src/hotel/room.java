package hotel;
public class room {
    int roomNumber;
    boolean isAvailable;
    public room(int roomNumber) {
        this.roomNumber = roomNumber;
        this.isAvailable = true;
    }
    public void displayroom() {
        System.out.println(roomNumber);
    }
}