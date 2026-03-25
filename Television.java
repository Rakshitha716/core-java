class Television {

    private String channelNames[] = new String[17];
    int index;

    public boolean addChannel(String channel) {
        boolean isAdded = false;

        if(channel != null && !channel.isEmpty()){
            channelNames[index] = channel;
            index++;
            isAdded = true;
        } else {
            System.out.println(channel + " is invalid ");
        }
        return isAdded;
    }

    public void getChannels(){
        for(String c : channelNames){
            System.out.println(c);
        }
    }
}