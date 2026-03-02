package cui;

import domein.DomeinController;
import domein.Spel;
import exceptions.GebruikersnaamInGebruikException;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;
import SpelerDTO.SpelerDTO;

public class AlhambraApp {
    private final DomeinController dc;
    private final Scanner scan = new Scanner(System.in);

    public AlhambraApp(DomeinController dc) {
        this.dc = dc;
    }

    public void start() {
        System.out.println("=== WELKOM BIJ ALHAMBRA ===");
        toonHoofdmenu();
    }

    private void toonHoofdmenu() {
        String[] menuOpties = {
            "1. Registreer nieuwe speler",
            "2. Start nieuw spel", 
            "3. Toon scorebord",
            "4. Afsluiten"
        };

        int keuze;
        do {
            System.out.println("\n=== HOOFDMENU ===");
            for (String optie : menuOpties) {
                System.out.println(optie);
            }
            
            keuze = vraagNumeriekeInput("Keuze: ", 1, 4);
            
            switch (keuze) {
                case 1 -> registreerNieuweSpeler();
                case 2 -> startNieuwSpel();
                case 3 -> toonScorebord();
                case 4 -> System.out.println("Bedankt voor het spelen!");
                default -> System.out.println("Ongeldige keuze!");
            }
        } while (keuze != 4);
    }

    private void registreerNieuweSpeler() {
        System.out.println("\n--- NIEUWE SPELER ---");
        String naam = vraagInput(
            "Gebruikersnaam (min. 6 letters): ",
            s -> s.length() >= 6,
            "Naam moet minstens 6 letters hebben"
        );

        int geboortejaar = vraagNumeriekeInput(
            "Geboortejaar: ",
            Year.now().getValue() - 100,
            Year.now().getValue() - 6
        );

        try {
            dc.registreerSpeler(naam, geboortejaar);
            System.out.println("Speler succesvol geregistreerd!");
        } catch (GebruikersnaamInGebruikException e) {
            System.out.println("Fout: " + e.getMessage());
        }
    }

    private void startNieuwSpel() {
    	
        List<SpelerDTO> beschikbareSpelers = dc.getSpelerDTOs();
        
        if (beschikbareSpelers.size() < 3) {
            System.out.println("Minimaal 3 spelers nodig!");
            return;
        }

        List<SpelerDTO> geselecteerdeSpelers = new ArrayList<>();
        List<String> beschikbareKleuren = new ArrayList<>(List.of(
            "blauw", "rood", "groen", "geel", "oranje"));

        // Spelerselectie
        while (geselecteerdeSpelers.size() < 6) {
            System.out.println("\n=== SPELERSELECTIE ===");
            toonBeschikbareSpelers(beschikbareSpelers, geselecteerdeSpelers);
            toonBeschikbareKleuren(beschikbareKleuren);

            String input = vraagInput(
                "Voer naam in of 'start' om te beginnen: ",
                s -> !s.isBlank(),
                "Ongeldige invoer"
            );

            if (input.equalsIgnoreCase("start")) {
                if (geselecteerdeSpelers.size() >= 3) break;
                System.out.println("Minimaal 3 spelers nodig!");
                continue;
            }

            SpelerDTO geselecteerd = vindSpeler(beschikbareSpelers, input);
            if (geselecteerd == null) {
                System.out.println("Speler niet gevonden!");
                continue;
            }

            String kleur = vraagKleur(beschikbareKleuren);
            geselecteerdeSpelers.add(
                new SpelerDTO(
                    geselecteerd.gebruikersnaam(),
                    geselecteerd.geboortejaar(),
                    kleur,
                    geselecteerd.aantalGewonnen(),
                    geselecteerd.aantalGespeeld(),
                    0, 0, 0
                )
            );
            beschikbareKleuren.remove(kleur);
        }

        dc.startNieuwSpel(geselecteerdeSpelers);
        startSpelLoop();
    }

