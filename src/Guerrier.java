import java.util.ArrayList;

public class Guerrier extends Heros {
    public Guerrier(String nom) {
        super(nom, 90, 14, 8, new ArrayList<>());
    }

    @Override
    public String competenceSpecialeNom() {
        return "Coup Puissant";
    }

    @Override
    public int competenceSpeciale(Personnage cible) {
        int degats = Math.max(1, (int) Math.round(getAttaque() * 1.5) - cible.getDefense() / 2);
        cible.subirDegats(degats);
        return degats;
    }
}
