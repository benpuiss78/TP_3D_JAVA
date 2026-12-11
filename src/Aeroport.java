public class Aeroport {
    public String IATA;
    public String Name;
    public String country;
    public double latitude;
    public double longitude;

    Aeroport(String IATA, String Name, String country, double latitude, double longitude)
    {
        this.IATA = IATA;
        this.Name = Name;
        this.country = country;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getIATA()
    {
        return IATA;
    }

    public double getLatitude()
    {
        return latitude;
    }

    public double getLongitude()
    {
        return longitude;
    }

    public String toString()
    {
        return "Code IATA : "+ IATA + "\nNom Aéroport : " + Name + "\nPays : " + country + "\nLatitude : " + latitude + "\nLongitude : " + longitude;
    }



}
