class CylinderExecutor {

    public static void main(String[] args) {

        Cylinder c = new Cylinder();

        // Adding at least 10 elements
        c.add("HP Gas");
        c.add("Indane");
        c.add("Bharat Gas");
        c.add("Cylinder A");
        c.add("Cylinder B");
        c.add("Cylinder C");
        c.add("Cylinder D");
        c.add("Cylinder E");
        c.add("Cylinder F");
        c.add("Cylinder G");

        System.out.println("All Cylinders:");
        c.display();

        // Search operation
        System.out.println("\nSearch Result:");
        boolean found = c.search("Indane");
        System.out.println("Indane found? " + found);

        // Update operation
        System.out.println("\nUpdating Indane to Indane Premium...");
        boolean updated = c.update("Indane", "Indane Premium");
        System.out.println("Updated? " + updated);

        // Delete operation
        System.out.println("\nDeleting HP Gas...");
        boolean deleted = c.delete("HP Gas");
        System.out.println("Deleted? " + deleted);

        // Final display
        System.out.println("\nAfter Update & Delete:");
        c.display();
    }
}