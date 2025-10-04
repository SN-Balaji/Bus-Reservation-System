import java.util.*;
public class Passenger {
    private String username;
    private String password;
    ArrayList<Booking> bookings;
    Passenger(String username,String password){
        this.username=username;
        this.password=password;
        bookings=new ArrayList<>();
    }
    public String getUname(){
        return username;
    }
    public String getPassword(){
        return password;
    }
    public void Book_Ticket(Booking booking){
        bookings.add(booking);
        System.out.print("Ticket booked successfully");
    }
    
    public void View_Passenger_Details(){
        System.out.println("Username: "+ username);
        String pw=password.replaceAll("[A-Za-z0-9]","*");
        System.out.println("Password: "+pw);
        System.out.println();
    }

    public void View_Booking(){
        if(bookings.isEmpty()){
            System.out.print("No bookings found");
        }
        else{
            for(Booking b:bookings){
                b.DisplayBookingDetails();
            }
        }
    }
}

    

