class CricBuz {

    private String teamNames[] = new String[8];
    int index;

    public boolean addTeam(String team) {
        boolean isAdded = false;

        if(team != null && !team.isEmpty()){
            teamNames[index] = team;
            index++;
            isAdded = true;
        } else {
            System.out.println(team + " is invalid ");
        }
        return isAdded;
    }

    public void getTeams(){
        for(String t : teamNames){
            System.out.println(t);
        }
    }
}