import java.util.concurrent.ThreadLocalRandom;

public abstract class Personnage {
    private String nom;
    private int niveau = 1;
    private int pointDeVieMax;
    private int pointDeVie;
    private int attaque;
    private int defense;

    public Personnage(String nom, int pointDeVieMax, int attaque, int defense) {
        this.nom = nom;

        this.pointDeVieMax = Math.max(1, pointDeVieMax);
        this.pointDeVie = this.pointDeVieMax;
        this.attaque = Math.max(0, attaque);
        this.defense = Math.max(0, defense);
    }

    public String getNom() {
        return nom;
    }

    public int getPointDeVie() {
        return pointDeVie;
    }

    public boolean estVivant(){
        if (pointDeVie <= 0) {
            return false;
        }
        return true;
    }

    public void soigner(int pv) {
        pointDeVie += Math.min(Math.max(0, pv), pointDeVieMax - pointDeVie);
    }

    public int attaquer(Personnage cible) {
        double pourcentage = rollPourcentDegats() / 100.0;
        int degat = Math.max(1, (int) Math.round(attaque * pourcentage - cible.defense));
        cible.subirDegats(degat);
        return degat;
    }

    protected void subirDegats(int d) {
        pointDeVie = Math.max(0, pointDeVie - d);
    }

    public abstract String competenceSpecialeNom();

    public abstract int competenceSpeciale(Personnage cible);

    protected int rollPourcentDegats() {
        return ThreadLocalRandom.current
            ().nextInt(80,121);
    }

    protected int getNiveau() {
        return niveau;
    }

    protected void setNiveau(int niveau) {
        this.niveau = niveau;
    }

    protected int getPointDeVieMax() {
        return pointDeVieMax;
    }

    protected void setPointDeVieMax(int pointDeVieMax) {
        this.pointDeVieMax = pointDeVieMax;
    }

    protected int getAttaque() {
        return attaque;
    }

    protected void setAttaque(int attaque) {
        this.attaque = attaque;
    }

    protected int getDefense() {
        return defense;
    }

    protected void setDefense(int defense) {
        this.defense = defense;
    }
}
