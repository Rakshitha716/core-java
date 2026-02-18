class RoyalEatsExecutor {

    public static void main(String[] args) {

        String foodName = "Chana Kulcha";

        double  price = RoyalEats.search(foodName);

        System.out.println("Price of " + foodName + " is: " + price);
    }
}