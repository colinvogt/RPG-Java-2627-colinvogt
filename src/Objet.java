public abstract class Objet {
    private final String nom;

    public Objet(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public abstract Objet copier();

    public abstract void utiliser(Heros cible);

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" + nom + ")";
    }
}
