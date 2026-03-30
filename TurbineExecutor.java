class TurbineExecutor {

    public static void main(String[] args) {

        Turbine t = new Turbine();

        // Adding at least 10 turbine types
        t.add("Steam Turbine");
        t.add("Gas Turbine");
        t.add("Wind Turbine");
        t.add("Hydraulic Turbine");
        t.add("Kaplan Turbine");
        t.add("Francis Turbine");
        t.add("Pelton Turbine");
        t.add("Impulse Turbine");
        t.add("Reaction Turbine");
        t.add("Micro Turbine");

        System.out.println("All Turbines:");
        t.display();

        // Search
        System.out.println("\nSearch Result:");
        boolean found = t.search("Wind Turbine");
        System.out.println("Wind Turbine found? " + found);

        // Update
        System.out.println("\nUpdating Wind Turbine to Offshore Wind Turbine...");
        boolean updated = t.update("Wind Turbine", "Offshore Wind Turbine");
        System.out.println("Updated? " + updated);

        // Delete
        System.out.println("\nDeleting Micro Turbine...");
        boolean deleted = t.delete("Micro Turbine");
        System.out.println("Deleted? " + deleted);

        // Final display
        System.out.println("\nAfter Update & Delete:");
        t.display();
    }
}