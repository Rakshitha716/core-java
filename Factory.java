class Factory {

    int factoryId;
    String factoryName;
    String location;

    Machine machine;

    public void getFactoryDetails() {
        System.out.println("Factory Name : " + factoryName);
        this.machine.getMachineDetails();
    }
}

