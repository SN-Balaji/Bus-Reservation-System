public class Booking {
    String bookingID;
    String bus;
    String passenger_name;
    int seat_no;
    Booking(String bookingID,String bus,String passenger_name,int seat_no){
        this.bookingID=bookingID;
        this.bus=bus;
        this.passenger_name=passenger_name;
        this.seat_no=seat_no;
    }
    public String getBookingID(){
        return bookingID;
    }
    public String getBus(){
        return bus;
    }
    public String getPassegerName(){
        return passenger_name;
    }
    public int getSeatNo(){
        return seat_no;
    }
    void DisplayBookingDetails(){
        System.out.println("Booking ID: "+bookingID);
        System.out.println("Bus name: "+bus);
        System.out.println("Passenger name: "+passenger_name);
        System.out.println("Seat number: "+seat_no);
    }
}
