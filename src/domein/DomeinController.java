package domein;

import java.util.List;
import java.util.stream.Collectors;
import SpelerDTO.SpelerDTO;

public class DomeinController {
    private final SpelerRepository spelerRepository;
    private Spel huidigSpel;

    public DomeinController() {
        this.spelerRepository = new SpelerRepository();
    }

    public void registreerSpeler(String gebruikersnaam, int geboortejaar) {
        Speler nieuweSpeler = new Speler(gebruikersnaam, geboortejaar);
        spelerRepository.voegToe(nieuweSpeler);
    }

    public List<SpelerDTO> getSpelerDTOs() {
        List<Speler> spelers = spelerRepository.getSpelers();   
        return spelers.stream()
                .map(speler -> new SpelerDTO(
                    speler.getGebruikersnaam(),
                    speler.getGeboortejaar(),
                    speler.getKleur(),
                    speler.getAantalGewonnen(),
                    speler.getAantalGespeeld(),
                    speler.getScore(),
                    speler.getZetstenen().size(),
                    speler.getGebouwstenen().size()))
                .collect(Collectors.toList());
    }
    public void startNieuwSpel(List<SpelerDTO> spelerDTOs) {
    	 List<Speler> spelers = spelerRepository.getSpelers().stream()
    	            .filter(s -> spelerDTOs.stream()
    	                .anyMatch(dto -> dto.gebruikersnaam().equals(s.getGebruikersnaam())))
    	            .peek(s -> {
    	                
    	                SpelerDTO dto = spelerDTOs.stream()
    	                    .filter(d -> d.gebruikersnaam().equals(s.getGebruikersnaam()))
    	                    .findFirst()
    	                    .orElseThrow();
    	                s.setKleur(dto.kleur());
    	            })
    	            .collect(Collectors.toList());
        
        this.huidigSpel = new Spel(0, spelers);
    }

    public Spel getHuidigSpel() {
        return huidigSpel;
    }
}