import java.util.ArrayList;

public class Mage extends Heros {
    private final int manaMax = 50;
    private int mana = manaMax;

    public Mage(String nom) {
        super(nom, 70, 12, 5, new ArrayList<>());
    }

    public int getMana() {
        return mana;
    }

    public int getManaMax() {
        return manaMax;
    }

    public void regenMana(int montant) {
        mana += Math.min(Math.max(0, montant), manaMax - mana);
    }

    @Override
    public String competenceSpecialeNom() {
        return "Boule de Feu";
    }

    @Override
    public int competenceSpeciale(Personnage cible) {
        int coutMana = 15;
        if (mana < coutMana) {
            return 0;
        }

        int degats = 20 + (int) Math.round(getAttaque() * 0.8);
        cible.subirDegats(degats);
        mana -= coutMana;
        return degats;
    }
}
