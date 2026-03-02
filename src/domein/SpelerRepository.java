package domein;

import java.util.List;

import exceptions.GebruikersnaamInGebruikException;
import persistentie.SpelerMapper;

public class SpelerRepository {

    private final SpelerMapper mapper;

    public SpelerRepository() 
    {
        mapper = new SpelerMapper();
    }
    
    public void voegToe(Speler speler) {
       if (bestaatSpeler(speler.getGebruikersnaam()))
            throw new GebruikersnaamInGebruikException();
       
       mapper.voegToe(speler);
    }

    public boolean bestaatSpeler(String gebruikersnaam) {
        Speler speler = mapper.geefSpeler(gebruikersnaam);
        return speler != null;
    }
    
    public List<Speler> getSpelers() {
        return mapper.getSpelers(); // Zorg dat deze methode spelers met namen retourneert
    }
}
