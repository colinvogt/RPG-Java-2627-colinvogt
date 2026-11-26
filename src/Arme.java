public class Arme extends Objet {
    private final int atkBonus;

    public Arme(int atkBonus) {
        super("Arme");
        this.atkBonus = Math.max(1, atkBonus);
    }

    public int getAtkBonus() {
        return atkBonus;
    }

    @Override
    public Arme copier() {
        return new Arme(getAtkBonus());
    }

    @Override
    public void utiliser(Heros cible) {
        cible.equiperArme(this);
    }
}
