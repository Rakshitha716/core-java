class Fan{
	//ref
	
	static boolean isSwitched;
	
	static boolean onOrOff(){
		if(isSwitched==false){
			isSwitched = true;
			System.out.println("The fan rotates...");
		}
		else if(isSwitched == true){
			isSwitched = false;
			System.out.println("The fan stop to rotates..");
		}
		
		return isSwitched;
	}
}
	
	