class Architect {

    private String interiorDesignNames[] = new String[11];
    int index;

    public boolean addDesign(String design) {
        boolean isAdded = false;

        if(design != null && !design.isEmpty()){
            interiorDesignNames[index] = design;
            index++;
            isAdded = true;
        } else {
            System.out.println(design + " is invalid ");
        }
        return isAdded;
    }

    public void getDesigns(){
        for(String d : interiorDesignNames){
            System.out.println(d);
        }
    }
}