class Netflix {

    private String webSeries[] = new String[18];
    int index;

    public boolean addWebSeries(String series) {
        boolean isAdded = false;

        if(series != null && !series.isEmpty()){
            webSeries[index] = series;
            index++;
            isAdded = true;
        } else {
            System.out.println(series + " is invalid");
        }
        return isAdded;
    }

    public void getWebSeries(){
        for(String s : webSeries){
            System.out.println(s);
        }
    }
}