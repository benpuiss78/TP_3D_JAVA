/*
Classe Aeroport
*/

public class Aeroport {
    private final String IATA;      // Code de l'aéroport
    private final String Name;      // Nom de l'aéroport
    private final String country;   // Pays de l'aéroport
    private final double latitude;  // Latitude de l'aéroport
    private final double longitude; // Longitude de l'aéroport

    Aeroport(String IATA, String Name, String country, double longitude, double latitude)
    /*
    Constructeur de la classe, initialise les attributs passés en paramètres.
    Args :
        - IATA (String) : Code IATA de l'aéroport
        - Name (String) : Nom de l'aéroport
        - country (String) : Acronyme du pays de l'aéroport
        - longitude (double) : longitude de la position de l'aéroport
        - latitude (double) : latitude de la position de l'aéroport
    Returns :
        - aucun
     */
    {
        this.IATA = IATA;
        this.Name = Name;
        this.country = country;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getIATA()
    /*
    Renvoie l'attribut code IATA
     */
    {
        return IATA;
    }

    public double getLatitude()
    /*
    Renvoie la latitude de l'aéroport
     */
    {
        return latitude;
    }

    public double getLongitude()
    /*
    Renvoie la longitude de l'aéroport
     */
    {
        return longitude;
    }

    @Override
    public String toString()
    /*
    Surcharge de la méthode toString(), renvoie les infos de l'aéroport de facon formatée
     */
    {
        return "Code IATA : "+ IATA + "\nNom Aéroport : " + Name + "\nPays : " + country + "\nLatitude : " + latitude + "\nLongitude : " + longitude;
    }

    public double calculDistance(Aeroport a)
    /*
    calcule la distance entre l'aéroport et un autre aéroport entré en paramètre
    Args :
        - a (Aeroport) : aeroport pour calculer la distance
    Returns :
        - la distance entre les 2 aéroports
     */
    {
        double lat1_rad = Math.toRadians(a.getLatitude());
        double lon1_rad = Math.toRadians(a.getLatitude());
        double lat2_rad = Math.toRadians(this.latitude);
        double lon2_rad = Math.toRadians(this.longitude);
        double norme = Math.pow(lat2_rad - lat1_rad, 2) + Math.pow((lon2_rad - lon1_rad) * Math.cos((lat2_rad + lat1_rad) / 2), 2);
        return 6371*Math.sqrt(norme);
    }

}
