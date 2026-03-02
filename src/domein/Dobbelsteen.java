package domein;

import java.security.SecureRandom;
import java.util.Map;
import java.util.Objects;

public class Dobbelsteen {
    private final String kleur;       
    private int waarde;             
    private boolean isOpzijGelegd;   
    private static final SecureRandom random = new SecureRandom();

 
    private static final Map<String, String> GEBOUW_TYPES = Map.of(
        "blauw", "paviljoen",
        "rood", "harem",
        "bruin", "arcade",
        "grijs", "woning",
        "groen", "tuin",
        "paars", "toren"
    );

    public Dobbelsteen(String kleur) {
        if (!GEBOUW_TYPES.containsKey(kleur)) {
            throw new IllegalArgumentException("Ongeldige dobbelsteenkleur: " + kleur);
        }
        this.kleur = kleur;
        this.waarde = 0;  
        this.isOpzijGelegd = false;
    }

  
    public int rol() {
        if (!isOpzijGelegd) {
            this.waarde = random.nextInt(6) + 1; // Waarde tussen 1-6
        }
        return this.waarde;
    }

  
    public String getGebouwType() {
        return GEBOUW_TYPES.get(kleur);
    }

    public void setOpzijGelegd(boolean opzijGelegd) {
        this.isOpzijGelegd = opzijGelegd;
    }

 
    public boolean kanSelecterenVoor(String gebouwType) {
        return !isOpzijGelegd && getGebouwType().equals(gebouwType);
    }

    // --- Getters ---
    public String getKleur() {
        return kleur;
    }

    public int getWaarde() {
        return waarde;
    }

    public boolean isOpzijGelegd() {
        return isOpzijGelegd;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dobbelsteen that = (Dobbelsteen) o;
        return Objects.equals(kleur, that.kleur);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kleur);
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - waarde %d", 
            getGebouwType(), 
            kleur, 
            waarde);
    }
}