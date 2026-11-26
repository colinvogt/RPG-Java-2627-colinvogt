import java.util.List;

public class Boutique {
    private record Offre(Objet objet, int prix) {}

    private final List<Offre> catalogue = List.of(
            new Offre(new Potion("Petite potion (+20 PV)", 20), 10),
            new Offre(new Potion("Grande potion (+50 PV)", 50), 20),
            new Offre(new Trinket("Amulette (+10 PV max)", Trinket.Stat.PV_MAX, 10), 30),
            new Offre(new Trinket("Anneau (+2 attaque)", Trinket.Stat.ATTAQUE, 2), 30),
            new Offre(new Trinket("Talisman (+2 défense)", Trinket.Stat.DEFENSE, 2), 30),
            new Offre(new Arme("Épée (+3 attaque)", 3), 20),
            new Offre(new Arme("Arc (+4 attaque)", 4), 25)
    );

    private final ConsoleIO io;

    public Boutique(ConsoleIO io) {
        this.io = io;
    }

    public void visiter(Heros heros) {
        while (true) {
            io.afficher("Boutique | Or : " + heros.getOr());
            for (int i = 0; i < catalogue.size(); i++) {
                Offre offre = catalogue.get(i);
                io.afficher("[" + (i + 1) + "] " + offre.objet().getNom() + " : " + offre.prix() + " or");
            }
            io.afficher("[0] Retour");
            int choix = io.lireChoix(catalogue.size());
            if (choix == 0) return;
            Offre offre = catalogue.get(choix - 1);
            if (heros.depenserOr(offre.prix())) {
                heros.ajouterObjet(offre.objet().copier());
                io.afficher("Achat : " + offre.objet().getNom());
            } else {
                io.afficher("Pas assez d’or.");
            }
        }
    }
}
