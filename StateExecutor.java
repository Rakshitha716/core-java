class StateExecutor {

    public static void main(String[] args) {

        State state = new State();

        state.addHighway("NH44");
        state.addHighway("NH48");
        state.addHighway("NH27");
        state.addHighway("NH19");
        state.addHighway("NH66");
        state.addHighway("NH16");
        state.addHighway("NH75");
        state.addHighway("NH52");
        state.addHighway("NH30");

        state.getHighways();
    }
}