class FoodCastleExecutor {

    public static void main(String[] args) {

        String foodName = "Dal Baati";

        double  price = FoodCastle.search(foodName);

        System.out.println("Price of " + foodName + " is: " + price);
    }
}