import java.util.*;

public class main {
    static List<Taxidetails> taxiList = new ArrayList<>();
    static List<Taxi> bookingList = new ArrayList<>();
    static int bookingId = 1;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        taxiList.add(new Taxidetails(1, true, 'A'));
        taxiList.add(new Taxidetails(2, true, 'A'));
        taxiList.add(new Taxidetails(3, true, 'A'));
        System.out.println("pickup: ");
        char pickup = sc.next().charAt(0);
        System.out.println("drop: ");
        char drop = sc.next().charAt(0);
        System.out.println("pickuptime: ");
        int time = sc.nextInt();
        int taxiNumber = findAvailableTaxi(pickup);
        System.out.print(taxiNumber);
        if (taxiNumber != -1) {
            Taxi booking = new Taxi(taxiNumber,bookingId, pickup, drop, time);
            bookingList.add(booking);
            System.out.println("Taxi Allocated: "+taxiNumber);
            bookingId++;
        } else {
            System.out.println("No Taxi Available");
        }
        displayBookings();
    }
    static int findAvailableTaxi(char pickup) {
        for (Taxidetails t:taxiList) {
            if (t.getCurrentposition()==pickup
        ) {
                return t.getTaxino();
            }
        }
        return -1;
    }
    static void displayBookings() {
        System.out.println("Booking Detail");
        for (Taxi t : bookingList) {
            System.out.println("Bookingid: "+t.getBookingid());
            System.out.println("Taxi No: "+t.getTaxino());
            System.out.println("From: "+t.getPickup());
            System.out.println("To: "+t.getDrop());
            System.out.println("Amount: "+t.getAmount());
        }
    }
}



Taxidetails:
class Taxidetails {

    private int taxino;
    private boolean available;
    private char currentposition;
    public Taxidetails(int taxino, boolean available, char currentposition) {
        this.taxino = taxino;
        this.available = available;
        this.currentposition = currentposition;
    }
    public int getTaxino() {
        return taxino;
    }
    public boolean isAvailable() {
        return available;
    }
    public char getCurrentposition() {
        return currentposition;
    }
}
Taxi:
class Taxi {
    private int taxino;
    private int bookingid;
    private char pickup;
    private char drop;
    private int amount;
    public Taxi(int taxino, int bookingid, char pickup, char drop, int time) {
        this.taxino=taxino;
        this.bookingid=bookingid;
        this.pickup=pickup;
        this.drop=drop;
        this.amount=calculateAmount(pickup, drop);
    }
    private int calculateAmount(char pickup, char drop) {
        int distance=Math.abs(drop - pickup);
        return 100+(distance * 10);
    }

    public int getTaxino() {
        return taxino;
    }

    public int getBookingid() {
        return bookingid;
    }

    public char getPickup() {
        return pickup;
    }

    public char getDrop() {
        return drop;
    }

    public int getAmount() {
        return amount;
    }
}
Booking:
public class Booking {
 private int customerId;
 private char pickup;
 private char drop;
 private int pickuptime;
 private String status;
 public int getCustomerId() {
    return customerId;
 }
 public Booking(int customerId, char pickup, char drop, int pickuptime) {
    this.customerId = customerId;
    this.pickup = pickup;
    this.drop = drop;
    this.pickuptime = pickuptime;
 }
 public void setCustomerId(int customerId) {
    this.customerId = customerId;
 }
 public char getPickup() {
    return pickup;
 }
 public void setPickup(char pickup) {
    this.pickup = pickup;
 }
 public char getDrop() {
    return drop;
 }
 public void setDrop(char drop) {
    this.drop = drop;
 }
 public int getPickuptime() {
    return pickuptime;
 }
 public void setPickuptime(int pickuptime) {
    this.pickuptime = pickuptime;
 }
 public String getStatus() {
    return status;
 }
 public void setStatus(String status) {
    this.status = status;
 }
 

}
