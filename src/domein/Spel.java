package domein;

import java.security.SecureRandom;
import java.util.*;
import java.util.stream.Collectors;
import java.util.Scanner;

public class Spel {
    private final int spelId;
    private final List<Speler> spelers;
    private final List<Dobbelsteen> dobbelstenen;
    private final Spelbord spelbord;
    private int huidigeRonde;
    private Speler startSpeler;
    private static final SecureRandom random = new SecureRandom();
    
    
    // Gebouwkleuren volgens UC2 (DR_SPEL_NIEUW)
    public static final String[] GEBOUW_KLEUREN = {"blauw", "rood", "bruin", "grijs", "groen", "paars"};
    private static final Map<String, String> GEBOUW_NAMEN = Map.of(
        "blauw", "paviljoen",
        "rood", "harem",
        "bruin", "arcade",
        "grijs", "woning",
        "groen", "tuin",
        "paars", "toren"
    );

    public Spel(int spelId, List<Speler> spelers) {
        controleerAantalSpelers(spelers.size());
        this.spelId = spelId;
        this.spelers = new ArrayList<>(spelers);
        this.dobbelstenen = new ArrayList<>();
        this.spelbord = new Spelbord();
        this.huidigeRonde = 0;
        
        initialiseerSpel();
        kiesStartSpeler();
    }

    private void controleerAantalSpelers(int aantal) {
        if (aantal < 3 || aantal > 6) {
            throw new IllegalArgumentException("Aantal spelers moet tussen 3 en 6 liggen (UC2 DR_SPEL_AANTAL_SPELERS)");
        }
    }

    private void initialiseerSpel() {
        // Init dobbelstenen (8 stuks met gebouwkleuren) - UC2 DR_SPEL_NIEUW
    	for (int i = 0; i < 8; i++) {
    	    dobbelstenen.add(new Dobbelsteen(GEBOUW_KLEUREN[i % GEBOUW_KLEUREN.length]));
    	}

        // Init spelers (zetstenen en gebouwstenen) - UC2 DR_SPEL_NIEUW
        spelers.forEach(speler -> {
            speler.setAantalZetstenen(bepaalAantalZetstenen(spelers.size()));
            for (String gebouw : GEBOUW_KLEUREN) {
                speler.voegGebouwsteenToe(new Gebouwsteen(gebouw));
            }
        });
    }

    private void kiesStartSpeler() {
        this.startSpeler = spelers.get(random.nextInt(spelers.size()));
    }

    

    public void startNieuwSpel() {
        System.out.println("=== NIEUW SPEL GESTART ===");
        System.out.printf("Startspeler: %s%n", startSpeler.getGebruikersnaam());
        toonSpelerInfo();
    }

   
    public void speelSpel() {
        startNieuwSpel();
        
        while (!isSpelBeeindigd()) {
            speelRonde();
        }
        
        eindigSpel();
    }

    public void speelRonde() {
    	 huidigeRonde++; 
    	    System.out.printf("%n=== Ronde %d ===%n", huidigeRonde);
        
      
        plaatsFiches();
        spelbord.toonBordStatus();
        
        Ronde ronde = new Ronde(spelers);
        ronde.start(startSpeler);
        
     
        Speler huidigeSpeler;
        while ((huidigeSpeler = ronde.geefVolgendeSpeler()) != null) {
            speelBeurt(huidigeSpeler);
        }
        
        
        berekenRondePunten();
        resetVoorNieuweRonde();
        
       
        this.startSpeler = bepaalNieuweStartSpeler();
    }

   
    private void plaatsFiches() {
        if (huidigeRonde == 3) {
            
            plaatsBonusFiche(willekeurigGebouw(), new Bonusfiche(random.nextInt(3) + 1));
        } else {
           
            String startGebouw = willekeurigGebouw();
            plaatsStartSpelerFiche(startGebouw);
            
            for (String gebouw : GEBOUW_KLEUREN) {
                if (!gebouw.equals(startGebouw)) {
                    plaatsBonusFiche(gebouw, new Bonusfiche(random.nextInt(3) + 1));
                }
            }
        }
    }

   
    private void speelBeurt(Speler speler) {
        System.out.printf("%n%s is aan de beurt%n", speler.getGebruikersnaam());
        
        List<Dobbelsteen> actieveDobbelstenen = new ArrayList<>(dobbelstenen);
        List<Dobbelsteen> opzijGelegd = new ArrayList<>();
        int worpNummer = 0;
        
        while (worpNummer < 3) {
            worpNummer++;
            rolDobbelstenen(actieveDobbelstenen);
            toonWorpResultaat(worpNummer, actieveDobbelstenen);
            
            if (worpNummer < 3) {
                System.out.println("Kies een gebouwtype om dobbelstenen opzij te leggen (of 'stop'):");
                String keuze = new Scanner(System.in).nextLine().trim();
                
                if (keuze.equalsIgnoreCase("stop")) {
                    break;
                }
                
                // Selecteer dobbelstenen voor opzij leggen
                List<Dobbelsteen> geselecteerd = actieveDobbelstenen.stream()
                    .filter(d -> d.getGebouwType().equalsIgnoreCase(keuze))
                    .peek(d -> d.setOpzijGelegd(true))
                    .collect(Collectors.toList());
                
                if (geselecteerd.isEmpty()) {
                    System.out.println("Geen dobbelstenen van dit type gevonden!");
                    worpNummer--; 
                    continue;
                }
                
                opzijGelegd.addAll(geselecteerd);
                actieveDobbelstenen.removeAll(geselecteerd);
            }
        }
        
       
        String gekozenGebouw = kiesGebouw(actieveDobbelstenen);
        plaatsZetsteen(speler, gekozenGebouw, worpNummer, actieveDobbelstenen);
        
       
        dobbelstenen.forEach(d -> d.setOpzijGelegd(false));
    }
    

    
    
