package domein;

public class Bonusfiche {
    private final int waarde;
    private final boolean isStartSpelerFiche;

    public Bonusfiche(int waarde) {
        this(waarde, false);
    }

    public Bonusfiche(int waarde, boolean isStartSpelerFiche) {
        if (waarde < 1 || waarde > 3) {
            throw new IllegalArgumentException("Waarde moet tussen 1 en 3 liggen");
        }
        this.waarde = waarde;
        this.isStartSpelerFiche = isStartSpelerFiche;
    }

    public int getWaarde() {
        return waarde;
    }

    public boolean isStartSpelerFiche() {
        return isStartSpelerFiche;
    }

    public static Bonusfiche maakStartSpelerFiche() {
        return new Bonusfiche(1, true);
    }
}