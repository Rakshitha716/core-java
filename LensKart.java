class LensKart {

    int lensKartId;
    String storeName;
    String location;

    Frame frame;

    public void getStoreDetails() {
        System.out.println("LensKart Store : " + storeName);
        this.frame.getFrameDetails();
    }
}

