class Mobile{
	//ref
	
	static boolean isCharged;
	
	static boolean onOrOff(){
		if(isCharged==false){
			isCharged=true;
		System.out.println("The Mobile is turned on..");
		}
		
		else if (isCharged==true){
			isCharged=false;
			System.out.println("The Mobile is turned off..");
		}
		
		return isCharged;
	}
}