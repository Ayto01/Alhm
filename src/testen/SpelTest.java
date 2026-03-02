package testen;

import domein.Spel;
import domein.Speler;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SpelTest {

    private List<Speler> maakSpelers(int aantal) {
        List<Speler> spelers = new ArrayList<>();
        for (int i = 1; i <= aantal; i++) {
            spelers.add(new Speler("speler" + i, 2000));
        }
        return spelers;
    }

    @Test
    void spelAangemaakt_met3Spelers_correctGestart() {
        List<Speler> spelers = maakSpelers(3);
        Spel spel = new Spel(1, spelers);

        for (Speler speler : spelers) {
            assertEquals(5, speler.getZetstenen().size());
            assertEquals(6, speler.getGebouwstenen().size());
            assertNotNull(speler.getKleur());
        }
    }

    @Test
    void spelAangemaakt_met4Spelers_zetstenenAantalCorrect() {
        List<Speler> spelers = maakSpelers(4);
        Spel spel = new Spel(1, spelers);

        for (Speler speler : spelers) {
            assertEquals(4, speler.getZetstenen().size());
        }
    }

    @Test
    void spelAangemaakt_met5Spelers_zetstenenAantalCorrect() {
        List<Speler> spelers = maakSpelers(5);
        Spel spel = new Spel(1, spelers);

        for (Speler speler : spelers) {
            assertEquals(3, speler.getZetstenen().size());
        }
    }

    @Test
    void spelAangemaakt_met2Spelers_gooitException() {
        List<Speler> spelers = maakSpelers(2);
        assertThrows(IllegalArgumentException.class, () -> new Spel(1, spelers));
    }

    @Test
    void speel3Rondes_scoresVerhoogd_enSpelBeëindigd() {
        List<Speler> spelers = maakSpelers(3);
        Spel spel = new Spel(1, spelers);

        int[] oudeScores = spelers.stream().mapToInt(Speler::getScore).toArray();

        spel.speelRonde();
        spel.speelRonde();
        spel.speelRonde(); // daarna wordt spel beëindigd

        for (int i = 0; i < spelers.size(); i++) {
            assertTrue(spelers.get(i).getScore() >= oudeScores[i]);
            assertEquals(1, spelers.get(i).getAantalGespeeld());
        }

        int aantalWinnaars = 0;
        for (Speler s : spelers) {
            if (s.getAantalGewonnen() == 1)
                aantalWinnaars++;
        }
        assertTrue(aantalWinnaars >= 1);
    }
}
