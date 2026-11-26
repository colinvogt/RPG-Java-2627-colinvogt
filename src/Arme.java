public class Arme extends Objet {
    private final int atkBonus;

    public Arme(int atkBonus) {
        this("Arme", atkBonus);
    }

    public Arme(String nom, int atkBonus) {
        super(nom);
        this.atkBonus = Math.max(1, atkBonus);
    }

    public int getAtkBonus() {
        return atkBonus;
    }

    @Override
    public Arme copier() {
        return new Arme(getNom(), getAtkBonus());
    }

    @Override
    public void utiliser(Heros cible) {
        cible.equiperArme(this);
    }
}
