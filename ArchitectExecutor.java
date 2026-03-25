class ArchitectExecutor {

    public static void main(String[] args) {

        Architect arch = new Architect();

        arch.addDesign("Living Room");
        arch.addDesign("Bedroom");
        arch.addDesign("Kitchen");
        arch.addDesign("Dining Room");
        arch.addDesign("Bathroom");
        arch.addDesign("Home Office");
        arch.addDesign("Balcony Design");
        arch.addDesign("Hallway Design");
        arch.addDesign("Study Room");
        arch.addDesign("Guest Room");
        arch.addDesign("Basement Design");

        arch.getDesigns();
    }
}