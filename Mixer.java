class Mixer{
	//ref
	static boolean isConnected;
	
	static boolean onOrOff(){
 if(isConnected==false){
 isConnected = true;
 System.out.println("The Mixer is turned on...");
 }
 else if(isConnected == true)
 {
 isConnected = false;
 System.out.println("The Mixer is turned off...");
 }
 
 return isConnected;
 }
 }