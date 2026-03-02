package domein;

import java.util.*;
import java.util.stream.Collectors;

public class BeloningRekenen {
    private static final int BELONING_EERSTE_PLAATS = 2;  // 2 gebouwpunten (UC4 DR_BELONINGEN)
    private static final int BELONING_TWEEDE_PLAATS = 1;  // 1 gebouwpunt + fiche

    public void berekenBeloningen(List<Zetsteen> zetstenen, Spelbord spelbord) {
        if (zetstenen == null || zetstenen.isEmpty()) return;

       
        zetstenen.sort(Zetsteen::compareOpWaarde);

       
        if (!zetstenen.isEmpty()) {
            Zetsteen eerste = zetstenen.get(0);
            eerste.getSpeler().verhoogScore(BELONING_EERSTE_PLAATS);
            verplaatsGebouwsteen(eerste, BELONING_EERSTE_PLAATS);
        }

      
        if (zetstenen.size() > 1) {
            Zetsteen tweede = zetstenen.get(1);
            tweede.getSpeler().verhoogScore(BELONING_TWEEDE_PLAATS);
            verplaatsGebouwsteen(tweede, BELONING_TWEEDE_PLAATS);
            geefBonusfiche(tweede, spelbord);
        }
    }

   
    public int bepaalWaardering(int rondeNummer, int positie) {
        return switch (rondeNummer) {
            case 1 -> (positie == 1) ? 2 : 0;  // Waardering A: Alleen 1e plaats
            case 2 -> (positie <= 2) ? 1 : 0;   // Waardering B: Top 2
            case 3 -> (positie <= 3) ? 1 : 0;   // Waardering C: Top 3
            default -> 0;
        };
    }

   
    private void verplaatsGebouwsteen(Zetsteen zetsteen, int plaatsen) {
        Speler speler = zetsteen.getSpeler();
        speler.getGebouwstenen().stream()
            .filter(gs -> gs.getKleur().equals(zetsteen.getGebouw()))
            .findFirst()
            .ifPresent(gs -> gs.setPositie(Math.min(gs.getPositie() + plaatsen, 8)));
    }

    private void geefBonusfiche(Zetsteen zetsteen, Spelbord spelbord) {
        Optional<Bonusfiche> fiche = spelbord.getBonusficheVoorGebouw(zetsteen.getGebouw());
        fiche.ifPresent(f -> {
            zetsteen.getSpeler().voegFicheToe(f);
            spelbord.verwijderBonusfiche(zetsteen.getGebouw(), f);
            
            if (f.isStartSpelerFiche()) {
                zetsteen.getSpeler().setStartSpeler(true);
            }
        });
    }

   
    public List<Speler> rangschikSpelersPerGebouw(List<Speler> spelers, String gebouw) {
        return spelers.stream()
            .sorted(Comparator.comparingInt(s -> -getGebouwPositie(s, gebouw)))
            .collect(Collectors.toList());
    }

    private int getGebouwPositie(Speler speler, String gebouw) {
        return speler.getGebouwstenen().stream()
            .filter(gs -> gs.getKleur().equals(gebouw))
            .findFirst()
            .map(Gebouwsteen::getPositie)
            .orElse(0);
    }
}