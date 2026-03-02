package domein;

import java.util.*;
import java.util.stream.Collectors;

public class Spelbord {
    private final Map<String, List<Bonusfiche>> bonusfichesPerGebouw;
    private final Map<String, List<Zetsteen>> zetstenenPerGebouw;
    private Bonusfiche startSpelerFiche;
    private String startSpelerLocatie;
    private Set<Bonusfiche> bonusfiches;

    private static final String[] GEBOUW_KLEUREN = {"blauw", "rood", "bruin", "grijs", "groen", "paars"};

    public Spelbord() {
        this.bonusfichesPerGebouw = new HashMap<>();
        this.zetstenenPerGebouw = new HashMap<>();

        Arrays.stream(GEBOUW_KLEUREN).forEach(gebouw -> {
            bonusfichesPerGebouw.put(gebouw, new ArrayList<>());
            zetstenenPerGebouw.put(gebouw, new ArrayList<>());
        });
    }


    public void plaatsStartSpelerFiche(String gebouw) {
        if (!Arrays.asList(GEBOUW_KLEUREN).contains(gebouw)) {
            throw new IllegalArgumentException("Ongeldig gebouw: " + gebouw);
        }
        this.startSpelerFiche = Bonusfiche.maakStartSpelerFiche();
        this.startSpelerLocatie = gebouw;
        bonusfichesPerGebouw.get(gebouw).add(startSpelerFiche);
    }

    public void plaatsBonusFiche(String gebouw, Bonusfiche fiche) {
        if (fiche == null || !Arrays.asList(GEBOUW_KLEUREN).contains(gebouw)) {
            throw new IllegalArgumentException("Ongeldige input");
        }
        bonusfichesPerGebouw.get(gebouw).add(fiche);
    }

 
   
    public Bonusfiche neemBonusfiche(String gebouw) {
        List<Bonusfiche> fiches = bonusfichesPerGebouw.get(gebouw);
        if (!fiches.isEmpty()) {
            Bonusfiche fiche = fiches.remove(0);
            System.out.println("Fiche " + fiche.getWaarde() + 
                " gegeven voor " + gebouw); 
            return fiche;
        }
        return null;
    }


    public boolean isPlaatsVrij(String gebouw, int rij, int kolom) {
        return zetstenenPerGebouw.get(gebouw).stream()
            .noneMatch(z -> z.getRij() == rij && z.getKolom() == kolom);
    }

    public List<Zetsteen> getZetstenenVoorGebouw(String gebouw) {
        return zetstenenPerGebouw.get(gebouw).stream()
            .sorted(Zetsteen::compareOpWaarde)
            .collect(Collectors.toList());
    }


    public Optional<Bonusfiche> getBonusficheVoorGebouw(String gebouw) {
        List<Bonusfiche> fiches = bonusfichesPerGebouw.get(gebouw);
        return fiches.isEmpty() ? Optional.empty() : Optional.of(fiches.get(0));
    }


    public void resetVoorNieuweRonde() {

        zetstenenPerGebouw.values().forEach(List::clear);
        
       
        bonusfichesPerGebouw.values().forEach(fiches -> {
            fiches.removeIf(fiche -> !fiche.isStartSpelerFiche());
        });
    }

 

    public String getStartSpelerLocatie() {
        return startSpelerLocatie;
    }

    public Map<String, List<Bonusfiche>> getBonusfiches() {
        return Collections.unmodifiableMap(bonusfichesPerGebouw);
    }

    public Map<String, List<Zetsteen>> getZetstenen() {
        return Collections.unmodifiableMap(zetstenenPerGebouw);
    }


    public void toonBordStatus() {
        System.out.println("\n=== SPELBORD STATUS ===");
        System.out.println("Startspelerfiche: " + 
            (startSpelerFiche != null ? startSpelerLocatie : "Niet geplaatst"));

        Arrays.stream(GEBOUW_KLEUREN).forEach(gebouw -> {
            System.out.printf("\n%s (%s):", gebouw, getGebouwNaam(gebouw));
            
           
            List<Bonusfiche> fiches = bonusfichesPerGebouw.get(gebouw);
            if (!fiches.isEmpty()) {
                System.out.print("\n  Fiches: ");
                fiches.forEach(fiche -> {
                    if (fiche.isStartSpelerFiche()) {
                        System.out.print("[START] ");
                    } else {
                        System.out.printf("[%d] ", fiche.getWaarde());
                    }
                });
            }

         
            List<Zetsteen> zetstenen = zetstenenPerGebouw.get(gebouw);
            if (!zetstenen.isEmpty()) {
                System.out.print("\n  Zetstenen: ");
                zetstenen.forEach(z -> System.out.printf("%s ", z.getSpeler().getGebruikersnaam()));
            }
        });
        System.out.println("\n======================");
    }
    public void plaatsZetsteen(Zetsteen zetsteen) {
        Objects.requireNonNull(zetsteen, "Zetsteen mag niet null zijn");
        String gebouw = zetsteen.getGebouw();
        
        if (!zetstenenPerGebouw.containsKey(gebouw)) {
            throw new IllegalArgumentException("Ongeldig gebouw: " + gebouw);
        }

        int kolom = zetsteen.getKolom();
        int rij = findVrijeRij(gebouw, kolom, zetsteen.getRij());
        
        zetsteen.setRij(rij); 
        zetstenenPerGebouw.get(gebouw).add(zetsteen);
        
        System.out.printf("Plaatsing: %s op %s (R%d,K%d)%n",
            zetsteen.getSpeler().getGebruikersnaam(), gebouw, rij, kolom);
    }

    private int findVrijeRij(String gebouw, int kolom, int gewensteRij) {
       
        if (zetstenenPerGebouw.get(gebouw).stream()
            .noneMatch(z -> z.getRij() == gewensteRij && z.getKolom() == kolom)) {
            return gewensteRij;
        }
        
       
        for (int r = 1; r <= 8; r++) {
            final int currentRow = r;  
            if (zetstenenPerGebouw.get(gebouw).stream()
                .noneMatch(z -> z.getRij() == currentRow && z.getKolom() == kolom)) {
                return currentRow;
            }
        }
        throw new IllegalStateException("Geen vrije posities in kolom " + kolom);
    }

    public void verwijderBonusfiche(String gebouw, Bonusfiche fiche) {
        if (fiche == null || gebouw == null) return;
        bonusfichesPerGebouw.get(gebouw).remove(fiche);
        
        if (fiche.isStartSpelerFiche()) {
            this.startSpelerFiche = null;
            this.startSpelerLocatie = null;
        }
    }
	
	public static String getGebouwNaam(String kleur) {
	    return switch (kleur) {
	        case "blauw" -> "paviljoen";
	        case "rood" -> "harem";
	        case "bruin" -> "arcade";
	        case "grijs" -> "woning";
	        case "groen" -> "tuin";
	        case "paars" -> "toren";
	        default -> kleur;
	    };
	}
}