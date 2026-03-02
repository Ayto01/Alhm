package domein;

import java.util.Optional;

public class Beloning {
    private final int gebouwPunten;
    private final Optional<Bonusfiche> fiche;

    public Beloning(int gebouwPunten, Bonusfiche fiche) {
        this.gebouwPunten = gebouwPunten;
        this.fiche = Optional.ofNullable(fiche);
    }

    public int getGebouwPunten() {
        return gebouwPunten;
    }

    public Optional<Bonusfiche> getFiche() {
        return fiche;
    }
}