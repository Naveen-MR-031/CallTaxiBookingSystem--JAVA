package Program;
import java.util.*;
public class Taxi {
      int taxiid;
      char currloc='A';
      int totalearn=0;
      List<Booking> bookings=new ArrayList<>();
      public Taxi(int id) {
    	  this.taxiid=id;
      }
      public boolean isavailable(int reqtime) {
    	  if(bookings.isEmpty()) {
    		  return true;
    	  }
    	  Booking lastbook=bookings.get(bookings.size()-1);
    	  return lastbook.droptime<=reqtime;
      }
     
      public int calearn(char from , char to) {
    	  int val=Math.abs(from-to)*15;
    	  return 100+ Math.max(0, (val-5)*10);
      }
      public void addbooking(Booking newbooking) {
    	  bookings.add(newbooking);
    	  totalearn+=newbooking.amount;
    	  currloc=newbooking.to;
      }
}