    private Speler bepaalNieuweStartSpeler() {
       
        for (Speler speler : spelers) {
            if (speler.getFiches().stream().anyMatch(Bonusfiche::isStartSpelerFiche)) {
                return speler;
            }
        }
       
        return startSpeler;
    }


    private void plaatsBonusFiche(String gebouw, Bonusfiche fiche) {
        if (fiche == null || gebouw == null) {
            throw new IllegalArgumentException("Gebouw en fiche mogen niet null zijn");
        }
        spelbord.plaatsBonusFiche(gebouw, fiche);
    }

    private void plaatsStartSpelerFiche(String gebouw) {
        if (gebouw == null) {
            throw new IllegalArgumentException("Gebouw mag niet null zijn");
        }
        spelbord.plaatsStartSpelerFiche(gebouw);
    }

    private void rolDobbelstenen(List<Dobbelsteen> teRollenen) {
        teRollenen.stream()
            .filter(d -> !d.isOpzijGelegd())
            .forEach(Dobbelsteen::rol);
        
        System.out.println("Dobbelstenen gerold:");
        teRollenen.forEach(System.out::println);
    }

    private void toonWorpResultaat(int worpNummer, List<Dobbelsteen> dobbelstenen) {
        System.out.printf("%nWorp %d resultaat:%n", worpNummer);
        
        Map<String, Long> telling = dobbelstenen.stream()
            .filter(d -> !d.isOpzijGelegd())
            .collect(Collectors.groupingBy(
                Dobbelsteen::getGebouwType,
                Collectors.counting()
            ));
        
        telling.forEach((gebouw, aantal) -> 
            System.out.printf("- %s: %d dobbelstenen%n", gebouw, aantal)
        );
    }




    private String kiesGebouw(List<Dobbelsteen> dobbelstenen) {
        System.out.println("Kies een gebouwtype voor je zetsteen:");
        
        dobbelstenen.stream()
            .filter(d -> !d.isOpzijGelegd())
            .collect(Collectors.groupingBy(
                Dobbelsteen::getKleur,
                Collectors.counting()
            ))
            .forEach((kleur, aantal) -> 
                System.out.printf("- %s: %d stenen%n", 
                    GEBOUW_NAMEN.get(kleur), aantal)
            );
        
        Scanner scanner = new Scanner(System.in);
        String keuze = scanner.nextLine().trim().toLowerCase();
        
        return GEBOUW_NAMEN.entrySet().stream()
            .filter(e -> e.getValue().equalsIgnoreCase(keuze))
            .map(Map.Entry::getKey)
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Ongeldig gebouwtype"));
    }

  

    private void berekenRondePunten() {
        // Deel 1: Directe beloningen voor zetstenen
        for (String gebouw : GEBOUW_KLEUREN) {
            List<Zetsteen> zetstenen = spelbord.getZetstenenVoorGebouw(gebouw)
                .stream()
                .sorted(Zetsteen::compareOpWaarde)
                .collect(Collectors.toList());

            if (!zetstenen.isEmpty()) {
                // Eerste plaats: 2 punten
                zetstenen.get(0).getSpeler().verhoogScore(2);
                verplaatsGebouwsteen(zetstenen.get(0), 2);
                
                // Tweede plaats: 1 punt + fiche
                if (zetstenen.size() > 1) {
                    zetstenen.get(1).getSpeler().verhoogScore(1);
                    verplaatsGebouwsteen(zetstenen.get(1), 1);
                    geefBonusfiche(zetstenen.get(1), gebouw); // Zie nieuwe methode hierboven
                }
            }
        }

        // Deel 2: Waarderingspunten (A/B/C per ronde)
        int aantalTeBelonen = bepaalAantalTeBelonenSpelers(); // 1/2/3 voor ronde 1/2/3
        for (String gebouw : GEBOUW_KLEUREN) {
            List<Speler> rangschikking = rangschikSpelersPerGebouw(gebouw);
            for (int i = 0; i < Math.min(aantalTeBelonen, rangschikking.size()); i++) {
                rangschikking.get(i).verhoogScore(1); // +1 punt per positie
            }
        }
    }
    private void geefBonusfiche(Zetsteen zetsteen, String gebouw) {
        Optional<Bonusfiche> fiche = spelbord.getBonusficheVoorGebouw(gebouw);
        fiche.ifPresent(f -> {
            zetsteen.getSpeler().voegFicheToe(f);
            if (f.isStartSpelerFiche()) {
                zetsteen.getSpeler().setStartSpeler(true);
            }
            spelbord.verwijderBonusfiche(gebouw, f);
        });
    }

    

