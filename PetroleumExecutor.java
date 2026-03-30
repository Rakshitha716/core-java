class PetroleumExecutor {

    public static void main(String[] args) {

        Petroleum p = new Petroleum();

        // Adding at least 10 elements
        p.add("Petrol");
        p.add("Diesel");
        p.add("Kerosene");
        p.add("LPG");
        p.add("CNG");
        p.add("Aviation Fuel");
        p.add("Fuel Oil");
        p.add("Lubricating Oil");
        p.add("Bitumen");
        p.add("Paraffin Wax");

        System.out.println("All Petroleum Products:");
        p.display();

        // Search
        System.out.println("\nSearch Result:");
        boolean found = p.search("Diesel");
        System.out.println("Diesel found? " + found);

        // Update
        System.out.println("\nUpdating Diesel to Premium Diesel...");
        boolean updated = p.update("Diesel", "Premium Diesel");
        System.out.println("Updated? " + updated);

        // Delete
        System.out.println("\nDeleting Kerosene...");
        boolean deleted = p.delete("Kerosene");
        System.out.println("Deleted? " + deleted);

        // Final display
        System.out.println("\nAfter Update & Delete:");
        p.display();
    }
}