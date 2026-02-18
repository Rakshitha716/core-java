class MealBoxExecutor {

    public static void main(String[] args) {

        String foodName = "Kashmiri Pulao";

        double  price = MealBox.search(foodName);

        System.out.println("Price of " + foodName + " is: " + price);
    }
}