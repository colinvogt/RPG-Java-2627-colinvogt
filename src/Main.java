import java.util.concurrent.ThreadLocalRandom;

public class Main {
    private final ConsoleIO io = new ConsoleIO();

    public static void main(String[] args) {
        new Main().jouer();
    }

    private void jouer() {
        Heros heros = creerHeros();
        while (heros != null) {
            io.afficher("[1] Voir le héros\n[2] Combattre\n[0] Quitter");
            switch (io.lireInt()) {
                case 0 -> { return; }
                case 1 -> afficherHeros(heros);
                case 2 -> {
                    if (heros.estVivant()) {
                        combat(heros, monstreAleatoire());
                    } else {
                        io.afficher("Héros vaincu. Crée un nouveau héros pour recommencer.");
                        heros = creerHeros();
                    }
                }
                default -> io.afficher("Choix invalide.");
            }
        }
    }

    private Heros creerHeros() {
        while (true) {
            io.afficher("[1] Guerrier  [2] Mage  [3] Archer  [0] Quitter");
            int choix = io.lireInt();
            if (choix == 0) return null;
            if (choix < 1 || choix > 3) {
                io.afficher("Choix invalide.");
                continue;
            }
            io.afficher("Nom du héros ?");
            String nom = io.lireString().trim();
            if (nom.isEmpty()) nom = "Héros";
            return switch (choix) {
                case 1 -> new Guerrier(nom);
                case 2 -> new Mage(nom);
                default -> new Archer(nom);
            };
        }
    }

    private void afficherHeros(Heros heros) {
        io.afficher(etat(heros) + " | Niveau " + heros.getNiveau()
                + " | Attaque " + heros.getAttaque() + " | Défense " + heros.getDefense());
    }

    private String etat(Personnage personnage) {
        return personnage.getNom() + " (" + personnage.getPointDeVie() + "/"
                + personnage.getPointDeVieMax() + " PV)";
    }

    private Monstre monstreAleatoire() {
        return new Gobelin();
    }

    private void combat(Heros heros, Monstre monstre) {
        while (heros.estVivant() && monstre.estVivant()) {
            io.afficher(etat(heros) + " contre " + etat(monstre));
            io.afficher("[1] Attaquer  [2] " + heros.competenceSpecialeNom() + "  [3] Fuir");
            switch (io.lireInt()) {
                case 1 -> io.afficher("Attaque : " + heros.attaquer(monstre) + " dégâts.");
                case 2 -> {
                    int degats = heros.competenceSpeciale(monstre);
                    if (degats == 0) {
                        io.afficher("Mana insuffisant.");
                        continue;
                    }
                    io.afficher(heros.competenceSpecialeNom() + " : " + degats + " dégâts.");
                }
                case 3 -> {
                    if (ThreadLocalRandom.current().nextInt(100) < 40) {
                        io.afficher("Fuite réussie.");
                        return;
                    }
                    io.afficher("Fuite manquée.");
                }
                default -> {
                    io.afficher("Choix invalide.");
                    continue;
                }
            }
            if (monstre.estVivant()) {
                io.afficher(monstre.getNom() + " attaque : " + monstre.attaquer(heros) + " dégâts.");
            }
        }
        if (heros.estVivant()) {
            heros.gagnerXP(monstre.getXpButin());
            heros.ajouterOr(monstre.getOrButin());
            io.afficher("Victoire ! +" + monstre.getXpButin() + " XP, +" + monstre.getOrButin() + " or.");
        } else {
            io.afficher("Défaite.");
        }
    }
}
