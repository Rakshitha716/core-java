class UberEatsExecutor {

    public static void main(String[] args) {

        String foodName = "Green Tea";

        double  price = UberEats.search(foodName);

        System.out.println("Price of " + foodName + " is: " + price);
    }
}