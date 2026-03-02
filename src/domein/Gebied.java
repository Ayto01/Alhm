package domein;

public class Gebied {
    private final String naam;
    private final String type;

    public Gebied(String naam, String type) {
        this.naam = naam;
        this.type = type;
    }

    public String getNaam() {
        return naam;
    }

    public String getType() {
        return type;
    }
}