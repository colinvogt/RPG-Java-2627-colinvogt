import java.util.ArrayList;

public abstract class Heros extends Personnage {
    private int experience;
    private int or;
    private ArrayList<Objet> inventaire;
    private Arme armeEquipee = null;

    public Heros(String nom, int pointDeVieMax, int attaque, int defense, ArrayList<Objet> inventaire) {
        super(nom, pointDeVieMax, attaque, defense);
        this.experience = 0;
        this.or = 50;
        this.inventaire = inventaire;
    }

    // Inventaire
    public void ajouterObjet(Objet o) {
        inventaire.add(o);
    }

    public boolean utiliserObjetIndex(int index, Heros cible) {
        if (index < 0 || index >= inventaire.size()) {
            return false;
        }

        Objet objet = inventaire.remove(index);
        objet.utiliser(cible);

        return true;
    }// retire et o.utiliser(cible)

    public ArrayList<Objet> getInventaire() {
        return inventaire;
    }

    // XP/Niveau
    public int getExperience() {
        return experience;
    }

    public void gagnerXP(int xp) {
        if (xp <= 0) {
            return;
        }

        experience += xp;

        while (experience >= 100) {
            experience -= 100;

            setNiveau(getNiveau() + 1);
            setPointDeVieMax(getPointDeVieMax() + 10);
            soigner(getPointDeVieMax());
            setAttaque(getAttaque() + 2);
            setDefense(getDefense() + 1);
        }
    }

    public int getOr() {
        return or;
    }

    public void ajouterOr(int montant) {
        if (montant >= 0) {
            or += montant;
        }
    }

    public boolean depenserOr(int montant) {
        if (montant < 0 || montant > or) {
            return false;
        }
        or -= montant;
        return true;
    }

    // Boosts permanents
    public void boosterPvMax(int bonus) {
        int pvMax = getPointDeVieMax();
        pvMax += bonus;
        setPointDeVieMax(pvMax);
    }

    public void boosterAttaque(int bonus) {
        int attaque = getAttaque();
        attaque += bonus;
        setAttaque(attaque);
    }

    public void boosterDefense(int bonus) {
        int defense = getDefense();
        defense += bonus;
        setDefense(defense);
    }

    // Arme


    public Arme getArmeEquipee() {
        return armeEquipee;
    }

    public void equiperArme(Arme nouvelle) {
        if (nouvelle == null || nouvelle == armeEquipee) {
            return;
        }

        if (armeEquipee != null) {
            setAttaque(getAttaque() - armeEquipee.getAtkBonus());
            ajouterObjet(armeEquipee);
        }

        inventaire.remove(nouvelle);
        armeEquipee = nouvelle;
        setAttaque(getAttaque() + nouvelle.getAtkBonus());
    }
}
