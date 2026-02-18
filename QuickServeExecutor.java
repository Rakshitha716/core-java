class QuickServeExecutor {

    public static void main(String[] args) {

        String foodName = "Tandoori Roti";

        double  price = QuickServe.search(foodName);

        System.out.println("Price of " + foodName + " is: " + price);
    }
}