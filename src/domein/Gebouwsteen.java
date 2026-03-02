package domein;

import java.util.Objects;

public class Gebouwsteen {
    private String kleur;  
    private int positie;         
    private boolean isActief;    

   
    public static final String[] GELDIGE_GEBOUWTYPES = {
        "blauw", "rood", "bruin", "grijs", "groen", "paars"
    };

    public Gebouwsteen(String kleur) {
        setKleur(kleur);
        this.positie = 1;  
        this.isActief = true;
    }

    
    private void setKleur(String kleur) {
        if (kleur == null) {
            throw new IllegalArgumentException("Kleur mag niet null zijn");
        }
        
        boolean isGeldig = false;
        for (String geldigeKleur : GELDIGE_GEBOUWTYPES) {
            if (geldigeKleur.equalsIgnoreCase(kleur)) {
                isGeldig = true;
                break;
            }
        }
        
        if (!isGeldig) {
            throw new IllegalArgumentException("Ongeldige gebouwsteen kleur: " + kleur);
        }
        
        this.kleur = kleur.toLowerCase();
    }

    // === Gebouwtype functionaliteit ===
    public String getGebouwType() {
        return switch (kleur) {
            case "blauw" -> "paviljoen";
            case "rood" -> "harem";
            case "bruin" -> "arcade";
            case "grijs" -> "woning";
            case "groen" -> "tuin";
            case "paars" -> "toren";
            default -> throw new IllegalStateException("Onbekende kleur: " + kleur);
        };
    }

   
    public void verhoogPositie(int aantal) {
        if (aantal < 0) {
            throw new IllegalArgumentException("Positie kan niet negatief worden");
        }
        this.positie = Math.min(positie + aantal, 8); 
    }

    public void resetPositie() {
        this.positie = 0;
    }

 
    public String getKleur() {
        return kleur;
    }

    public int getPositie() {
        return positie;
    }

    public void setPositie(int positie) {
        if (positie < 0 || positie > 8) {
            throw new IllegalArgumentException("Positie moet tussen 0 en 8 liggen");
        }
        this.positie = positie;
    }

    public boolean isActief() {
        return isActief;
    }

    public void setActief(boolean actief) {
        isActief = actief;
    }

   
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Gebouwsteen that = (Gebouwsteen) o;
        return Objects.equals(kleur, that.kleur);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kleur);
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - positie %d", 
            getGebouwType(), kleur, positie);
    }
}