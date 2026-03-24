class BigDaddy {

    int bigDaddyId;
    String bigDaddyName;
    String location;

    Casino casino;

    public void getBigDaddyDetails() {
        System.out.println("BigDaddy Name : " + bigDaddyName);
        this.casino.getCasinoDetails();
    }
}

