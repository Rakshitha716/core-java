class AirAsia {

    private String passengers[] = new String[30];
    int index;

    public boolean addPassenger(String passenger) {
        boolean isAdded = false;

        if(passenger != null && !passenger.isEmpty()){
            passengers[index] = passenger;
            index++;
            isAdded = true;
        } else {
            System.out.println(passenger + " is invalid ");
        }
        return isAdded;
    }

    public void getPassengers(){
        for(String p : passengers){
            System.out.println(p);
        }
    }
}