class ECommerce {

    private String productNames[] = new String[26];
    int index;

    public boolean addProduct(String product) {
        boolean isAdded = false;

        if(product != null && !product.isEmpty()){
            productNames[index] = product;
            index++;
            isAdded = true;
        } else {
            System.out.println(product + " is invalid ");
        }
        return isAdded;
    }

    public void getProducts(){
        for(String p : productNames){
            System.out.println(p);
        }
    }
}