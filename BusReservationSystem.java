import java.util.*;
public class BusReservationSystem {
    public static void main(String args[]){
        Scanner obj=new Scanner(System.in);

        Passenger passenger=new Passenger(null,null);
        Booking book=new Booking(null,null,null,null,null,null,null);
        Bus bus=new Bus(null,null,0,null,null);
        Admin ad=new Admin();

        ArrayList<Passenger> p=new ArrayList<>();
        ArrayList<Booking> booking=new ArrayList<>();
        ArrayList<Bus> buses=new ArrayList<>();

        buses.add(new Bus("aaa","bbb",0,"ccc","ddd"));
        p.add(new Passenger("aaa","123"));
        //booking.add(new Booking("aaa","bbb","ccc","ddd",0,"eee","fff"));
        //booking.add(new Booking("bbb","aaa","ccc","eee",0,"ddd","fff"));

        boolean adus=true;
        while(adus){
            System.out.println("1.Admin");
            System.out.println("2.User");
            System.out.println("3.Exit");
            int ch=obj.nextInt();
            obj.nextLine();

            switch(ch){
                case 1:
                    System.out.print("Admin Name: ");
                    String adName=obj.nextLine();
                    System.out.print("Admin Password: ");
                    String adPass=obj.nextLine();
                    
                    if(ad.getAdminName().equals(adName) && ad.getadminPass().equals(adPass)){
                        System.out.println("ADMIN LOGIN SUCCESSFUL\n");
                        
                        boolean opt=true;
                        while(opt){
                            System.out.println("1.View Passenger Details");
                            System.out.println("2.View All Bus Details");
                            System.out.println("3.View Specified Bus Details");
                            System.out.println("4.View All Bookings");
                            System.out.println("5.View Specified Bus Bookings");
                            System.out.println("6.Add Bus");
                            System.out.println("7.Back");
                            int cho=obj.nextInt();
                            obj.nextLine();
                            switch(cho){
                                case 1:
                                    passenger.View_Passenger_Details(p);
                                    break;

                                case 2:
                                    bus.ViewBuses(buses);
                                    break;
                                
                                case 3:
                                    System.out.print("Source: ");
                                    String sr=obj.nextLine();
                                    System.out.print("Destination: ");
                                    String de=obj.nextLine();

                                    bus.ViewSpecifiedBuses(buses,sr,de);
                                    break;

                                case 4:
                                    book.DisplayBookingDetails(booking);
                                    break;

                                case 5:
                                    System.out.print("Bus Name: ");
                                    String busN=obj.nextLine();
                                    System.out.print("Bus Type: ");
                                    String busT=obj.nextLine();
                                    System.out.print("Source: ");
                                    String so=obj.nextLine();
                                    System.out.print("Destiation: ");
                                    String d=obj.nextLine();

                                    book.DisplaySpecificBookings(booking,busN,busT,so,d);
                                    break;

                                case 6:
                                    System.out.print("Bus Name: ");
                                    String bN=obj.nextLine();
                                    System.out.print("Bus Type: ");
                                    String bT=obj.nextLine();
                                    System.out.print("Seat Count: ");
                                    int sC=obj.nextInt();
                                    obj.nextLine();
                                    System.out.print("Source: ");
                                    String sR=obj.nextLine();
                                    System.out.print("Destination: ");
                                    String dT=obj.nextLine();

                                    buses.add(new Bus(bN,bT,sC,sR,dT));
                                    break;

                                case 7:
                                    opt=false;
                                    break;
                            }
                        }
                    }
                case 2:
                    boolean us=true;
                    while(us){
                        System.out.println("1.Register");
                        System.out.println("2.Login");
                        System.out.println("3.Back");

                        int choi=obj.nextInt();
                        obj.nextLine();

                        switch(choi){
                            case 1:
                                System.out.print("Create Username: ");
                                String uname=obj.nextLine();
                                System.out.print("Create Password: ");
                                String pass=obj.nextLine();

                                boolean flag=false;
                                for(Passenger pa:p){
                                    if(!pa.getUname().equals(uname) && !pa.getPassword().equals(pass)){
                                        p.add(new Passenger(uname,pass));
                                        flag=true;
                                        break;
                                    }
                                }
                                if(!flag) System.out.println("USER ALREADY EXISTS");
                                break;

                            case 2:
                                System.out.print("Username: ");
                                String uN=obj.nextLine();
                                System.out.print("PassWord: ");
                                String pW=obj.nextLine();

                                for(Passenger pa:p){
                                    if(pa.getUname().equals(uN) && pa.getPassword().equals(pW)){
                                        System.out.println("LOGIN SUCCESSFUL\n");

                                        boolean login=true;
                                        while(login){
                                            System.out.println("1.Book Tickets");
                                            System.out.println("2.View Bus");
                                            System.out.println("3.Cancel Booking");
                                            System.out.println("4.Back");

                                            int choic=obj.nextInt();
                                            obj.nextLine();

                                            switch(choic){
                                                case 1:
                                                    System.out.print("Passenger Name: ");
                                                    String pN=obj.nextLine();
                                                    System.out.print("Gender: ");
                                                    String g=obj.nextLine();
                                                    System.out.print("Bus Name: ");
                                                    String bn=obj.nextLine();
                                                    System.out.print("Bus Type: ");
                                                    String bT=obj.nextLine();
                                                    System.out.print("Seat: ");
                                                    String sN=obj.nextLine();
                                                    System.out.print("Source: ");
                                                    String sour=obj.nextLine();
                                                    System.out.print("Destination: ");
                                                    String dest=obj.nextLine();

                                                    boolean canBook=true;
                                                    for(Bus j:buses){
                                                        if(j.getBus_Name().equals(bn) && j.getSource().equals(sour) && j.getDestination().equals(dest)){
                                                            if(booking.isEmpty()){
                                                                booking.add(new Booking(bn,bT,pN,g,sN,sour,dest));
                                                                j.avail_seat--;
                                                                System.out.println("BOOKING SUCCESSFUL");
                                                                break;
                                                            }
                                                            else{
                                                                for(Booking bo:booking){
                                                                    if(bo.getSeatNo().equals(sN)){
                                                                        canBook=false;
                                                                        break;
                                                                    }
                                                                }
                                                            
                                                            if(canBook){
                                                                booking.add(new Booking(bn,bT,pN,g,sN,sour,dest));
                                                                j.avail_seat--;
                                                                System.out.println();
                                                                System.out.print("BOOKING SUCCESSFUL");
                                                            }
                                                            else{
                                                                System.out.println("SEAT ALREADY BOOKED");
                                                            }
                                                            break;
                                                            }
                                                        }
                                                        else{
                                                            System.out.println("INVALID BUS INFORMATION");
                                                        }
                                                        
                                                    }
                                                    break;
                                                
                                                case 2:
                                                    System.out.print("Source: ");
                                                    String srce=obj.nextLine();
                                                    System.out.print("Destination: ");
                                                    String dstn=obj.nextLine();

                                                    bus.ViewSpecifiedBuses(buses, srce, dstn);
                                                    break;

                                                // case 3:
                                                //     System.out.print("Bus Name: ");
                                                //     String BName=obj.nextLine();
                                                //     System.out.print("Passenger Name: ");
                                                //     String PNAme=obj.nextLine();
                                                //     System.out.print("Seat Number: ");
                                                //     String SNo=obj.nextLine();

                                                //     Iterator<Booking> it=booking.iterator();
                                                //     while(it.hasNext()){
                                                //         Booking b=it.next();
                                                //         if(b.getSeatNo().equals(SNo) && ) {
                                                //             it.remove();
                                                //             System.out.println("BOOKING CANCELLED SUCCESSFULLY");
                                                //         }
                                                //     }
                                                //     break;
                                                }
                                            }
                                        }

                                    }
                                }
                        }
                    }
            
            }   
        }           
    }
