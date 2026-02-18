class BiteHubExecutor {

    public static void main(String[] args) {

        String foodName = "Paneer Fried Rice";

        double  price = BiteHub.search(foodName);

        System.out.println("Price of " + foodName + " is: " + price);
    }
}