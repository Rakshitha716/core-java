class HotelExecutor {

public static void main(String [] args) {
	
	String branches[] = {"" , ""};

Hotel hotel = new Hotel();



//Initialise instance variables of hotel type
/* int hotelId;
String hotelName;
String[] branches;
Floor floor ; */


hotel.hotelId=1;
Floor floor = new Floor();
floor.floorId = 1;
hotel.floor = floor;

hotel.getHotelDetails();

}
}																																																																																																																																																																																																																																																																																																				c