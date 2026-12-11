/*
Répertoire GitHub: https://github.com/benpuiss78/TP_3D_JAVA
 */


public static void main(String[] args) {
    World w = new World("src/airport.csv");
    System.out.println("Found "+w.getList().size()+" airports.");
    Aeroport paris = w.findNearestAirport(2.316,48.8566);
    Aeroport cdg = w.findByCode("LFPG");
    System.out.println("Distance entre CDG et ORLY : " + paris.calculDistance(cdg));
    double distance = w.distance(2.316,48.866,paris.getLongitude(),paris.getLatitude());
    System.out.println(paris);
    System.out.println(distance);
    double distanceCDG = w.distance(2.316,48.866,cdg.getLongitude(),cdg.getLatitude());
    System.out.println(cdg);
    System.out.println(distanceCDG);
}

