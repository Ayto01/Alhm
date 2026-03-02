package testen;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import domein.Speler;

class SpelerTest 
{
	private Speler speler;

	@Test
	public void maakSpeler_alleGegevensCorrect_maaktObject() 
	{
		speler = new Speler("avatar", 2003, 4,25);
		Assertions.assertEquals("avatar", speler.getGebruikersnaam());
		Assertions.assertEquals(2003, speler.getGeboortejaar());
		Assertions.assertEquals(4, speler.getAantalGewonnen());
		Assertions.assertEquals(25, speler.getAantalGespeeld());
	}
	
	@Test
	public void maakSpeler_correcteGebruikersnaamGeboortejaar_maaktObject() 
	{
		speler = new Speler("avatar", 2003);
		Assertions.assertEquals("avatar", speler.getGebruikersnaam());
		Assertions.assertEquals(2003, speler.getGeboortejaar());
		Assertions.assertEquals(0, speler.getAantalGewonnen());
		Assertions.assertEquals(0, speler.getAantalGespeeld());
	}

	// DR_SPELER_NIEUW - Valideren van gebruikersnaam en geboortejaar
	@Test
	public void setGebruikersnaam_teKorteNaam_gooitException() {
	
	    Assertions.assertThrows(IllegalArgumentException.class, () -> new Speler("abc", 2000));
	}

	@Test
	public void setGebruikersnaam_alleenSpaties_gooitException() {

		Assertions.assertThrows(IllegalArgumentException.class, () -> new Speler("      ", 2000));
	}

	@Test
	public void setGebruikersnaam_null_gooitException() {
		
	    Assertions.assertThrows(IllegalArgumentException.class, () -> new Speler(null, 2000));
	}

	@Test
	public void setGeboortejaar_teJong_gooitException() {
	   
	    int huidigJaar = java.time.Year.now().getValue();
	    int geboortejaar = huidigJaar - 5;
	    Assertions.assertThrows(IllegalArgumentException.class, () -> new Speler("avatar123", geboortejaar));
	}

	@Test
	public void setGeboortejaar_teOud_gooitException() {
	    // Leeftijd = 101 jaar → te oud
	    int huidigJaar = java.time.Year.now().getValue();
	    int geboortejaar = huidigJaar - 101;
	    Assertions.assertThrows(IllegalArgumentException.class, () -> new Speler("avatar123", geboortejaar));
	}

	@Test
	public void setGeboortejaar_inToekomst_gooitException() {
	    // Geboortejaar ligt in de toekomst
	    int toekomst = java.time.Year.now().getValue() + 1;
	    Assertions.assertThrows(IllegalArgumentException.class, () -> new Speler("avatar123", toekomst));
	}

	
	// DR_SPELER_KLEUREN - Geldige kleuropties en unieke kleuren kieze
	@Test
	public void setKleur_geldigeKleur_steltCorrectIn() {
	    speler = new Speler("avatar123", 2000);
	    speler.setKleur("blauw");
	    Assertions.assertEquals("blauw", speler.getKleur());
	}

	@Test
	public void setKleur_ongeldigeKleur_gooitException() {
	    speler = new Speler("avatar123", 2000);
	    Assertions.assertThrows(IllegalArgumentException.class, () -> speler.setKleur("paars"));
	}

	@Test
	public void getBeschikbareKleuren_geeftZesKleurenTerug() {
	    // verwachte lijst
	    List<String> verwachteKleuren = List.of("blauw", "groen", "wit", "geel", "oranje", "rood");
	    List<String> resultaat = Speler.getBeschikbareKleuren();

	    Assertions.assertEquals(6, resultaat.size());
	    Assertions.assertTrue(resultaat.containsAll(verwachteKleuren));
	}

	
	//DR_SPEL_AANTAL_SPELERS - Aantal spelers voor een geldig spel 
	@Test
	public void setScore_geldigeWaarde_steltJuistCorrectIn() {
	    speler = new Speler("avatar123", 2000);
	    speler.setScore(42);
	    Assertions.assertEquals(42, speler.getScore());
	}

	@Test
	public void verhoogAantalGewonnen_verhoogtMet1() {
	    speler = new Speler("avatar123", 2000);
	    int oudAantal = speler.getAantalGewonnen();
	    speler.verhoogAantalGewonnen();
	    Assertions.assertEquals(oudAantal + 1, speler.getAantalGewonnen());
	}

	@Test
	public void verhoogAantalGespeeld_verhoogtMet1() {
	    speler = new Speler("avatar123", 2000);
	    int oudAantal = speler.getAantalGespeeld();
	    speler.verhoogAantalGespeeld();
	    Assertions.assertEquals(oudAantal + 1, speler.getAantalGespeeld());
	}





}
