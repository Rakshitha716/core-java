class WashingMachine{
	//ref
	
	static boolean isOn;
	
	static boolean onOrOff(){
		if (isOn == false){
			isOn = true;
			System.out.println("The WashingMachine is turned ON...");
		}
		
		else if(isOn== true){
			isOn = false;
			System.out.println("The WashingMachine is turned OFF...");
		}
		
		return isOn;
	}
}
	