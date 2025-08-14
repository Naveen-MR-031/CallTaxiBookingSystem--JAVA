package Program;


public class Booking {
      int bookingid,pickuptime,droptime,amount,customerid;
      char from,to;
	  public Booking(int bookingid, int pickuptime, int droptime, int amount, int customerid, char from, char to) {
		this.bookingid = bookingid;
		this.pickuptime = pickuptime;
		this.droptime = droptime;
		this.amount = amount;
		this.customerid = customerid;
		this.from = from;
		this.to = to;
	  }
      
}
