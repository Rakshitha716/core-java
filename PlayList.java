class PlayList {

    private String songNames[] = new String[15];
    int index;

    public boolean addSong(String song) {
        boolean isAdded = false;

        if(song != null && !song.isEmpty()){
            songNames[index] = song;
            index++;
            isAdded = true;
        } else {
            System.out.println(song + " is invalid ");
        }
        return isAdded;
    }

    public void getSongs(){
        for(String s : songNames){
            System.out.println(s);
        }
    }
}