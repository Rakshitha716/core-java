class SingerExecutor {

    public static void main(String[] args) {

        Singer s = new Singer();

        // Adding at least 10 singers
        s.add("Arijit Singh");
        s.add("Sonu Nigam");
        s.add("Shreya Ghoshal");
        s.add("Lata Mangeshkar");
        s.add("Kishore Kumar");
        s.add("Asha Bhosle");
        s.add("KK");
        s.add("Sunidhi Chauhan");
        s.add("Neha Kakkar");
        s.add("Udit Narayan");

        System.out.println("All Singers:");
        s.display();

        // Search
        System.out.println("\nSearch Result:");
        boolean found = s.search("KK");
        System.out.println("KK found? " + found);

        // Update
        System.out.println("\nUpdating KK to Krishnakumar Kunnath...");
        boolean updated = s.update("KK", "Krishnakumar Kunnath");
        System.out.println("Updated? " + updated);

        // Delete
        System.out.println("\nDeleting Neha Kakkar...");
        boolean deleted = s.delete("Neha Kakkar");
        System.out.println("Deleted? " + deleted);

        // Final display
        System.out.println("\nAfter Update & Delete:");
        s.display();
    }
}