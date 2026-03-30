class KettleExecutor {

    public static void main(String[] args) {

        Kettle k = new Kettle();

        // Adding at least 10 kettles
        k.add("Electric Kettle");
        k.add("Stainless Steel Kettle");
        k.add("Glass Kettle");
        k.add("Cordless Kettle");
        k.add("Travel Kettle");
        k.add("Tea Kettle");
        k.add("Whistling Kettle");
        k.add("Copper Kettle");
        k.add("Mini Kettle");
        k.add("Smart Kettle");

        System.out.println("All Kettles:");
        k.display();

        // Search
        System.out.println("\nSearch Result:");
        boolean found = k.search("Tea Kettle");
        System.out.println("Tea Kettle found? " + found);

        // Update
        System.out.println("\nUpdating Tea Kettle to Premium Tea Kettle...");
        boolean updated = k.update("Tea Kettle", "Premium Tea Kettle");
        System.out.println("Updated? " + updated);

        // Delete
        System.out.println("\nDeleting Mini Kettle...");
        boolean deleted = k.delete("Mini Kettle");
        System.out.println("Deleted? " + deleted);

        // Final display
        System.out.println("\nAfter Update & Delete:");
        k.display();
    }
}