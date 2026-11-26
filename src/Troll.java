public class Troll extends Monstre {
    public Troll() {
        super("Troll", 90, 14, 6, 80, 45);
    }

    @Override
    public String competenceSpecialeNom() {
        return "Massue Écrasante";
    }

    @Override
    public int competenceSpeciale(Personnage cible) {
        int degats = Math.max(1, 18 - (int) Math.round(cible.getDefense() * 0.7));
        cible.subirDegats(degats);
        return degats;
    }
}
