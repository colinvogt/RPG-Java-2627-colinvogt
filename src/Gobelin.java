public class Gobelin extends Monstre {
    public Gobelin() {
        super("Gobelin", 50, 9, 3, 40, 20);
    }

    @Override
    public String competenceSpecialeNom() {
        return "Coup Bas";
    }

    @Override
    public int competenceSpeciale(Personnage cible) {
        cible.subirDegats(6);
        return 6;
    }
}
