package SpelerDTO;

public record SpelerDTO(
	    String gebruikersnaam,  
	    int geboortejaar,
	    String kleur,
	    int aantalGewonnen,
	    int aantalGespeeld,
	    int score,
	    int aantalZetstenen,
	    int aantalGebouwstenen
) {
    public SpelerDTO withKleur(String nieuweKleur) {
        return new SpelerDTO(
            gebruikersnaam(),
            geboortejaar(),
            nieuweKleur,
            aantalGewonnen(),
            aantalGespeeld(),
            score(),
            aantalZetstenen(),
            aantalGebouwstenen()
        );
    }
}