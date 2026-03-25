class MuseumExecutor {

    public static void main(String[] args) {

        Museum museum = new Museum();

        museum.addMonument("Taj Mahal");
        museum.addMonument("Red Fort");
        museum.addMonument("Qutub Minar");
        museum.addMonument("India Gate");
        museum.addMonument("Gateway of India");
        museum.addMonument("Charminar");
        museum.addMonument("Hawa Mahal");
        museum.addMonument("Mysore Palace");
        museum.addMonument("Victoria Memorial");
        museum.addMonument("Jama Masjid");
        museum.addMonument("Sanchi Stupa");
        museum.addMonument("Elephanta Caves");
        museum.addMonument("Konark Sun Temple");
        museum.addMonument("Golconda Fort");
        museum.addMonument("Amber Fort");
        museum.addMonument("Humayun's Tomb");

        museum.getMonuments();
    }
}