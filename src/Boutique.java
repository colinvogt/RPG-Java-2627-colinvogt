import java.util.List;

public class Boutique {
    private record Offre(Objet objet, int prix) {}

    private final List<Offre> catalogue = List.of(
            new Offre(new Potion("Petite potion (+20 PV)", 20), 10),
            new Offre(new Potion("Grande potion (+50 PV)", 50), 20)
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
