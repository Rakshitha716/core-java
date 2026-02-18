class QuickServe {

    public static double search(String foodName) {

        double price = 0;

        if (foodName.equals("Roti")) return 15;
        else if (foodName.equals("Tandoori Roti")) return 20;
        else if (foodName.equals("Missi Roti")) return 25;
        else if (foodName.equals("Stuffed Kulcha")) return 60;
        else if (foodName.equals("Veg Korma")) return 180;
        else if (foodName.equals("Navratan Korma")) return 210;
        else if (foodName.equals("Aloo Gobi")) return 150;
        else if (foodName.equals("Methi Malai Mutter")) return 190;
        else if (foodName.equals("Corn Palak")) return 170;
        else if (foodName.equals("Veg Jalfrezi")) return 185;
        else if (foodName.equals("Chicken Korma")) return 260;
        else if (foodName.equals("Mutton Rogan Josh")) return 380;
        else if (foodName.equals("Fish Curry")) return 270;
        else if (foodName.equals("Prawn Curry")) return 340;
        else if (foodName.equals("Egg Bhurji")) return 140;
        else if (foodName.equals("Anda Paratha")) return 90;
        else if (foodName.equals("Veg Frankie")) return 100;
        else if (foodName.equals("Chicken Frankie")) return 130;
        else if (foodName.equals("Cheese Frankie")) return 120;
        else if (foodName.equals("Veg Burger Deluxe")) return 140;
        else if (foodName.equals("Chicken Burger Deluxe")) return 180;
        else if (foodName.equals("Peri Peri Fries")) return 130;
        else if (foodName.equals("Cheese Balls")) return 150;
        else if (foodName.equals("Corn Cheese Nuggets")) return 160;
        else if (foodName.equals("Veg Nacho Bowl")) return 170;
        else if (foodName.equals("Chicken Nacho Bowl")) return 210;
        else if (foodName.equals("Veg Quesadilla")) return 190;
        else if (foodName.equals("Chicken Quesadilla")) return 230;
        else if (foodName.equals("Paneer Quesadilla")) return 200;
        else if (foodName.equals("Veg Burrito")) return 210;
        else if (foodName.equals("Chicken Burrito")) return 250;
        else if (foodName.equals("Mexican Rice")) return 160;
        else if (foodName.equals("Sushi Veg Roll")) return 220;
        else if (foodName.equals("Sushi Chicken Roll")) return 260;
        else if (foodName.equals("Ramen Veg")) return 190;
        else if (foodName.equals("Ramen Chicken")) return 240;
        else if (foodName.equals("Tempura Veg")) return 210;
        else if (foodName.equals("Tempura Prawn")) return 290;
        else if (foodName.equals("Chocolate Donut")) return 80;
        else if (foodName.equals("Glazed Donut")) return 75;
        else if (foodName.equals("Blueberry Muffin")) return 95;
        else if (foodName.equals("Banana Muffin")) return 90;
        else if (foodName.equals("Cappuccino")) return 110;
        else if (foodName.equals("Latte")) return 120;
        else if (foodName.equals("Mocha")) return 130;
        else if (foodName.equals("Iced Latte")) return 140;
        else if (foodName.equals("Iced Mocha")) return 150;
        else if (foodName.equals("Mint Mojito")) return 100;
        else if (foodName.equals("Watermelon Juice")) return 90;
        else if (foodName.equals("Pineapple Juice Fresh")) return 95;

        return price;
    }
}
