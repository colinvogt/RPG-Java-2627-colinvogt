public class Dragon extends Monstre {
    public Dragon() {
        super("Dragon", 140, 18, 10, 150, 100);
    }

    @Override
    public String competenceSpecialeNom() {
        return "Souffle de Feu";
    }

    @Override
    public int competenceSpeciale(Personnage cible) {
        int degats = Math.max(1, 28 - (int) Math.round(cible.getDefense() * 0.7));
        cible.subirDegats(degats);
        return degats;
    }
}
