package Partie1;

public class Paiement {

    public double effectuerPaiement(double montant, double solde) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit etre superieur a zero.");
        }
        if (montant > solde) {
            throw new ArithmeticException("Solde insuffisant.");
        }
        return solde - montant;
    }

    public static void main(String[] args) {
        Paiement p = new Paiement();

        try {
            double nouveauSolde = p.effectuerPaiement(150, 100);
            System.out.println("Nouveau solde : " + nouveauSolde);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur de saisie : " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Erreur : " + e.getMessage());
        } finally {
            System.out.println("Fin de la transaction");
        }
    }
}