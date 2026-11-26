public class Taverne {
    private static final int PRIX_REPOS = 10;
    private final ConsoleIO io;

    public Taverne(ConsoleIO io) {
        this.io = io;
    }

    public void visiter(Heros heros) {
        io.afficher("Repos : " + PRIX_REPOS + " or pour récupérer tous les PV et le mana."
                + " [1] Se reposer  [0] Retour");
        if (io.lireChoix(1) == 0) return;
        if (!heros.depenserOr(PRIX_REPOS)) {
            io.afficher("Pas assez d’or.");
            return;
        }
        heros.soigner(heros.getPointDeVieMax());
        if (heros instanceof Mage mage) mage.regenMana(mage.getManaMax());
        io.afficher("Repos terminé.");
    }
}
