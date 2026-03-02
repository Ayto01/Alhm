package domein;

import java.util.Arrays;
import java.util.Objects;

public class Zetsteen {
    private final String kleur;      // Kleur van de speler (bv. "blauw")
    private final Speler speler;     // Eigenaar van de zetsteen
    private String gebouw;           // Gebouw waar de steen geplaatst is (bv. "rood")
    private int worpNummer;          // 1, 2 of 3 (volgens UC5)
    private int aantalGebouw;        // Aantal dobbelstenen van dit gebouw
    private int rij;                 // Rij op het bord (1-8)
    private int kolom;               // Kolom (0=links, 1=midden, 2=rechts)

 
    public Zetsteen(String kleur, Speler speler) {
        if (kleur == null || !Speler.BESCHIKBARE_KLEUREN.contains(kleur)) {
            throw new IllegalArgumentException("Ongeldige spelerskleur");
        }
        if (speler == null) {
            throw new IllegalArgumentException("Speler mag niet null zijn");
        }
        this.kleur = kleur;
        this.speler = speler;
        this.gebouw = null;
        this.worpNummer = 0;
        this.aantalGebouw = 0;
        this.rij = 0;
        this.kolom = -1;
    }

   
    public void plaatsZetsteen(String gebouw, int worpNummer, int aantalGebouw, Spelbord spelbord) {
      
        
        this.gebouw = gebouw;
        this.worpNummer = worpNummer;
        this.aantalGebouw = aantalGebouw;
        this.kolom = worpNummer - 1; // 0=links, 1=midden, 2=rechts
        
       
        this.rij = aantalGebouw;
        
        
        while (this.rij >= 1 && !spelbord.isPlaatsVrij(gebouw, this.rij, this.kolom)) {
            this.rij--;
        }
        
       
        if (this.rij < 1) {
            for (int altKolom = 0; altKolom < 3; altKolom++) {
                if (altKolom == this.kolom) continue;
                
                this.rij = aantalGebouw;
                while (this.rij >= 1 && !spelbord.isPlaatsVrij(gebouw, this.rij, altKolom)) {
                    this.rij--;
                }
                
                if (this.rij >= 1) {
                    this.kolom = altKolom;
                    break;
                }
            }
        }
        
        if (this.rij < 1) {
            throw new IllegalStateException("Geen vrije positie gevonden voor zetsteen");
        }
        
        spelbord.plaatsZetsteen(this);
    }


    public String getKleur() {
        return kleur;
    }
    
    public void setRij(int rij) {
        if (rij < 1 || rij > 8) {
            throw new IllegalArgumentException("Rij moet tussen 1 en 8 liggen");
        }
        this.rij = rij;
    }

    public Speler getSpeler() {
        return speler;
    }

    public String getGebouw() {
        return gebouw;
    }

    public int getWorpNummer() {
        return worpNummer;
    }

    public int getAantalGebouw() {
        return aantalGebouw;
    }

    public int getRij() {
        return rij;
    }

    public int getKolom() {
        return kolom;
    }

  
    public boolean isGeldigVoorPunten() {
        return gebouw != null && aantalGebouw >= 1;
    }

   
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Zetsteen zetsteen = (Zetsteen) o;
        return Objects.equals(kleur, zetsteen.kleur) && 
               Objects.equals(speler, zetsteen.speler);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kleur, speler);
    }

    @Override
    public String toString() {
        return String.format("%s-steen [%s] op %s (Rij %d, Kolom %d, Worp %d, Aantal %d)",
                kleur, 
                speler.getGebruikersnaam(), 
                gebouw, 
                rij, 
                kolom + 1, // Toon kolom als 1-3 i.p.v. 0-2
                worpNummer, 
                aantalGebouw);
    }


    public static int compareOpWaarde(Zetsteen z1, Zetsteen z2) {
        return Integer.compare(z2.getAantalGebouw(), z1.getAantalGebouw());
    }
}