class SwiggyExecutor {

    public static void main(String[] args) {

        String foodName = "Chicken Biryani";

        double  price = Swiggy.search(foodName);

        System.out.println("Price of " + foodName + " is: " + price);
    }
}