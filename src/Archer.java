import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

public class Archer extends Heros {
    public Archer(String nom) {
        super(nom, 80, 13, 6, new ArrayList<>());
    }

    @Override
    public String competenceSpecialeNom() {
        return "Tir Précis";
    }

    @Override
    public int competenceSpeciale(Personnage cible) {
        boolean critique = ThreadLocalRandom.current().nextBoolean();
        double multiplicateur = critique ? 2.0 : 1.25;
        int base = getAttaque() - cible.getDefense();
        int degats = Math.max(1, (int) Math.round(base * multiplicateur));
        cible.subirDegats(degats);
        return degats;
    }
}
