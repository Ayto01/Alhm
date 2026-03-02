package domein;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public class Speler {
    private String gebruikersnaam;
    private int geboortejaar;
    private int aantalGewonnen;
    private int aantalGespeeld;
    private String kleur;
    private int score;
    private final List<Zetsteen> zetstenen;
    private final List<Gebouwsteen> gebouwstenen;
    private final List<Bonusfiche> fiches;
    private boolean isStartSpeler;
    
    private final Spelbord spelbord;
    public static final List<String> BESCHIKBARE_KLEUREN = 
            List.of("blauw", "groen", "wit", "geel", "oranje", "rood");

    // Constructors
    public Speler(String gebruikersnaam, int geboortejaar) {
        this(gebruikersnaam, geboortejaar, 0, 0);
    }
    
    public Speler(String gebruikersnaam, int geboortejaar, int aantalGewonnen, int aantalGespeeld) {
        setGebruikersnaam(gebruikersnaam);
        setGeboortejaar(geboortejaar);
        setAantalGewonnen(aantalGewonnen);
        setAantalGespeeld(aantalGespeeld);
        this.score = 0;
        this.zetstenen = new ArrayList<>();
        this.gebouwstenen = new ArrayList<>();
        this.fiches = new ArrayList<>();
		this.spelbord = new Spelbord();
    }

    // Validatie methoden
    private void setGebruikersnaam(String gebruikersnaam) {
        if (gebruikersnaam == null || gebruikersnaam.trim().isEmpty()) {
            throw new IllegalArgumentException("Gebruikersnaam mag niet leeg zijn");
        }
        if (gebruikersnaam.length() < 6) {
            throw new IllegalArgumentException("Gebruikersnaam moet minstens 6 karakters lang zijn");
        }
        this.gebruikersnaam = gebruikersnaam.trim(); // Trim whitespace
    }

    private void setGeboortejaar(int geboortejaar) {
        int huidigJaar = Year.now().getValue();
        int leeftijd = huidigJaar - geboortejaar;
        
        if (geboortejaar > huidigJaar) {
            throw new IllegalArgumentException("Geboortejaar kan niet in de toekomst liggen");
        }
        if (leeftijd < 6 || leeftijd > 100) {
            throw new IllegalArgumentException("Speler moet tussen 6 en 100 jaar oud zijn");
        }
        this.geboortejaar = geboortejaar;
    }

    // Getters
    public String getGebruikersnaam() {
        return gebruikersnaam;
    }

    public int getGeboortejaar() {
        return geboortejaar;
    }

    public int getAantalGewonnen() {
        return aantalGewonnen;
    }

    public int getAantalGespeeld() {
        return aantalGespeeld;
    }

    public String getKleur() {
        return kleur;
    }

    public int getScore() {
        return score;
    }

    public List<Zetsteen> getZetstenen() {
        return new ArrayList<>(zetstenen);
    }

    public List<Gebouwsteen> getGebouwstenen() {
        return new ArrayList<>(gebouwstenen);
    }

    public List<Bonusfiche> getFiches() {
        return new ArrayList<>(fiches);
    }

    // Setters met validatie
    void setAantalGewonnen(int aantalGewonnen) {
        if (aantalGewonnen < 0) {
            throw new IllegalArgumentException("Aantal gewonnen spellen kan niet negatief zijn");
        }
        this.aantalGewonnen = aantalGewonnen;
    }

    void setAantalGespeeld(int aantalGespeeld) {
        if (aantalGespeeld < 0) {
            throw new IllegalArgumentException("Aantal gespeelde spellen kan niet negatief zijn");
        }
        this.aantalGespeeld = aantalGespeeld;
    }

    public void setKleur(String kleur) {
        if (kleur == null) {
            throw new IllegalArgumentException("Kleur mag niet null zijn");
        }
        if (!BESCHIKBARE_KLEUREN.contains(kleur.toLowerCase())) {
            throw new IllegalArgumentException("Ongeldige kleur. Kies uit: " + BESCHIKBARE_KLEUREN);
        }
        this.kleur = kleur.toLowerCase();
    }

    // Spel gerelateerde methoden
    public void verhoogScore(int punten) {
        if (punten < 0) {
            throw new IllegalArgumentException("Punten kunnen niet negatief zijn");
        }
        this.score += punten;
    }

    public void voegZetsteenToe(Zetsteen zetsteen) {
        if (zetsteen == null) {
            throw new IllegalArgumentException("Zetsteen mag niet null zijn");
        }
        zetstenen.add(zetsteen);
    }
    
    public void setAantalZetstenen(int aantalSpelers) {
        zetstenen.clear();
        int aantalZetstenen = switch (aantalSpelers) {
            case 3 -> 5;
            case 4 -> 4;
            case 5, 6 -> 3;
            default -> throw new IllegalArgumentException("Ongeldig aantal spelers: " + aantalSpelers);
        };

        for (int i = 0; i < aantalZetstenen; i++) {
            zetstenen.add(new Zetsteen(this.kleur, this));
        }
    }

    public void verwijderZetsteen() {
        if (!zetstenen.isEmpty()) {
            zetstenen.remove(zetstenen.size() - 1);
        }
    }

    public boolean heeftZetstenen() {
        return !zetstenen.isEmpty();
    }

    public void voegGebouwsteenToe(Gebouwsteen gebouwsteen) {
        if (gebouwsteen == null) {
            throw new IllegalArgumentException("Gebouwsteen mag niet null zijn");
        }
        this.gebouwstenen.add(gebouwsteen);
    }

    public int getGebouwPositie(String gebouw) {
        return gebouwstenen.stream()
            .filter(g -> g.getKleur().equals(gebouw))
            .findFirst()
            .map(Gebouwsteen::getPositie)
            .orElse(0);
    }
    
    public void voegFicheToe(Bonusfiche fiche) {
        if (fiche == null) {
            throw new IllegalArgumentException("Fiche mag niet null zijn");
        }
        this.fiches.add(fiche);
        
        if (fiche.isStartSpelerFiche()) {
            this.kleur = "startspeler"; // Markeer als startspeler
        }
    }

    public void verhoogAantalGewonnen() {
        this.aantalGewonnen++;
    }

    public void verhoogAantalGespeeld() {
        this.aantalGespeeld++;
    }

    // Static methoden
    public static List<String> getBeschikbareKleuren() {
        return new ArrayList<>(BESCHIKBARE_KLEUREN);
    }

    @Override
    public String toString() {
        return String.format("%s (kleur: %s, score: %d, zetstenen: %d)", 
            gebruikersnaam, kleur, score, zetstenen.size());
    }

    public Spelbord getSpelbord() {
        return this.spelbord;
    }
    public void setStartSpeler(boolean isStartSpeler) {
        this.isStartSpeler = isStartSpeler;
    }


}