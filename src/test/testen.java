//package test;
//
//import domein.Speler;
//import persistentie.SpelerMapper;
//
//public class testen {
//    public static void main(String[] args) {
//        SpelerMapper mapper = new SpelerMapper();
//
//        try {
//            mapper.voegToe(new Speler("Alice", 1990, 0, 0));
//            mapper.voegToe(new Speler("Bob", 1985, 0, 0));
//
//            Speler alice = mapper.geefSpeler("Alice");
//            System.out.println("Speler gevonden: " + alice.getGebruikersnaam());
//
//            Speler onbekend = mapper.geefSpeler("Charlie");
//            if (onbekend == null) {
//                System.out.println("Speler Charlie niet gevonden.");
//            }
//
//            System.out.println("Alle spelers:");
//            for (Speler speler : mapper.getSpelers()) {
//                System.out.println(speler.getGebruikersnaam());
//            }
//        } catch (Exception e) {
//            System.out.println("Fout: " + e.getMessage());
//        }
//    }
//}
//
//

package test;

import domein.Speler;
import persistentie.SpelerMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class testen {

    private SpelerMapper spelerMapper;

    // Dit wordt uitgevoerd vóór elke test om een nieuwe instantie van SpelerMapper aan te maken.
    @BeforeEach
    public void setUp() {
        spelerMapper = new SpelerMapper();  // Zet SpelerMapper klaar voor tests
    }

    // Test het toevoegen van een nieuwe speler
    @Test
    public void testVoegToe() {
        Speler speler = new Speler("janedoe", 1995, 5, 10);
        spelerMapper.voegToe(speler); // Voeg speler toe aan de database

        Speler retrievedSpeler = spelerMapper.geefSpeler("janedoe"); // Verkrijg de speler door gebruikersnaam

        // Verifieer dat de speler correct is toegevoegd
        assertNotNull(retrievedSpeler);
        assertEquals("janedoe", retrievedSpeler.getGebruikersnaam());
        assertEquals(1995, retrievedSpeler.getGeboortejaar());
        assertEquals(5, retrievedSpeler.getAantalGewonnen());
        assertEquals(10, retrievedSpeler.getAantalGespeeld());
    }

    // Test of een speler correct kan worden opgehaald op basis van gebruikersnaam
    @Test
    public void testGeefSpelerNotFound() {
        Speler speler = spelerMapper.geefSpeler("nonexistentuser");
        assertNull(speler); // De speler bestaat niet, dus de methode moet null retourneren
    }

    // Test het ophalen van alle spelers uit de database
    @Test
    public void testGetSpelers() {
        List<Speler> spelers = spelerMapper.getSpelers();
        assertNotNull(spelers);
        assertTrue(spelers.size() > 0); // Verifieer dat er minstens één speler in de database is
    }
}