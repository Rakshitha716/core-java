class NetflixExecutor {

    public static void main(String[] args) {

        Netflix n = new Netflix();

        n.addWebSeries("Stranger Things");
        n.addWebSeries("Dark");
        n.addWebSeries("Money Heist");

        n.getWebSeries();
    }
}