    private void plaatsZetsteen(Speler speler, String gekozenGebouw, int worpNummer, List<Dobbelsteen> dobbelstenen) {
        long aantal = dobbelstenen.stream()
            .filter(d -> d.getKleur().equals(gekozenGebouw))
            .count();

        Zetsteen zetsteen = new Zetsteen(speler.getKleur(), speler);
        zetsteen.plaatsZetsteen(gekozenGebouw, worpNummer, (int) aantal, spelbord);
        speler.verwijderZetsteen();
    }

    private void verplaatsGebouwsteen(Zetsteen zetsteen, int plaatsen) {
        zetsteen.getSpeler().getGebouwstenen().stream()
            .filter(gs -> gs.getKleur().equals(zetsteen.getGebouw()))
            .findFirst()
            .ifPresent(gs -> {
                // Zorg dat dit positieve getallen geeft:
                gs.setPositie(Math.min(gs.getPositie() + plaatsen, 8));
                System.out.println("" + zetsteen.getSpeler().getGebruikersnaam() + 
                    " gebouw " + zetsteen.getGebouw() + 
                    " nu op positie " + gs.getPositie());
            });
    }

    private List<Speler> rangschikSpelersPerGebouw(String gebouw) {
        return spelers.stream()
            .filter(s -> s.getGebouwPositie(gebouw) > 0) // <-- Voeg deze filter toe!
            .sorted(Comparator.comparingInt(s -> -s.getGebouwPositie(gebouw)))
            .collect(Collectors.toList());
    }

    private int bepaalAantalTeBelonenSpelers() {
        return switch (huidigeRonde) {
            case 1 -> 1; // Waardering A
            case 2 -> 2; // Waardering B
            case 3 -> 3; // Waardering C
            default -> 0;
        };
    }

    private void resetVoorNieuweRonde() {
        spelbord.resetVoorNieuweRonde(); // Verwijder zetstenen van bord
        spelers.forEach(speler -> 
            speler.setAantalZetstenen(bepaalAantalZetstenen(spelers.size()))
        ); // Reset zetstenen per speler
    }
    private void eindigSpel() {
        spelers.forEach(Speler::verhoogAantalGespeeld);
        
        int hoogsteScore = spelers.stream()
            .mapToInt(Speler::getScore)
            .max()
            .orElse(0);

        spelers.stream()
            .filter(s -> s.getScore() == hoogsteScore)
            .forEach(Speler::verhoogAantalGewonnen);

        toonEindresultaat();
    }

 

    public boolean isSpelBeeindigd() {
        return huidigeRonde >= 3;
    }

    public int getHuidigeRonde() {
        return huidigeRonde;
    }

    public Speler getStartSpeler() {
        return startSpeler;
    }

    public List<Speler> getSpelers() {
        return Collections.unmodifiableList(spelers);
    }

    // === Private Helpers ===

    private int bepaalAantalZetstenen(int aantalSpelers) {
        return switch (aantalSpelers) {
            case 3 -> 5;
            case 4 -> 4;
            case 5, 6 -> 3;
            default -> throw new IllegalArgumentException();
        };
    }

    private String willekeurigGebouw() {
        return GEBOUW_KLEUREN[random.nextInt(GEBOUW_KLEUREN.length)];
    }

    private void toonSpelerInfo() {
        System.out.println("\nSpelers:");
        spelers.forEach(s -> System.out.printf("- %s (kleur: %s, zetstenen: %d)%n",
            s.getGebruikersnaam(), s.getKleur(), s.getZetstenen().size()));
    }

    private void toonEindresultaat() {
        System.out.println("\n=== EINDRESULTAAT ===");
        spelers.stream()
            .sorted(Comparator.comparingInt(Speler::getScore).reversed())
            .forEach(s -> System.out.printf("%s: %d punten%n", 
                s.getGebruikersnaam(), s.getScore()));
        
        int hoogsteScore = spelers.stream()
            .mapToInt(Speler::getScore)
            .max()
            .orElse(0);
        
        List<Speler> winnaars = spelers.stream()
            .filter(s -> s.getScore() == hoogsteScore)
            .toList();
        
        if (winnaars.size() == 1) {
            System.out.printf("Winnaar: %s!%n", winnaars.get(0).getGebruikersnaam());
        } else {
            System.out.print("Gelijkspel tussen: ");
            winnaars.forEach(w -> System.out.print(w.getGebruikersnaam() + " "));
            System.out.println();
        }
    }
    

}