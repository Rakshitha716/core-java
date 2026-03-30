class PastaExecutor {

    public static void main(String[] args) {

        Pasta p = new Pasta();

        // Adding 10 elements
        p.add("White Sauce Pasta");
        p.add("Red Sauce Pasta");
        p.add("Penne Pasta");
        p.add("Macaroni");
        p.add("Cheese Pasta");
        p.add("Veg Pasta");
        p.add("Chicken Pasta");
        p.add("Spaghetti");
        p.add("Alfredo Pasta");
        p.add("Italian Pasta");

        System.out.println("All Pasta Items:");
        p.display();

        // Search operation
        System.out.println("\nSearch Result:");
        boolean found = p.search("Macaroni");
        System.out.println("Macaroni found? " + found);

        // Update operation
        System.out.println("\nUpdating Macaroni to Butter Macaroni...");
        boolean updated = p.update("Macaroni", "Butter Macaroni");
        System.out.println("Updated? " + updated);

        // Delete operation
        System.out.println("\nDeleting Veg Pasta...");
        boolean deleted = p.delete("Veg Pasta");
        System.out.println("Deleted? " + deleted);

        // Final display
        System.out.println("\nAfter Update & Delete:");
        p.display();
    }
}