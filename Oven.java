class Oven{
	//ref
	
	static boolean isConnected;
	
	static boolean onOrOff(){
		if (isConnected == false){
			isConnected = true;
			System.out.println("The Oven is heated...");
		}
		
		else if(isConnected== true){
			isConnected = false;
			System.out.println("The Oven is not heated...");
		}
		
		return isConnected;
	}
}
	