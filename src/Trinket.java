public class Trinket extends Objet {
    public enum Stat { PV_MAX, ATTAQUE, DEFENSE }

    private final Stat stat;
    private final int bonus;

    public Trinket(String nom, Stat stat, int bonus) {
        super(nom);
        this.stat = stat;
        this.bonus = Math.max(1, bonus);
    }

    public Stat getStat() {
        return stat;
    }

    public int getBonus() {
        return bonus;
    }

    @Override
    public Trinket copier() {
        return new Trinket(getNom(), getStat(), getBonus());
    }

    @Override
    public void utiliser(Heros cible) {
        switch (stat) {
            case PV_MAX -> {
                cible.boosterPvMax(bonus);
                cible.soigner(cible.getPointDeVieMax());
            }
            case ATTAQUE -> cible.boosterAttaque(bonus);
            case DEFENSE -> cible.boosterDefense(bonus);
        }
    }
}
