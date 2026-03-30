class TreeExecutor {

    public static void main(String[] args) {

        Tree t = new Tree();

        // Adding at least 10 trees
        t.add("Neem");
        t.add("Mango");
        t.add("Banyan");
        t.add("Peepal");
        t.add("Coconut");
        t.add("Teak");
        t.add("Pine");
        t.add("Oak");
        t.add("Ashoka");
        t.add("Eucalyptus");

        System.out.println("All Trees:");
        t.display();

        // Search
        System.out.println("\nSearch Result:");
        boolean found = t.search("Mango");
        System.out.println("Mango found? " + found);

        // Update
        System.out.println("\nUpdating Mango to Alphonso Mango Tree...");
        boolean updated = t.update("Mango", "Alphonso Mango Tree");
        System.out.println("Updated? " + updated);

        // Delete
        System.out.println("\nDeleting Neem...");
        boolean deleted = t.delete("Neem");
        System.out.println("Deleted? " + deleted);

        // Final display
        System.out.println("\nAfter Update & Delete:");
        t.display();
    }
}