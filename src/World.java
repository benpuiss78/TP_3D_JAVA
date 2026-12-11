import java.io.BufferedReader;
import java.io.FileReader;
import java.security.KeyPair;
import java.util.ArrayList;
import java.lang.Math;

public class World {

    public ArrayList<Aeroport> list=new ArrayList<Aeroport>(); //Liste qui va contenir l'ensemble des aeroports de notre monde

    public World (String fileName){
        try {
            BufferedReader buf = new BufferedReader(new FileReader(fileName)); //Lecture du fichier c
            String s = buf.readLine();
            while (s != null) {
                s = s.replaceAll("\"", "");
                String[] fields = s.split(",");
                if (fields[1].equals("large_airport")) {
                    Aeroport a = new Aeroport(fields[0], fields[2], fields[5], Double.parseDouble(fields[11]), Double.parseDouble(fields[12]));
                    list.add(a);
                }
                s = buf.readLine();
            }
        }
        catch (Exception e){
            System.out.println("Maybe the file isn't there ?");
            System.out.println(list.get(list.size()-1));
            e.printStackTrace();
        }
    }

    public Aeroport findByCode(String code){
        for (Aeroport a : list) {
            if( a.getIATA().equals(code)){
                return a;
            }
        }
        return null;
    }

    public Aeroport findNearestAirport(double longitude, double latitude) {
        double lowest_norme = Double.MAX_VALUE;
        Aeroport nearest_airport = null;

        // Conversion des coordonnées en radians
        double lat_rad = Math.toRadians(latitude);
        double lon_rad = Math.toRadians(longitude);

        for (Aeroport a : list) {
            double airport_lat = Math.toRadians(a.getLatitude());
            double airport_lon = Math.toRadians(a.getLongitude());
            double norme = Math.pow(airport_lat - lat_rad, 2) + Math.pow((airport_lon - lon_rad) * Math.cos((airport_lat + lat_rad) / 2), 2);
            if (norme < lowest_norme) {
                lowest_norme = norme;
                nearest_airport = a;
            }
        }
        return nearest_airport;
    }


    public ArrayList<Aeroport> getList() {
        return list;
    }

    public double distance(double longitude1, double latitude1, double longitude2, double latitude2)
    {
        double lat1_rad = Math.toRadians(latitude1);
        double lon1_rad = Math.toRadians(longitude1);
        double lat2_rad = Math.toRadians(latitude2);
        double lon2_rad = Math.toRadians(longitude2);
        double norme = Math.pow(lat2_rad - lat1_rad, 2) + Math.pow((lon2_rad - lon1_rad) * Math.cos((lat2_rad + lat1_rad) / 2), 2);
        return 6371*Math.sqrt(norme);
    }
}


