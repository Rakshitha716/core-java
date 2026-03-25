class TelevisionExecutor {

    public static void main(String[] args) {

        Television tv = new Television();

        tv.addChannel("Star Plus");
        tv.addChannel("Zee TV");
        tv.addChannel("Sony TV");
        tv.addChannel("Colors");
        tv.addChannel("DD National");
        tv.addChannel("MTV");
        tv.addChannel("AXN");
        tv.addChannel("Discovery");
        tv.addChannel("History");
        tv.addChannel("Nat Geo");
        tv.addChannel("Cartoon Network");
        tv.addChannel("Nickelodeon");
        tv.addChannel("Sony SAB");
        tv.addChannel("Disney Channel");
        tv.addChannel("Fox Life");
        tv.addChannel("BBC");
        tv.addChannel("CNN");

        tv.getChannels();
    }
}