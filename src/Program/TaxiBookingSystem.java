package Program;

import java.util.*;
public class TaxiBookingSystem {
     static List<Taxi> taxis=new ArrayList<>();
     static Scanner sc=new Scanner(System.in);
     static int customercount=1;
     public static void main(String[] args) {
		System.out.print("Enter The Number of Taxi : ");
		int n=sc.nextInt();
		System.out.println();
		intialize(n);
		
		
		while(true) {
			System.out.println("1.Book taxi");
			System.out.println("2.Display taxi details");
			System.out.println("3.Exit..");
			System.out.println("Eneter the Choice : ");
			int choice=sc.nextInt();
			switch(choice) {
			case 1:
				booktaxi();
				break;
			
			case 2:
				display();
				break;
			
		    case 3:
		    	System.out.println("Exiting...");
		    	System.exit(0);
		    default : 
		    	System.out.println("Please enter the valid choice;");
		}
	 }
     }
	 private static void booktaxi() {
		int cusid=customercount++;
    	System.out.println("Please enter the pickuppoint(A-F) : ");
    	char from=sc.next().toUpperCase().charAt(0);
    	System.out.println("Please enter the droppoint(A-F) : ");
    	char to=sc.next().toUpperCase().charAt(0);
    	System.out.println("Please enter the picuptime(in hours) : ");
    	int time=sc.nextInt();
        Taxi selectedtaxi=null;
        int mindis=Integer.MAX_VALUE;
        for(Taxi taxi : taxis) {
        	if(taxi.isavailable(time)) {
        		int dis=Math.abs(taxi.currloc-from);
        		if(selectedtaxi == null || dis<mindis  || (dis==mindis && taxi.totalearn<selectedtaxi.totalearn) ) {
        			selectedtaxi=taxi;
        			mindis=dis;
        		}
        	}
        }
    	if(selectedtaxi==null) {
    		System.out.println("No taxi Availabale, please book later..");
    		return;
    	}
    	int droptime=time+Math.abs(from-to);
    	int amount=selectedtaxi.calearn(from, to);
    	int bookingid=selectedtaxi.bookings.size() +1;
    	Booking newbooking =new Booking(bookingid,time,droptime,amount,cusid,from,to);
    	selectedtaxi.addbooking(newbooking);
    	System.out.println("Taxi-"+selectedtaxi.taxiid+" is Allocated");
    	System.out.println();
	}
	 
	 public static void display() {
	        for (Taxi taxi : taxis) {
	            System.out.println("Taxi-" + taxi.taxiid + " Total Earnings: Rs." + taxi.totalearn);
	            System.out.printf("%-10s %-10s %-5s %-5s %-12s %-9s %-6s%n",
	                    "BookingID", "CustomerID", "From", "To", "PickupTime", "DropTime", "Amount");
	            for (Booking booking : taxi.bookings) {
	                System.out.printf("%-10d %-10d %-5c %-5c %-12d %-9d %-6d%n",
	                        booking.bookingid, booking.customerid, booking.from, booking.to,
	                        booking.pickuptime, booking.droptime, booking.amount);
	            }
	        }
	    }

	 public static void intialize(int n) {
		 for(int i=1;i<=n;i++) {
    		 taxis.add(new Taxi(i));
    	 }		
	 }
}
