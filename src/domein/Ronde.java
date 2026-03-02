package domein;

import java.util.ArrayList;
import java.util.List;

public class Ronde {
    private final List<Speler> spelers;
    private final List<Speler> volgorde;
    private int huidigeBeurtIndex;
    private Speler startSpeler;
    private boolean isGestart;

    public Ronde(List<Speler> spelers) {
        if (spelers == null || spelers.size() < 3) {
            throw new IllegalArgumentException("Minimaal 3 spelers vereist");
        }
        this.spelers = new ArrayList<>(spelers);
        this.volgorde = new ArrayList<>();
        this.huidigeBeurtIndex = 0;
        this.isGestart = false;
    }

    public void start(Speler startSpeler) {
        if (startSpeler == null || !spelers.contains(startSpeler)) {
            throw new IllegalArgumentException("Ongeldige startspeler");
        }
        this.startSpeler = startSpeler;
        bepaalBeurtVolgorde();
        this.isGestart = true;
    }


    private void bepaalBeurtVolgorde() {
        volgorde.clear();
        
        // Begin bij de startspeler, dan de rest in initiële volgorde
        int startIndex = spelers.indexOf(startSpeler);
        for (int i = 0; i < spelers.size(); i++) {
            volgorde.add(spelers.get((startIndex + i) % spelers.size()));
        }
        
        this.huidigeBeurtIndex = 0;
    }

   
    public Speler geefVolgendeSpeler() {
        if (!isGestart) {
            throw new IllegalStateException("Ronde is nog niet gestart");
        }

        // Skip spelers zonder zetstenen
        while (huidigeBeurtIndex < volgorde.size()) {
            Speler volgende = volgorde.get(huidigeBeurtIndex);
            huidigeBeurtIndex++;
            
            if (volgende.heeftZetstenen()) {
                return volgende;
            }
        }

        return null;
    }

   
    public void resetBeurten() {
        this.huidigeBeurtIndex = 0;
    }

   
    public boolean isAfgelopen() {
        return spelers.stream().noneMatch(Speler::heeftZetstenen);
    }

   
    public Speler getStartSpeler() {
        return startSpeler;
    }

    public List<Speler> getVolgorde() {
        return new ArrayList<>(volgorde);
    }

    public boolean isGestart() {
        return isGestart;
    }

    @Override
    public String toString() {
        return String.format("Ronde [startSpeler=%s, volgorde=%s]", 
            startSpeler != null ? startSpeler.getGebruikersnaam() : "null",
            volgorde);
    }
}