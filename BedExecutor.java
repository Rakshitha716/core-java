class BedExecutor {

    public static void main(String[] args) {

        Bed b = new Bed();

        // Adding at least 10 bed types
        b.add("Single Bed");
        b.add("Double Bed");
        b.add("Queen Size Bed");
        b.add("King Size Bed");
        b.add("Bunk Bed");
        b.add("Sofa Bed");
        b.add("Murphy Bed");
        b.add("Adjustable Bed");
        b.add("Platform Bed");
        b.add("Canopy Bed");

        System.out.println("All Beds:");
        b.display();

        // Search
        System.out.println("\nSearch Result:");
        boolean found = b.search("Bunk Bed");
        System.out.println("Bunk Bed found? " + found);

        // Update
        System.out.println("\nUpdating Bunk Bed to Wooden Bunk Bed...");
        boolean updated = b.update("Bunk Bed", "Wooden Bunk Bed");
        System.out.println("Updated? " + updated);

        // Delete
        System.out.println("\nDeleting Sofa Bed...");
        boolean deleted = b.delete("Sofa Bed");
        System.out.println("Deleted? " + deleted);

        // Final display
        System.out.println("\nAfter Update & Delete:");
        b.display();
    }
}