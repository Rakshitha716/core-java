class Airconditioner{
	//ref
	
	static boolean isOn;
	
	static boolean onOrOff(){
		if (isOn == false){
			isOn = true;
			System.out.println("The Airconditioner is turned ON...");
		}
		
		else if(isOn== true){
			isOn = false;
			System.out.println("The Airconditioner is turned OFF...");
		}
		
		return isOn;
	}
}
	