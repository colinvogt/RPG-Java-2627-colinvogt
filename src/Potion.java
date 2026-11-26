public class Potion extends Objet {
    private final int soin;

    public Potion(String nom, int soin) {
        super(nom);
        this.soin = Math.max(1, soin);
    }

    public int getSoin() {
        return soin;
    }

    @Override
    public Potion copier() {
        return new Potion(getNom(), getSoin());
    }

    @Override
    public void utiliser(Heros cible) {
        cible.soigner(soin);
    }
}
