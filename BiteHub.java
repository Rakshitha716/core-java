class BiteHub {

    public static double search(String foodName) {

        double price = 0;

        if (foodName.equals("Veg Hakka Noodles")) return 150;
        else if (foodName.equals("Chicken Hakka Noodles")) return 210;
        else if (foodName.equals("Paneer Fried Rice")) return 170;
        else if (foodName.equals("Chicken Fried Rice Special")) return 230;
        else if (foodName.equals("Veg Clear Soup")) return 100;
        else if (foodName.equals("Chicken Clear Soup")) return 140;
        else if (foodName.equals("Dragon Chicken")) return 260;
        else if (foodName.equals("Pepper Chicken")) return 240;
        else if (foodName.equals("Pepper Paneer")) return 210;
        else if (foodName.equals("Veg Crispy")) return 160;
        else if (foodName.equals("Chicken Crispy")) return 220;
        else if (foodName.equals("Veg Manchurian Gravy")) return 170;
        else if (foodName.equals("Chicken Manchurian Gravy")) return 240;
        else if (foodName.equals("Egg Fried Rice")) return 190;
        else if (foodName.equals("Egg Noodles")) return 180;
        else if (foodName.equals("Paneer Fried Momos")) return 150;
        else if (foodName.equals("Chicken Fried Momos Special")) return 200;
        else if (foodName.equals("Veg Cheese Balls")) return 140;
        else if (foodName.equals("Chicken Cheese Balls")) return 200;
        else if (foodName.equals("Veg Taco Supreme")) return 190;
        else if (foodName.equals("Chicken Taco Supreme")) return 240;
        else if (foodName.equals("Paneer Burrito Bowl")) return 220;
        else if (foodName.equals("Chicken Burrito Bowl")) return 270;
        else if (foodName.equals("Veg Enchiladas")) return 210;
        else if (foodName.equals("Chicken Enchiladas")) return 260;
        else if (foodName.equals("Garlic Mushroom")) return 170;
        else if (foodName.equals("Cream of Mushroom Soup")) return 140;
        else if (foodName.equals("Veg Stroganoff")) return 200;
        else if (foodName.equals("Chicken Stroganoff")) return 280;
        else if (foodName.equals("Veg Risotto")) return 210;
        else if (foodName.equals("Chicken Risotto")) return 290;
        else if (foodName.equals("Bruschetta")) return 160;
        else if (foodName.equals("Stuffed Garlic Bread")) return 180;
        else if (foodName.equals("Spinach Corn Pizza")) return 230;
        else if (foodName.equals("Pepperoni Pizza")) return 320;
        else if (foodName.equals("BBQ Paneer Pizza")) return 240;
        else if (foodName.equals("Seafood Pizza")) return 350;
        else if (foodName.equals("Chocolate Truffle Cake")) return 420;
        else if (foodName.equals("Dutch Chocolate Cake")) return 410;
        else if (foodName.equals("Fruit Cake Slice")) return 120;
        else if (foodName.equals("Walnut Brownie")) return 130;
        else if (foodName.equals("Caramel Custard")) return 140;
        else if (foodName.equals("Butterscotch Ice Cream")) return 110;
        else if (foodName.equals("Chocolate Ice Cream")) return 115;
        else if (foodName.equals("Vanilla Ice Cream Scoop")) return 90;
        else if (foodName.equals("Black Coffee")) return 80;
        else if (foodName.equals("Filter Coffee")) return 70;
        else if (foodName.equals("Masala Tea Special")) return 60;
        else if (foodName.equals("Ginger Tea")) return 55;
        else if (foodName.equals("Lemon Tea")) return 50;

        return price;
    }
}
