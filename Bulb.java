class Bulb{
	//ref
	
	static boolean isTurned;
	
	static boolean onOrOff(){
		if(isTurned==false){
			isTurned=true;
			System.out.println("The Bulb is turned on..");
		}
		else if(isTurned==true){
			isTurned=false;
			System.out.println("The Bulb is turnrd off ..");
		}
		
		return isTurned;
	}
}