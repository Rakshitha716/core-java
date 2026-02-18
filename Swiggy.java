class Swiggy {

    public static double search(String foodName) {

        double price = 0;

        if (foodName.equals("Aloo Paratha")) return 60;
        else if (foodName.equals("Butter Naan")) return 40;
        else if (foodName.equals("Garlic Naan")) return 50;
        else if (foodName.equals("Palak Paneer")) return 210;
        else if (foodName.equals("Malai Kofta")) return 230;
        else if (foodName.equals("Kadai Paneer")) return 220;
        else if (foodName.equals("Butter Chicken")) return 320;
        else if (foodName.equals("Chicken Biryani")) return 299;
        else if (foodName.equals("Mutton Biryani")) return 399;
        else if (foodName.equals("Veg Pulao")) return 169;
        else if (foodName.equals("Jeera Rice")) return 129;
        else if (foodName.equals("Curd Rice")) return 119;
        else if (foodName.equals("Tomato Soup")) return 99;
        else if (foodName.equals("Sweet Corn Soup")) return 109;
        else if (foodName.equals("Hakka Noodles")) return 149;
        else if (foodName.equals("Schezwan Noodles")) return 169;
        else if (foodName.equals("Veg Manchow Soup")) return 119;
        else if (foodName.equals("Chilli Paneer")) return 199;
        else if (foodName.equals("Chilli Chicken")) return 249;
        else if (foodName.equals("Paneer Tikka")) return 229;
        else if (foodName.equals("Chicken Tikka")) return 299;
        else if (foodName.equals("Veg Momos")) return 99;
        else if (foodName.equals("Chicken Momos")) return 139;
        else if (foodName.equals("Cheese Burger")) return 159;
        else if (foodName.equals("Veg Sandwich")) return 89;
        else if (foodName.equals("Club Sandwich")) return 149;
        else if (foodName.equals("Veg Roll")) return 109;
        else if (foodName.equals("Chicken Roll")) return 139;
        else if (foodName.equals("Paneer Roll")) return 129;
        else if (foodName.equals("Masala Dosa")) return 99;
        else if (foodName.equals("Rava Dosa")) return 109;
        else if (foodName.equals("Onion Uttapam")) return 119;
        else if (foodName.equals("Medu Vada")) return 59;
        else if (foodName.equals("Sambar Vada")) return 69;
        else if (foodName.equals("Kesari Bath")) return 79;
        else if (foodName.equals("Pav Bhaji")) return 129;
        else if (foodName.equals("Misal Pav")) return 119;
        else if (foodName.equals("Veg Cutlet")) return 79;
        else if (foodName.equals("Paneer Pakora")) return 139;
        else if (foodName.equals("Onion Pakoda")) return 89;
        else if (foodName.equals("Chocolate Shake")) return 129;
        else if (foodName.equals("Strawberry Shake")) return 119;
        else if (foodName.equals("Vanilla Shake")) return 109;
        else if (foodName.equals("Mango Shake")) return 129;
        else if (foodName.equals("Fruit Salad")) return 99;
        else if (foodName.equals("Carrot Halwa")) return 119;
        else if (foodName.equals("Moong Dal Halwa")) return 149;
        else if (foodName.equals("Basundi")) return 139;
        else if (foodName.equals("Rabri")) return 149;
        else if (foodName.equals("Kulfi")) return 79;

        return price;
    }
}
