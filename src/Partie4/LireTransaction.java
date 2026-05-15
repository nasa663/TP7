package Partie4;

public class LireTransaction {

    public double lireTransaction(double[] tab, int index) {
        return tab[index];
    }
    public static void main(String[] args) {
        LireTransaction obj = new LireTransaction();
        double[] transactions = {100.0, 250.0, 75.5};
        try {
            System.out.println("Transaction[1] = " + obj.lireTransaction(transactions, 1));
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("[ERREUR] Indice invalide : " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("[ERREUR] Tableau non initialisé : " + e.getMessage());
        }
        try {
            System.out.println("Transaction[10] = " + obj.lireTransaction(transactions, 10));
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Indice invalide : " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Tableau non initialisé : " + e.getMessage());
        }

        try {
            System.out.println("Transaction[0] = " + obj.lireTransaction(null, 0));
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Indice invalide : " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Tableau non initialisé: " + e.getMessage());
        }
    }
}