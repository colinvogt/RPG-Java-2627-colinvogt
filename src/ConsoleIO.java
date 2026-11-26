import java.util.Scanner;

public final class ConsoleIO {
    private final Scanner myObj;

    /**
     * Constructeur ConsoleIO
     */
    ConsoleIO() {
        this.myObj = new Scanner(System.in);
    }

    /**
     * Affiche le prompte mis en parametre
     * @param prompt
     */
    public void afficher(String prompt) {
        System.out.println(prompt);
    }

    /**
     * Lit le prompt inserer par l'utilisateur
     * @return
     */
    public String lireString() {
        return myObj.nextLine();
    }

    /**
     * Lit le prompt inserer pas l'utilisateur et le transforme en Int
     * @return un nombre entier saisie pas l'utilisateur
     */
    public int lireInt() {
        while (true) {
            String saisie = lireString().trim();

            try {
                return Integer.parseInt(saisie);
            } catch (NumberFormatException e) {
                afficher("Choix invalide. Entre un nombre entier.");
            }
        }
    }
    public int lireChoix(int maximum) {
        int choix = lireInt();
        while (choix < 0 || choix > maximum) {
            afficher("Choix invalide.");
            choix = lireInt();
        }
        return choix;
    }
}
