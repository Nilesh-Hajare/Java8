package model;

public class Bsp {
    private String code;     // IATA code
    private String icao;     // ICAO code
    private String name;     // Full airline name
    private String country;  // Country of airline
    private String hub;      // Main hub airport

    // Constructor
    public Bsp(String code, String icao, String name, String country, String hub) {
        this.code = code;
        this.icao = icao;
        this.name = name;
        this.country = country;
        this.hub = hub;
    }

    // Getters
    public String getCode() {
        return code;
    }

    public String getIcao() {
        return icao;
    }

    public String getName() {
        return name;
    }

    public String getCountrys() {
        return country;
    }

    public String getHub() {
        return hub;
    }

    @Override
    public String toString() {
        return name + " (" + code + "/" + icao + ") - " + country + ", Hub: " + hub;
    }
}