    private void startSpelLoop() {
        Spel spel = dc.getHuidigSpel();
        spel.startNieuwSpel();
        
        while (!spel.isSpelBeeindigd()) {
            System.out.println("\n=== RONDE " + spel.getHuidigeRonde() + " ===");
            spel.speelRonde();
            toonTussenstand();
        }
        
        toonEindresultaat();
    }

    private void toonTussenstand() {
        System.out.println("\n=== TUSSENSTAND ===");
        dc.getSpelerDTOs().stream()
            .sorted((s1, s2) -> Integer.compare(s2.score(), s1.score()))
            .forEach(s -> System.out.printf("%s: %d punten%n", 
                s.gebruikersnaam(), s.score()));
    }

    private void toonEindresultaat() {
        List<SpelerDTO> spelers = dc.getSpelerDTOs();
        spelers.sort((s1, s2) -> Integer.compare(s2.score(), s1.score()));
        
        System.out.println("\n=== EINDRESULTAAT ===");
        spelers.forEach(s -> System.out.printf("%s: %d punten%n", 
            s.gebruikersnaam(), s.score()));
        
        int hoogsteScore = spelers.get(0).score();
        List<SpelerDTO> winnaars = spelers.stream()
            .filter(s -> s.score() == hoogsteScore)
            .toList();
        
        if (winnaars.size() == 1) {
            System.out.printf("Winnaar: %s!%n", winnaars.get(0).gebruikersnaam());
        } else {
            System.out.print("Gelijkspel tussen: ");
            winnaars.forEach(w -> System.out.print(w.gebruikersnaam() + " "));
            System.out.println();
        }
    }

    private void toonScorebord() {
        System.out.println("\n=== SCOREBORD ===");
        dc.getSpelerDTOs().stream()
            .sorted((s1, s2) -> {
                int vergelijk = Integer.compare(s2.aantalGewonnen(), s1.aantalGewonnen());
                if (vergelijk == 0) {
                    return Integer.compare(s2.aantalGespeeld(), s1.aantalGespeeld());
                }
                return vergelijk;
            })
            .forEach(s -> System.out.printf(
                "%s: %d/%d gewonnen/gespeeld%n",
                s.gebruikersnaam(), s.aantalGewonnen(), s.aantalGespeeld()));
    }

   
    private int vraagNumeriekeInput(String prompt, int min, int max) {
        while (true) {
            try {
                System.out.print(prompt);
                int input = Integer.parseInt(scan.nextLine());
                if (input >= min && input <= max) return input;
                System.out.printf("Voer een getal tussen %d en %d in%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("Ongeldige invoer!");
            }
        }
    }

    private String vraagInput(String prompt, Predicate<String> validator, String foutmelding) {
        while (true) {
            System.out.print(prompt);
            String input = scan.nextLine().trim();
            if (validator.test(input)) return input;
            System.out.println(foutmelding);
        }
    }

    private void toonBeschikbareSpelers(List<SpelerDTO> alleSpelers, List<SpelerDTO> geselecteerd) {
        System.out.println("Beschikbare spelers:");
        alleSpelers.stream()
            .filter(speler -> !geselecteerd.contains(speler))
            .forEach(speler -> System.out.printf("- %s (%d jaar)%n", 
                speler.gebruikersnaam(), 
                Year.now().getValue() - speler.geboortejaar()));
    }

    private void toonBeschikbareKleuren(List<String> kleuren) {
        System.out.println("\nBeschikbare kleuren:");
        kleuren.forEach(System.out::println);
    }

    private SpelerDTO vindSpeler(List<SpelerDTO> spelers, String naam) {
        return spelers.stream()
            .filter(s -> s.gebruikersnaam().equalsIgnoreCase(naam))
            .findFirst()
            .orElse(null);
    }

    private String vraagKleur(List<String> beschikbareKleuren) {
        return vraagInput(
            "Kies een kleur: ",
            beschikbareKleuren::contains,
            "Kies een beschikbare kleur uit de lijst"
        );
    }
}