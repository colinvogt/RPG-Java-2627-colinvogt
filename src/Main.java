import java.util.concurrent.ThreadLocalRandom;

public class Main {
    private final ConsoleIO io = new ConsoleIO();
    private final Boutique boutique = new Boutique(io);

    private final Taverne taverne = new Taverne(io);

    public static void main(String[] args) {
        Main jeu = new Main();
        try {
            jeu.jouer();
        } catch (java.util.NoSuchElementException finDeSaisie) {
            jeu.io.afficher("Fin de la saisie.");
        }
    }

    private void jouer() {
        Heros heros = creerHeros();
        while (heros != null) {
            io.afficher("[1] Voir le héros\n[2] Préparer un combat\n[3] Inventaire\n[4] Boutique\n[5] Taverne\n[0] Quitter");
            switch (io.lireInt()) {
                case 0 -> { return; }
                case 1 -> afficherHeros(heros);
                case 2 -> {
                    if (heros.estVivant()) {
                        preparerCombat(heros);
                    } else {
                        io.afficher("Héros vaincu. [1] Créer un héros  [0] Retour");
                        if (io.lireChoix(1) == 1) heros = creerHeros();
                    }
                }
                case 3 -> utiliserInventaire(heros);
                case 4 -> boutique.visiter(heros);
                case 5 -> taverne.visiter(heros);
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
        Arme arme = heros.getArmeEquipee();
        io.afficher("Or : " + heros.getOr() + " | XP : " + heros.getExperience() + "/100"
                + " | Arme : " + (arme == null ? "Aucune" : arme.getNom())
                + " | Objets : " + heros.getInventaire().size());
        if (heros instanceof Mage mage) {
            io.afficher("Mana : " + mage.getMana() + "/" + mage.getManaMax());
        }
    }

    private String etat(Personnage personnage) {
        return personnage.getNom() + " (" + personnage.getPointDeVie() + "/"
                + personnage.getPointDeVieMax() + " PV)";
    }

    private boolean utiliserInventaire(Heros heros) {
        if (heros.getInventaire().isEmpty()) {
            io.afficher("Inventaire vide.");
            return false;
        }
        for (int i = 0; i < heros.getInventaire().size(); i++) {
            io.afficher("[" + (i + 1) + "] " + heros.getInventaire().get(i));
        }
        io.afficher("[0] Retour");
        int choix = io.lireChoix(heros.getInventaire().size());
        if (choix == 0) return false;
        Objet objet = heros.getInventaire().get(choix - 1);
        int pvAvant = heros.getPointDeVie();
        heros.utiliserObjetIndex(choix - 1, heros);
        io.afficher("Utilisé : " + objet.getNom());
        if (objet instanceof Potion) {
            io.afficher("PV récupérés : " + (heros.getPointDeVie() - pvAvant));
        }
        return true;
    }

    private void preparerCombat(Heros heros) {
        while (true) {
            io.afficher("[1] Gérer l’inventaire  [2] Commencer le combat  [0] Retour");
            switch (io.lireChoix(2)) {
                case 0 -> { return; }
                case 1 -> utiliserInventaire(heros);
                case 2 -> {
                    combat(heros, monstreAleatoire());
                    return;
                }
            }
        }
    }

    private Monstre monstreAleatoire() {
        int tirage = ThreadLocalRandom.current().nextInt(100);
        if (tirage < 50) return new Gobelin();
        if (tirage < 85) return new Troll();
        return new Dragon();
    }

    private void combat(Heros heros, Monstre monstre) {
        while (heros.estVivant() && monstre.estVivant()) {
            io.afficher(etat(heros) + " contre " + etat(monstre));
            io.afficher("[1] Attaquer  [2] " + heros.competenceSpecialeNom() + "  [3] Utiliser un objet  [4] Fuir");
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
                    if (!utiliserInventaire(heros)) continue;
                }
                case 4 -> {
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
                if (ThreadLocalRandom.current().nextInt(4) == 0) {
                    io.afficher(monstre.getNom() + " utilise " + monstre.competenceSpecialeNom()
                            + " : " + monstre.competenceSpeciale(heros) + " dégâts.");
                } else {
                    io.afficher(monstre.getNom() + " attaque : " + monstre.attaquer(heros) + " dégâts.");
                }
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
