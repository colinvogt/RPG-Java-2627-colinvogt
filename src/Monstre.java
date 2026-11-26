public abstract class Monstre extends Personnage {
    private final int xpButin;
    private final int orButin;

    protected Monstre(String nom, int pv, int attaque, int defense, int xpButin, int orButin) {
        super(nom, pv, attaque, defense);
        this.xpButin = xpButin;
        this.orButin = orButin;
    }

    public int getXpButin() {
        return xpButin;
    }

    public int getOrButin() {
        return orButin;
    }
}
